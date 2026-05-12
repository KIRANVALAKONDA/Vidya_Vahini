package com.example.vidya_vahini.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vidya_vahini.ui.theme.AccentAmber
import com.example.vidya_vahini.ui.theme.AnimationDuration
import com.example.vidya_vahini.ui.theme.AppShapes
import com.example.vidya_vahini.ui.theme.BackgroundCream
import com.example.vidya_vahini.ui.theme.ComponentSize
import com.example.vidya_vahini.ui.theme.GrayLight
import com.example.vidya_vahini.ui.theme.GrayText
import com.example.vidya_vahini.ui.theme.PrimaryGreen
import com.example.vidya_vahini.ui.theme.Spacing
import com.example.vidya_vahini.ui.theme.White

/**
 * Loading placeholder with shimmer animation.
 * Used to show content is loading without blocking the UI.
 */
@Composable
fun LoadingPlaceholder(
    modifier: Modifier = Modifier,
    height: Int = 80
) {
    val infiniteTransition = rememberInfiniteTransition(label = "loadingShimmer")
    val shimmerX by infiniteTransition.animateFloat(
        initialValue = -1000f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = AnimationDuration.verySlowMs,
                easing = LinearEasing
            )
        ),
        label = "shimmerX"
    )
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height.dp)
            .clip(AppShapes.cardMedium)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        GrayLight,
                        GrayLight.copy(alpha = 0.5f),
                        GrayLight
                    ),
                    start = androidx.compose.ui.geometry.Offset(shimmerX, 0f),
                    end = androidx.compose.ui.geometry.Offset(shimmerX + 400f, 0f)
                )
            )
    )
}

/**
 * Empty state card with icon and message.
 * Shown when no data is available.
 */
@Composable
fun EmptyStateCard(
    modifier: Modifier = Modifier,
    icon: @Composable (() -> Unit)? = null,
    title: String = "No Data Available",
    subtitle: String? = null,
    actionText: String? = null,
    onAction: (() -> Unit)? = null
) {
    GlassmorphicCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg),
        backgroundColor = BackgroundCream,
        borderColor = GrayLight,
        padding = true
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon
            if (icon != null) {
                icon()
                Spacer(modifier = Modifier.height(Spacing.lg))
            } else {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(PrimaryGreen.copy(alpha = 0.1f), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = "Empty state",
                        tint = PrimaryGreen,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.height(Spacing.lg))
            }
            
            // Title
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = PrimaryGreen,
                textAlign = TextAlign.Center
            )
            
            // Subtitle
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(Spacing.sm))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = GrayText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = Spacing.lg)
                )
            }
            
            // Action button
            if (actionText != null && onAction != null) {
                Spacer(modifier = Modifier.height(Spacing.lg))
                VVButton(
                    text = actionText,
                    onClick = onAction,
                    height = ComponentSize.buttonHeightMd,
                    contentDescription = actionText
                )
            }
        }
    }
}

/**
 * Error state card with error message and retry action.
 */
@Composable
fun ErrorStateCard(
    modifier: Modifier = Modifier,
    title: String = "Something Went Wrong",
    errorMessage: String? = null,
    onRetry: (() -> Unit)? = null
) {
    GlassmorphicCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg),
        backgroundColor = Color(0xFFFFCDD2).copy(alpha = 0.3f),
        borderColor = Color(0xFFEF5350),
        padding = true
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFFEF5350).copy(alpha = 0.1f), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = "Error",
                    tint = Color(0xFFD32F2F),
                    modifier = Modifier.size(32.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(Spacing.md))
            
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = Color(0xFFD32F2F),
                textAlign = TextAlign.Center
            )
            
            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(Spacing.sm))
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = GrayText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = Spacing.lg)
                )
            }
            
            if (onRetry != null) {
                Spacer(modifier = Modifier.height(Spacing.lg))
                VVButton(
                    text = "RETRY",
                    onClick = onRetry,
                    height = ComponentSize.buttonHeightMd,
                    containerColor = Color(0xFFD32F2F),
                    contentDescription = "Retry"
                )
            }
        }
    }
}

/**
 * Success state indicator with animated checkmark.
 */
@Composable
fun SuccessIndicator(
    modifier: Modifier = Modifier,
    message: String = "Success!"
) {
    val infiniteTransition = rememberInfiniteTransition(label = "successScale")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = AnimationDuration.standardMs,
                easing = LinearEasing
            )
        ),
        label = "scaleAnimation"
    )
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFFC8E6C9), shape = CircleShape)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Schedule,
                contentDescription = "Success",
                tint = Color(0xFF388E3C),
                modifier = Modifier.size(32.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(Spacing.md))
        
        Text(
            text = message,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            ),
            color = Color(0xFF388E3C),
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Pulsing loading indicator.
 * Used for real-time updates or active operations.
 */
@Composable
fun PulsingLoadingIndicator(
    modifier: Modifier = Modifier,
    label: String = "Loading..."
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulsingIndicator")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = AnimationDuration.standardMs,
                easing = LinearEasing
            )
        ),
        label = "pulseScale"
    )
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .background(AccentAmber.copy(alpha = 0.2f), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(AccentAmber, shape = CircleShape)
            )
        }
        
        Spacer(modifier = Modifier.height(Spacing.md))
        
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = GrayText,
            textAlign = TextAlign.Center
        )
    }
}
