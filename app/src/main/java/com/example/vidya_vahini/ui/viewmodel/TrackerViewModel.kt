package com.example.vidya_vahini.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vidya_vahini.data.FirebaseTrackerRepository
import com.example.vidya_vahini.data.RouteState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ── Data classes ────────────────────────────────────────────────────
data class RouteInfo(
    val id: String,
    val name: String,
    val role: String,
    val stops: List<String>,
    val from: String = "",
    val to: String = "",
    val passengerCount: Int = 0
)

enum class DataFreshness(val color: Color, val label: String) {
    FRESH(Color(0xFF1B5E20), "Live Update"),
    STALE(Color(0xFFFF6F00), "Delayed Data"),
    CRITICAL(Color(0xFFD32F2F), "Stale / No Updates")
}

// ── Tracker ViewModel (Firebase integrated) ─────────────────────────
class TrackerViewModel : ViewModel() {

    val repository = FirebaseTrackerRepository()

    // ── User's joined routes ────────────────────────────────────────
    val myRoutes = mutableStateListOf<RouteInfo>().apply {
        addAll(repository.allRoutes)
    }

    // ── Live states for Dashboard ──
    val routeStates = mutableStateMapOf<String, RouteState>()
    val routeMemberCounts = mutableStateMapOf<String, Int>()

    // ── Currently viewed route ──────────────────────────────────────
    var activeRoute by mutableStateOf(repository.allRoutes[0])
        private set

    // ── Bus tracking state (From Firebase) ──────────────────────────
    var currentBusStopIndex by mutableIntStateOf(-1)
        private set

    var userStopIndex by mutableIntStateOf(-1)
        private set

    var isBreakdown by mutableStateOf(false)
        private set

    var breakdownReason by mutableStateOf("")
        private set

    var safeReachSent by mutableStateOf(false)
        private set

    var pingTimestamp by mutableStateOf(0L)
        private set

    var pingUserName by mutableStateOf("")
        private set
        
    var pingUserPhoto by mutableStateOf<String?>(null)
        private set

    var freshness by mutableStateOf(DataFreshness.CRITICAL)
        private set

    var isTripCompleted by mutableStateOf(false)
        private set

    var completionTimestamp by mutableStateOf(0L)
        private set

    private var routeJob: Job? = null
    private var trackingActivityJob: Job? = null
    private val dashboardJobs = mutableListOf<Job>()

    init {
        // Update freshness every 30 seconds
        viewModelScope.launch {
            while (true) {
                calculateFreshness()
                delay(30000)
            }
        }

        // Only start monitoring if a user is already logged in (e.g. on app restart)
        if (repository.getUser() != null) {
            startDashboardMonitoring()
        }
    }

    fun startDashboardMonitoring() {
        stopDashboardMonitoring()
        myRoutes.forEach { route ->
            val rJob = repository.observeRoute(route.id).onEach { state ->
                routeStates[route.id] = state
            }.launchIn(viewModelScope)
            
            val mJob = repository.observeMemberCount(route.id).onEach { count ->
                routeMemberCounts[route.id] = count
            }.launchIn(viewModelScope)
            
            dashboardJobs.add(rJob)
            dashboardJobs.add(mJob)
        }
    }

    fun stopDashboardMonitoring() {
        dashboardJobs.forEach { it.cancel() }
        dashboardJobs.clear()
        routeStates.clear()
        routeMemberCounts.clear()
    }

    private fun calculateFreshness() {
        if (pingTimestamp == 0L) {
            freshness = DataFreshness.CRITICAL
            return
        }
        val diffMins = (System.currentTimeMillis() - pingTimestamp) / (1000 * 60)
        freshness = when {
            diffMins < 2 -> DataFreshness.FRESH
            diffMins < 10 -> DataFreshness.STALE
            else -> DataFreshness.CRITICAL
        }
    }

