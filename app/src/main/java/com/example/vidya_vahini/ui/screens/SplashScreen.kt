package com.example.vidya_vahini.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vidya_vahini.R
import com.example.vidya_vahini.ui.responsive.rememberResponsiveLayoutConfig
import com.example.vidya_vahini.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    val config = rememberResponsiveLayoutConfig()
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }
    val contentAlpha = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ), label = "logoPulse"
    )

    LaunchedEffect(Unit) {
        launch {
            logoAlpha.animateTo(1f, tween(1200, easing = EaseOutCubic))
        }
        launch {
            logoScale.animateTo(1f, tween(1200, easing = EaseOutBack))
        }
        
        delay(800)
        contentAlpha.animateTo(1f, tween(1000, easing = EaseInOutQuart))
        
        delay(2500)
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(BackgroundCream, White)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Decorative background elements
        Box(
            modifier = Modifier
                .size(if (config.isLargeScreen) 600.dp else 450.dp)
                .offset(y = (-250).dp, x = 150.dp)
                .background(PrimaryGreen.copy(alpha = 0.04f), CircleShape)
        )
        Box(
            modifier = Modifier
                .size(if (config.isLargeScreen) 500.dp else 350.dp)
                .offset(y = 350.dp, x = (-200).dp)
                .background(AccentAmber.copy(alpha = 0.04f), CircleShape)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = config.horizontalPadding)
        ) {
            Surface(
                modifier = Modifier
                    .size(if (config.isLargeScreen) 220.dp else 180.dp)
                    .scale(logoScale.value * pulseScale)
                    .alpha(logoAlpha.value)
                    .shadow(48.dp, CircleShape, spotColor = PrimaryGreen.copy(alpha = 0.3f)),
                shape = CircleShape,
                color = White,
                border = BorderStroke(1.5.dp, PrimaryGreen.copy(alpha = 0.1f))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.play_store_512),
                    contentDescription = "Vidya-Vahini Logo",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(if (config.isLargeScreen) 36.dp else 28.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(if (config.isLargeScreen) 64.dp else 48.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(contentAlpha.value)
            ) {
                Text(
                    text = "Vidya-Vahini",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.Black,
                        color = PrimaryGreen,
                        letterSpacing = (-1.5).sp,
                        fontSize = if (config.isLargeScreen) 64.sp else 45.sp
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Empowering Rural Students Through\nReal-Time Transit Intelligence",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = DarkTextSecondary,
                        textAlign = TextAlign.Center,
                        lineHeight = 28.sp,
                        fontWeight = FontWeight.Medium,
                        fontSize = if (config.isLargeScreen) 22.sp else 16.sp
                    ),
                    modifier = Modifier.widthIn(max = 600.dp)
                )
            }
        }
        
        Text(
            text = "TRUSTED • SECURE • COMMUNITY-LED",
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Black,
                color = PrimaryGreen.copy(alpha = 0.3f),
                letterSpacing = 4.sp
            ),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = if (config.isLargeScreen) 80.dp else 64.dp)
                .alpha(contentAlpha.value)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    VidyaVahiniTheme {
        SplashScreen(onSplashFinished = {})
    }
}
