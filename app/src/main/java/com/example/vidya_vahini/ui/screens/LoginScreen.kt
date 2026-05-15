package com.example.vidya_vahini.ui.screens

import android.util.Log
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.vidya_vahini.ui.animation.SpringAnimations
import com.example.vidya_vahini.ui.animation.StaggeredGridAnimation
import com.example.vidya_vahini.ui.responsive.rememberResponsiveLayoutConfig
import com.example.vidya_vahini.ui.theme.*
import com.example.vidya_vahini.ui.viewmodel.TrackerViewModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

private data class SystemFeature(
    val icon: ImageVector,
    val title: String,
    val description: String,
    val color: Color
)

private val systemFeatures = listOf(
    SystemFeature(Icons.Rounded.Explore, "Fleet Intelligence", "Enterprise-grade telemetry monitoring.", PrimaryGreen),
    SystemFeature(Icons.Rounded.History, "Predictive ETA", "ML-optimized arrival windows.", AccentAmber),
    SystemFeature(Icons.Rounded.Verified, "Security Protocol", "AES-encrypted student tracking.", InfoBlue),
    SystemFeature(Icons.Rounded.NotificationsActive, "Smart Alerts", "Proactive delay mitigation.", AlertRed)
)

@Composable
fun LoginScreen(
    viewModel: TrackerViewModel? = null,
    onNavigateToDashboard: () -> Unit
) {
    val context = LocalContext.current
    val config = rememberResponsiveLayoutConfig()
    val coroutineScope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    Scaffold(containerColor = Color.White) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .drawBehind {
                    // Refined technical grid pattern
                    val gridSize = 48.dp.toPx()
                    val gridColor = Color.Black.copy(alpha = 0.03f)
                    for (x in 0..(size.width / gridSize).toInt()) {
                        drawLine(gridColor, Offset(x * gridSize, 0f), Offset(x * gridSize, size.height), 0.5.dp.toPx())
                    }
                    for (y in 0..(size.height / gridSize).toInt()) {
                        drawLine(gridColor, Offset(0f, y * gridSize), Offset(size.width, y * gridSize), 0.5.dp.toPx())
                    }
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // --- Premium Hero split design ---
                HeroSection(visible = visible, isLargeScreen = config.isLargeScreen)

                // --- Content Body ---
                Column(
                    modifier = Modifier
                        .widthIn(max = 850.dp)
                        .fillMaxWidth()
                        .padding(horizontal = config.horizontalPadding, vertical = Spacing.xxl)
                ) {
                    // System Metadata Label
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = Spacing.xxl)
                    ) {
                        Text(
                            text = "01 // SYSTEM CAPABILITIES",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PrimaryGreen,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp
                            )
                        )
                        Spacer(modifier = Modifier.width(Spacing.md))
                        HorizontalDivider(modifier = Modifier.weight(1f), thickness = 1.dp, color = Color.Black.copy(alpha = 0.05f))
                    }

                    FeaturesDisplay(isLargeScreen = config.isLargeScreen)

                    Spacer(modifier = Modifier.height(Spacing.xxxl))

                    // Premium Action Section
                    LoginActionSection(
                        isLoading = isLoading,
                        onLoginClick = {
                            if (isLoading) return@LoginActionSection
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
                        }
                    )
                    
                    Spacer(modifier = Modifier.height(Spacing.xxxl))
                }
            }
        }
    }
}

@Composable
private fun HeroSection(visible: Boolean, isLargeScreen: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (isLargeScreen) 420.dp else 360.dp)
            .background(Color(0xFF0A2610)) // Deep forest matte
            .drawBehind {
                val path = Path()
                path.moveTo(0f, size.height * 0.9f)
                path.cubicTo(
                    size.width * 0.3f, size.height * 0.85f,
                    size.width * 0.7f, size.height * 0.95f,
                    size.width, size.height * 0.8f
                )
                drawPath(path, Color.White.copy(alpha = 0.05f), style = Stroke(width = 1.dp.toPx()))
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = Spacing.xxl)
        ) {
            Surface(
                modifier = Modifier
                    .size(if (isLargeScreen) 100.dp else 80.dp)
                    .shadow(32.dp, CircleShape, spotColor = Color.Black),
                shape = CircleShape,
                color = Color.White
            ) {
                Image(
                    painter = painterResource(id = R.drawable.play_store_512),
                    contentDescription = null,
                    modifier = Modifier.padding(16.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(Spacing.xxl))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(1200)) + expandVertically(tween(1200))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Vidya-Vahini",
                        style = MaterialTheme.typography.displayLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-1.5).sp,
                            fontSize = if (isLargeScreen) 60.sp else 44.sp
                        )
                    )
                    Text(
                        text = "REDEFINING RURAL COMMUTE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.4f),
                            letterSpacing = 4.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun FeaturesDisplay(isLargeScreen: Boolean) {
    val columns = if (isLargeScreen) 2 else 1
    systemFeatures.chunked(columns).forEachIndexed { rowIndex, pair ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xl)
        ) {
            pair.forEachIndexed { colIndex, feature ->
                StaggeredGridAnimation(
                    rowIndex = rowIndex,
                    columnIndex = colIndex,
                    totalColumns = columns
                ) {
                    ProfessionalFeatureCard(feature = feature, modifier = Modifier.weight(1f))
                }
            }
            if (pair.size < columns) {
                repeat(columns - pair.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
        Spacer(modifier = Modifier.height(Spacing.lg))
    }
}

@Composable
private fun ProfessionalFeatureCard(feature: SystemFeature, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(vertical = Spacing.md),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = feature.icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = feature.color
        )
        Spacer(modifier = Modifier.width(Spacing.lg))
        Column {
            Text(
                text = feature.title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Black,
                    color = DarkText,
                    fontSize = 16.sp
                )
            )
            Text(
                text = feature.description,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = SecondaryText,
                    lineHeight = 20.sp
                )
            )
        }
    }
}

@Composable
private fun LoginActionSection(
    isLoading: Boolean,
    onLoginClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.985f else 1f,
        animationSpec = SpringAnimations.snappySpring,
        label = "scale"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = !isLoading,
                    onClick = onLoginClick
                ),
            shape = RoundedCornerShape(12.dp),
            color = PrimaryGreen,
            shadowElevation = if (isPressed) 4.dp else 12.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp, modifier = Modifier.size(24.dp))
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = Spacing.xxl),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                modifier = Modifier.size(32.dp),
                                shape = CircleShape,
                                color = Color.White
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("G", color = Color(0xFF4285F4), fontWeight = FontWeight.Black, fontSize = 16.sp)
                                }
                            }
                            Spacer(modifier = Modifier.width(Spacing.xl))
                            Text(
                                "Continue with Google",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = Color.White,
                                    letterSpacing = 1.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.4f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xxl))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.alpha(0.5f)
        ) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = SecondaryText
            )
            Spacer(modifier = Modifier.width(Spacing.sm))
            Text(
                text = "SYSTEM PROTECTED BY ENTERPRISE IDENTITY SERVICES",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = SecondaryText,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    fontSize = 10.sp
                )
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun LoginScreenPreview() {
    VidyaVahiniTheme {
        LoginScreen(onNavigateToDashboard = {})
    }
}
