package com.example.vidya_vahini.data

import android.util.Log
import com.example.vidya_vahini.ui.viewmodel.RouteInfo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

@IgnoreExtraProperties
data class RouteState(
    @get:PropertyName("landmark") @set:PropertyName("landmark") var landmark: String = "",
    @get:PropertyName("timestamp") @set:PropertyName("timestamp") var timestamp: Long = 0L,
    @get:PropertyName("user_name") @set:PropertyName("user_name") var userName: String = "",
    @get:PropertyName("user_photo") @set:PropertyName("user_photo") var userPhoto: String? = null,
    @get:PropertyName("is_breakdown") @set:PropertyName("is_breakdown") var broken: Boolean = false,
    @get:PropertyName("breakdown_reason") @set:PropertyName("breakdown_reason") var reason: String? = null,
    @get:PropertyName("safeReachSent") @set:PropertyName("safeReachSent") var safeReachSent: Boolean = false,
    @get:PropertyName("isTripCompleted") @set:PropertyName("isTripCompleted") var isTripCompleted: Boolean = false,
    @get:PropertyName("completionTimestamp") @set:PropertyName("completionTimestamp") var completionTimestamp: Long = 0L
)

class FirebaseTrackerRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val database: FirebaseDatabase = FirebaseDatabase.getInstance("https://vidya-vahini-18b35-default-rtdb.firebaseio.com/")
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    val allRoutes = listOf(
        RouteInfo(id = "RT-001", name = "College Main Route", role = "Passenger", from = "Hubli", to = "SDM College", stops = listOf("Village", "Bridge", "Highway", "Market", "College")),
        RouteInfo(id = "RT-002", name = "North Village Route", role = "Passenger", from = "Kundgol", to = "SDM College", stops = listOf("Kundgol", "Junction", "North Gate", "College")),
        RouteInfo(id = "RT-003", name = "South Express", role = "Passenger", from = "Dharwad", to = "SDM College", stops = listOf("Dharwad", "Toll", "Bypass", "College"))
    )

    fun getUser() = auth.currentUser

    suspend fun signInWithGoogleCredential(idToken: String): Boolean {
        return try {
            val credential = com.google.firebase.auth.GoogleAuthProvider.getCredential(idToken, null)
            val authResult = auth.signInWithCredential(credential).await()
            val user = authResult.user
            
            if (user != null) {
                try {
                    val userData = hashMapOf(
                        "uid" to user.uid,
                        "email" to user.email,
                        "displayName" to user.displayName,
                        "photoUrl" to user.photoUrl?.toString(),
                        "lastLogin" to System.currentTimeMillis()
                    )
                    firestore.collection("users").document(user.uid).set(userData).await()
                    Log.d("FirebaseTracker", "Firestore user profile updated")
                } catch (fe: Exception) {
                    Log.e("FirebaseTracker", "Firestore sync failed (check Rules): ${fe.message}")
                }
                return true
            }
            false
        } catch (e: Exception) {
            Log.e("FirebaseTracker", "Auth error: ${e.message}", e)
            false
        }
    }

    fun signOut() = auth.signOut()

    fun observeRoute(routeId: String): Flow<RouteState> = callbackFlow {
        val ref = database.getReference("routes").child(routeId).child("current_ping")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                try {
                    val state = snapshot.getValue(RouteState::class.java)
                    trySend(state ?: RouteState())
                } catch (e: Exception) {
                    Log.e("FirebaseTracker", "Mapping Error", e)
                    trySend(RouteState())
                }
            }
            override fun onCancelled(error: DatabaseError) { 
                Log.e("FirebaseTracker", "DB Error", error.toException()) 
            }
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    fun trackUserActivity(routeId: String) {
        val userId = auth.currentUser?.uid ?: return
        database.getReference("routes").child(routeId).child("members").child(userId)
            .child("last_active").setValue(System.currentTimeMillis())
    }

    fun observeMemberCount(routeId: String): Flow<Int> = callbackFlow {
        val ref = database.getReference("routes").child(routeId).child("members")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val now = System.currentTimeMillis()
                val activeCount = snapshot.children.count {
                    val lastActive = it.child("last_active").getValue(Long::class.java) ?: 0L
                    (now - lastActive) < 600000 // 10 minutes
                }
                trySend(activeCount)
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    fun updateBusLocation(routeId: String, landmark: String, stopIndex: Int, totalStops: Int) {
        val user = auth.currentUser
        val ref = database.getReference("routes").child(routeId).child("current_ping")
        
        ref.runTransaction(object : Transaction.Handler {
            override fun doTransaction(mutableData: MutableData): Transaction.Result {
                val currentState = mutableData.getValue(RouteState::class.java) ?: RouteState()
                
                // Server-side validation: Prevent backward movement
                val currentRoute = allRoutes.find { it.id == routeId } ?: return Transaction.abort()
                val currentIndex = currentRoute.stops.indexOf(currentState.landmark)
                
                if (stopIndex <= currentIndex && currentState.landmark.isNotEmpty()) {
                    return Transaction.abort() // Ignore old or duplicate pings
                }

                val isLastStop = stopIndex == totalStops - 1
                
                val updates = hashMapOf<String, Any?>(
                    "landmark" to landmark,
                    "timestamp" to ServerValue.TIMESTAMP,
                    "user_name" to (user?.displayName ?: "Unknown"),
                    "user_photo" to user?.photoUrl?.toString(),
                    "is_breakdown" to false,
                    "breakdown_reason" to null,
                    "isTripCompleted" to isLastStop
                )
                
                if (isLastStop) {
                    updates["completionTimestamp"] = ServerValue.TIMESTAMP
                }
                
                mutableData.value = updates
                return Transaction.success(mutableData)
            }

            override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
                if (error != null) Log.e("FirebaseTracker", "Transaction failed: ${error.message}")
            }
        })
    }

    fun reportBreakdown(routeId: String, reason: String) {
        val user = auth.currentUser
        val updates = mapOf(
            "is_breakdown" to true,
            "breakdown_reason" to reason,
            "timestamp" to ServerValue.TIMESTAMP,
            "user_name" to (user?.displayName ?: "Unknown"),
            "user_photo" to user?.photoUrl?.toString()
        )
        database.getReference("routes").child(routeId).child("current_ping").updateChildren(updates)
    }

    fun resolveBreakdown(routeId: String) {
        val user = auth.currentUser
        val updates = mapOf(
            "is_breakdown" to false,
            "breakdown_reason" to null,
            "timestamp" to ServerValue.TIMESTAMP,
            "user_name" to (user?.displayName ?: "Unknown"),
            "user_photo" to user?.photoUrl?.toString()
        )
        database.getReference("routes").child(routeId).child("current_ping").updateChildren(updates)
    }

    fun resetTrip(routeId: String) {
        val updates = mapOf(
            "landmark" to "",
            "timestamp" to 0L,
            "user_name" to "",
            "is_breakdown" to false,
            "breakdown_reason" to null,
            "safeReachSent" to false,
            "isTripCompleted" to false,
            "completionTimestamp" to 0L
        )
        database.getReference("routes").child(routeId).child("current_ping").updateChildren(updates)
    }

    fun sendSafeReach(routeId: String) {
        database.getReference("routes").child(routeId).child("current_ping").child("safeReachSent").setValue(true)
    }
}
