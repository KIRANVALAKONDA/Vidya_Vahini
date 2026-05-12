package com.example.vidya_vahini.ui.screens

import android.util.Log
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.example.vidya_vahini.R
import com.example.vidya_vahini.ui.theme.*
import com.example.vidya_vahini.ui.viewmodel.TrackerViewModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class Feature(
    val emoji: String,
    val title: String,
    val description: String,
    val accentColor: Color,
    val cardColor: Color
)

private val features = listOf(
    Feature("📍", "Live Pings",  "Crowdsourced bus\nlocation tracking",   PrimaryGreen,  SuccessGreenLightest.copy(alpha = 0.5f)),
    Feature("⏱️", "Smart ETA",  "Precision arrival times\nper stop",        AccentAmber, AccentAmberLightest.copy(alpha = 0.5f)),
    Feature("🛡️", "Safe-Reach", "Auto-notify family on\nsafe arrival",       InfoBlue,   InfoBlueLightest.copy(alpha = 0.5f)),
    Feature("🚨", "Live Alerts", "Instant warnings for\nany delays",           AlertRed,    AlertRedLightest.copy(alpha = 0.5f))
)

@Composable
fun LoginScreen(
    viewModel: TrackerViewModel? = null,
    onNavigateToDashboard: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundCream)
            .verticalScroll(rememberScrollState())
    ) {
        // --- Enhanced Hero Header ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 56.dp, bottomEnd = 56.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(PrimaryGreen, PrimaryGreenLight)
                    )
                )
                .statusBarsPadding()
                .padding(top = 40.dp, bottom = 64.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 32.dp)
            ) {
                val infiniteTransition = rememberInfiniteTransition(label = "logoPulse")
                val logoScale by infiniteTransition.animateFloat(
                    initialValue = 1f,
                    targetValue = 1.05f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(2500, easing = EaseInOutSine),
                        repeatMode = RepeatMode.Reverse
                    ), label = "logoScaleAnimation"
                )

                Surface(
                    modifier = Modifier
                        .size(140.dp)
                        .scale(logoScale)
                        .shadow(32.dp, CircleShape, spotColor = White.copy(alpha = 0.5f)),
                    shape = CircleShape,
                    color = White.copy(alpha = 0.2f),
                    border = BorderStroke(2.dp, White.copy(alpha = 0.4f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.play_store_512),
                            contentDescription = "Logo",
                            modifier = Modifier.fillMaxSize(0.75f),
                            contentScale = ContentScale.Fit
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(1000)) + slideInVertically(tween(1000)) { 40 }
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Vidya-Vahini",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontWeight = FontWeight.Black,
                                color = White,
                                letterSpacing = (-1).sp
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Ensuring safe and predictable commute\nfor every rural student.",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = White.copy(alpha = 0.9f),
                                textAlign = TextAlign.Center,
                                lineHeight = 26.sp,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                }
            }
        }

        // --- Features Grid ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 40.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(24.dp, 4.dp).background(AccentAmber, RoundedCornerShape(2.dp)))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "SMART TRANSPORT",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = SecondaryText,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Black
                    )
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))

            // Chunked feature display for better runtime compatibility instead of FlowRow
            features.chunked(2).forEachIndexed { rowIndex, pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    pair.forEachIndexed { colIndex, feature ->
                        val index = rowIndex * 2 + colIndex
                        val featureVisible = remember { mutableStateOf(false) }
                        LaunchedEffect(Unit) {
                            delay(400L + (index * 150L))
                            featureVisible.value = true
                        }
                        AnimatedVisibility(
                            visible = featureVisible.value,
                            enter = fadeIn(tween(600)) + scaleIn(initialScale = 0.9f),
                            modifier = Modifier.weight(1f)
                        ) {
                            FeatureCard(feature = feature)
                        }
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Premium Login Button
            Button(
                onClick = {
                    if (isLoading) return@Button
                    isLoading = true
                    coroutineScope.launch {
                        val credentialManager = CredentialManager.create(context)
                        val googleIdOption = GetGoogleIdOption.Builder()
                            .setFilterByAuthorizedAccounts(false)
                            .setServerClientId(context.getString(R.string.default_web_client_id))
                            .setAutoSelectEnabled(true)
                            .build()

                        val request = GetCredentialRequest.Builder()
                            .addCredentialOption(googleIdOption)
                            .build()

                        try {
                            val result = credentialManager.getCredential(request = request, context = context)
                            val credential = result.credential
                            if (credential is CustomCredential &&
                                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                            ) {
                                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                                val success = viewModel?.repository?.signInWithGoogleCredential(googleIdTokenCredential.idToken) == true
                                if (success) onNavigateToDashboard()
                            }
                        } catch (e: Exception) {
                            Log.e("LoginScreen", "Auth error", e)
                        } finally {
                            isLoading = false
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .shadow(16.dp, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(28.dp), color = White, strokeWidth = 3.dp)
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(28.dp),
                            shape = CircleShape,
                            color = White
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("G", color = Color(0xFF4285F4), fontWeight = FontWeight.Black, fontSize = 16.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            "Continue with Google",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Secure authentication powered by Google",
                style = MaterialTheme.typography.labelMedium.copy(color = SecondaryText, fontWeight = FontWeight.Medium),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun FeatureCard(feature: Feature, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.height(145.dp),
        shape = RoundedCornerShape(28.dp),
        color = White,
        border = BorderStroke(1.dp, feature.cardColor),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(feature.accentColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = feature.emoji, fontSize = 22.sp)
            }
            Column {
                Text(
                    text = feature.title, 
                    fontWeight = FontWeight.ExtraBold, 
                    color = DarkText, 
                    fontSize = 16.sp,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = feature.description, 
                    fontSize = 12.sp, 
                    color = DarkTextSecondary, 
                    lineHeight = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    VidyaVahiniTheme {
        LoginScreen(onNavigateToDashboard = {})
    }
}