    // ── Select a route to view and listen to Firebase ───────────────
    fun selectRoute(route: RouteInfo) {
        activeRoute = route
        // Keep the userStopIndex if already set, otherwise let the user pick it on the tracking screen
        if (userStopIndex != -1) {
            userStopIndex = minOf(userStopIndex, route.stops.lastIndex)
        }
        
        // Stop previous listeners
        routeJob?.cancel()
        trackingActivityJob?.cancel()
        
        // Start tracking user activity while on this screen
        trackingActivityJob = viewModelScope.launch {
            while (true) {
                repository.trackUserActivity(route.id)
                delay(300000) // Every 5 minutes
            }
        }
        
        // Start listening to new route from Firebase
        routeJob = repository.observeRoute(route.id).onEach { state ->
            val index = route.stops.indexOf(state.landmark)
            currentBusStopIndex = index
            isBreakdown = state.broken
            breakdownReason = state.reason ?: ""
            safeReachSent = state.safeReachSent
            pingTimestamp = state.timestamp
            pingUserName = state.userName
            pingUserPhoto = state.userPhoto
            isTripCompleted = state.isTripCompleted
            completionTimestamp = state.completionTimestamp
            calculateFreshness()
        }.launchIn(viewModelScope)
    }

    // ── Write operations (Pushing to Firebase) ──────────────────────
    fun moveBusToStop(index: Int) {
        // Validation: Only allow move forward and within range
        if (index in activeRoute.stops.indices && index > currentBusStopIndex) {
            val landmark = activeRoute.stops[index]
            repository.updateBusLocation(activeRoute.id, landmark, index, activeRoute.stops.size)
        }
    }

    fun setUserStop(index: Int) {
        if (index in activeRoute.stops.indices) {
            userStopIndex = index
        }
    }

    fun reportBreakdown(reason: String) {
        repository.reportBreakdown(activeRoute.id, reason)
    }

    fun resolveBreakdown() {
        repository.resolveBreakdown(activeRoute.id)
    }

    fun sendSafeReach() {
        repository.sendSafeReach(activeRoute.id)
    }

    fun resetTrip() {
        repository.resetTrip(activeRoute.id)
    }

    fun signOut() {
        repository.signOut()
        stopDashboardMonitoring()
        routeJob?.cancel()
        trackingActivityJob?.cancel()
        resetSessionState()
    }

    private fun resetSessionState() {
        currentBusStopIndex = -1
        userStopIndex = -1
        isBreakdown = false
        breakdownReason = ""
        safeReachSent = false
        pingTimestamp = 0L
        pingUserName = ""
        pingUserPhoto = null
        isTripCompleted = false
        completionTimestamp = 0L
        freshness = DataFreshness.CRITICAL
    }

    // ── Computed helpers ────────────────────────────────────────────
    val stops: List<String>
        get() = activeRoute.stops

    val isBusAtEnd: Boolean
        get() = currentBusStopIndex >= activeRoute.stops.lastIndex || isTripCompleted

    val hasBusPassed: Boolean
        get() = if (userStopIndex == -1) false else currentBusStopIndex > userStopIndex

    val etaMinutes: Int?
        get() {
            if (currentBusStopIndex < 0 || userStopIndex == -1 || hasBusPassed || isTripCompleted) return null
            val remainingStops = userStopIndex - currentBusStopIndex
            return remainingStops * 3 // Simulated 3 mins per stop
        }

    val dataFreshnessString: String
        get() = formatTimestamp(pingTimestamp)

    fun formatTimestamp(timestamp: Long): String {
        if (timestamp == 0L) return "Never"
        val diffMs = System.currentTimeMillis() - timestamp
        val diffMins = diffMs / (1000 * 60)
        return when {
            diffMins < 1 -> "just now"
            diffMins < 60 -> "$diffMins min ago"
            else -> "${diffMins / 60}h ago"
        }
    }

    fun getShareMessage(): String {
        val time = if (completionTimestamp > 0) {
            SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(completionTimestamp))
        } else {
            SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
        }
        val destination = activeRoute.stops.lastOrNull() ?: "Destination"
        return "Reached $destination safely at $time via ${activeRoute.name} 🚍"
    }
}
