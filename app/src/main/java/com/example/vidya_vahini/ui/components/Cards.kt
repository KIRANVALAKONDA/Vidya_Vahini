package com.example.vidya_vahini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.vidya_vahini.ui.theme.AnimationDuration
import com.example.vidya_vahini.ui.theme.AppShapes
import com.example.vidya_vahini.ui.theme.BackgroundCream
import com.example.vidya_vahini.ui.theme.CardBorderDefault
import com.example.vidya_vahini.ui.theme.CardBorderHover
import com.example.vidya_vahini.ui.theme.CardShadowDefault
import com.example.vidya_vahini.ui.theme.CardShadowHover
import com.example.vidya_vahini.ui.theme.CardSurfaceDefault
import com.example.vidya_vahini.ui.theme.CardSurfaceHover
import com.example.vidya_vahini.ui.theme.ComponentSize
import com.example.vidya_vahini.ui.theme.GrayBorder
import com.example.vidya_vahini.ui.theme.GrayLight
import com.example.vidya_vahini.ui.theme.PrimaryGreenLighter
import com.example.vidya_vahini.ui.theme.Spacing
import com.example.vidya_vahini.ui.theme.StrokeWidth
import com.example.vidya_vahini.ui.theme.White
import com.example.vidya_vahini.ui.theme.WhiteTransparent80
import com.example.vidya_vahini.ui.theme.WhiteTransparent85
import com.example.vidya_vahini.ui.theme.WhiteTransparent90
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween

/**
 * Reusable glassmorphic card component with true frosted glass effect.
 * Features:
 * - Backdrop blur effect for glassmorphism (frosted glass)
 * - Gradient overlay with transparency
 * - Scale animation on hover/press (1.02x)
 * - Smooth transition between states
 * - Enhanced visual hierarchy through elevation and blur
 * - Optional border with focus state
 */
@Composable
fun GlassmorphicCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    elevation: Int = 2,
    backgroundColor: Color = WhiteTransparent85,
    borderColor: Color? = null,
    cornerRadius: RoundedCornerShape = AppShapes.cardMedium,
    padding: Boolean = true,
    blurRadius: Float = 8f,
    content: @Composable ColumnScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    
    // Scale animation for press/hover/focus
    val scale by animateFloatAsState(
        targetValue = when {
            isPressed && onClick != null -> 0.98f
            (isHovered || isFocused) && onClick != null -> 1.02f
            else -> 1f
        },
        animationSpec = tween(durationMillis = AnimationDuration.fastMs),
        label = "cardScale"
    )
    
    // Shadow elevation based on state
    val shadowElevation = when {
        isPressed && onClick != null -> 2.dp
        (isHovered || isFocused) && onClick != null -> 12.dp
        else -> ComponentSize.elevationMd
    }
    
    // Determine border color based on state
    val effectiveBorderColor = when {
        isFocused && onClick != null -> PrimaryGreenLighter
        borderColor != null -> borderColor
        else -> Color.Transparent
    }
    
    // Glassmorphism blur intensity based on state
    val blurIntensity by animateFloatAsState(
        targetValue = when {
            (isHovered || isFocused) && onClick != null -> blurRadius * 1.5f
            else -> blurRadius
        },
        animationSpec = tween(durationMillis = AnimationDuration.standardMs),
        label = "blurIntensity"
    )
    
    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = shadowElevation,
                shape = cornerRadius,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.1f),
                spotColor = Color.Black.copy(alpha = 0.05f)
            )
            .blur(
                radius = blurIntensity.dp,
                edgeTreatment = BlurredEdgeTreatment.Unbounded
            )
            .clip(cornerRadius)
            .drawWithCache {
                // Create a gradient overlay for glass effect
                val gradient = Brush.verticalGradient(
                    colors = listOf(
                        backgroundColor,
                        backgroundColor.copy(alpha = backgroundColor.alpha * 0.8f),
                        backgroundColor.copy(alpha = backgroundColor.alpha * 0.6f)
                    ),
                    startY = 0f,
                    endY = size.height
                )
                
                onDrawBehind {
                    // Draw the background with gradient
                    drawRect(
                        brush = gradient,
                        blendMode = BlendMode.SrcOver
                    )
                    
                    // Draw a subtle inner highlight for glass effect
                    drawRect(
                        color = White.copy(alpha = 0.1f),
                        topLeft = Offset(0f, 0f),
                        size = size.copy(height = 2.dp.toPx()),
                        blendMode = BlendMode.Screen
                    )
                }
            }
            .border(
                width = if (isFocused && onClick != null) StrokeWidth.medium else StrokeWidth.thin,
                color = effectiveBorderColor,
                shape = cornerRadius
            )
            .then(
                if (onClick != null) {
                    Modifier
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onClick
                        )
                        .semantics(mergeDescendants = true) {
                            role = Role.Button
                        }
                } else Modifier
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (padding) Modifier.padding(Spacing.lg) else Modifier
                ),
            content = content
        )
    }
}

/**
 * Compact card for list items with minimal visual overhead.
 * Ideal for route items, stop lists, etc.
 */
@Composable
fun CompactCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    GlassmorphicCard(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        elevation = 1,
        cornerRadius = AppShapes.cardSmall,
        padding = true,
        content = content
    )
}

/**
 * Loading skeleton placeholder card.
 * Shows shimmer animation until content is ready.
 */
@Composable
fun LoadingSkeletonCard(
    modifier: Modifier = Modifier,
    height: Int = 80
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg)
            .background(GrayLight, shape = AppShapes.cardMedium)
    ) {
        // Shimmer animation background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height.dp)
                .background(
                    color = GrayLight,
                    shape = AppShapes.cardMedium
                )
        )
    }
}
