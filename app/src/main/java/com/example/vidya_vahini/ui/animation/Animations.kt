package com.example.vidya_vahini.ui.animation

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.vidya_vahini.ui.theme.AnimationDuration

/**
 * Screen-level animation transitions for polished navigation feel.
 */

/**
 * Fade + Slide enter animation for screen entrance.
 * Content fades in while sliding up slightly for a smooth reveal effect.
 */
@Composable
fun ScreenEnterAnimation(
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(
            animationSpec = tween(durationMillis = AnimationDuration.standardMs, easing = EaseOut)
        ) + slideInVertically(
            animationSpec = tween(durationMillis = AnimationDuration.standardMs, easing = EaseOut),
            initialOffsetY = { 30 }
        ),
        modifier = Modifier.fillMaxSize()
    ) {
        content()
    }
}

/**
 * Staggered list item animation for LazyColumn/LazyRow content.
 * Each item animates in sequentially with a scale effect.
 * 
 * Usage in LazyColumn/Row:
 * ```
 * items(list.size) { index ->
 *     AnimatedListItem(index = index, totalItems = list.size) {
 *         YourItemContent()
 *     }
 * }
 * ```
 */
@Composable
fun AnimatedListItem(
    index: Int,
    totalItems: Int,
    content: @Composable () -> Unit
) {
    val delayMillis = (index * AnimationDuration.veryFastMs).coerceAtMost(300)
    
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(
            animationSpec = tween(
                durationMillis = AnimationDuration.standardMs,
                delayMillis = delayMillis,
                easing = EaseOut
            )
        ) + scaleIn(
            animationSpec = tween(
                durationMillis = AnimationDuration.standardMs,
                delayMillis = delayMillis,
                easing = EaseOut
            ),
            initialScale = 0.92f
        )
    ) {
        content()
    }
}

/**
 * Dialog entrance animation with scale + fade for smooth appearance.
 */
@Composable
fun DialogEnterAnimation(
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(
            animationSpec = tween(durationMillis = AnimationDuration.fastMs, easing = EaseOut)
        ) + scaleIn(
            animationSpec = tween(durationMillis = AnimationDuration.fastMs, easing = EaseOut),
            initialScale = 0.85f
        ),
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}

/**
 * Card hover animation with subtle elevation and background change.
 * Typically used with pointerInput or hoverable modifiers.
 */
fun cardHoverScale(): Float = 1.02f
fun cardPressScale(): Float = 0.98f

/**
 * Shimmer loading animation for skeleton screens.
 * Creates a gradient animation across the surface.
 */
@Composable
fun shimmerAnimation(): InfiniteTransition {
    return rememberInfiniteTransition(label = "shimmer")
}

/**
 * Pulse animation for emphasis (e.g., loading indicators, CTAs).
 * Animates scale between 1.0 and 1.1.
 */
val pulseAnimationSpec: InfiniteRepeatableSpec<Float> = infiniteRepeatable(
    animation = tween(
        durationMillis = AnimationDuration.standardMs,
        easing = LinearEasing
    ),
    repeatMode = RepeatMode.Reverse
)

/**
 * Bounce animation for interactive feedback.
 * Used when users tap buttons or cards.
 */
val bounceAnimationSpec: SpringSpec<Float> = spring(
    dampingRatio = Spring.DampingRatioMediumBouncy,
    stiffness = Spring.StiffnessMedium
)

/**
 * Status indicator rotation animation.
 * Used for loading spinners and rotating icons.
 */
@Composable
fun rotationAnimation(): Float {
    val infiniteTransition = rememberInfiniteTransition(label = "rotation")
    val rotation = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )
    return rotation.value
}

/**
 * Enhanced spring animations with different presets
 */
object SpringAnimations {
    /** Gentle spring for subtle interactions */
    val gentleSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessLow
    )
    
    /** Bouncy spring for playful feedback */
    val bouncySpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMedium
    )
    
    /** Snappy spring for quick responses */
    val snappySpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessHigh
    )
    
    /** Morphing spring for shape transformations */
    val morphSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessVeryLow
    )
}

/**
 * Staggered grid reveal animation for grid layouts
 * Animates items in a staggered pattern (row/column based)
 */
@Composable
fun StaggeredGridAnimation(
    rowIndex: Int,
    columnIndex: Int,
    totalColumns: Int,
    content: @Composable () -> Unit
) {
    val delayMillis = ((rowIndex * totalColumns + columnIndex) * AnimationDuration.veryFastMs)
        .coerceAtMost(500)
    
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(
            animationSpec = tween(
                durationMillis = AnimationDuration.standardMs,
                delayMillis = delayMillis,
                easing = EaseOut
            )
        ) + scaleIn(
            animationSpec = tween(
                durationMillis = AnimationDuration.standardMs,
                delayMillis = delayMillis,
                easing = EaseOutBack
            ),
            initialScale = 0.8f
        ) + slideInHorizontally(
            animationSpec = tween(
                durationMillis = AnimationDuration.standardMs,
                delayMillis = delayMillis,
                easing = EaseOut
            ),
            initialOffsetX = { (if (columnIndex % 2 == 0) 20 else -20) }
        )
    ) {
        content()
    }
}

/**
 * Morphing animation for shape transformation
 * Useful for buttons that change shape or icons that morph
 * Note: Using animate*AsState for shape requires experimental APIs
 * This is a simplified version that uses scale animation instead
 */
@Composable
fun MorphingAnimation(
    isActive: Boolean,
    durationMillis: Int = AnimationDuration.standardMs,
    content: @Composable () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isActive) 1.1f else 1f,
        animationSpec = tween(
            durationMillis = durationMillis,
            easing = EaseInOut
        ),
        label = "morphScale"
    )
    
    Box(
        modifier = Modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
    ) {
        content()
    }
}

/**
 * Parallax scrolling effect for depth
 * Creates a subtle parallax movement based on scroll position
 */
@Composable
fun ParallaxEffect(
    scrollOffset: Float,
    intensity: Float = 0.5f,
    content: @Composable () -> Unit
) {
    val parallaxOffset = scrollOffset * intensity
    
    Box(
        modifier = Modifier
            .graphicsLayer {
                translationY = parallaxOffset
            }
    ) {
        content()
    }
}

/**
 * Ripple/wave animation for touch feedback
 * Creates expanding circle effect from touch point
 */
@Composable
fun RippleAnimation(
    isActive: Boolean,
    centerX: Float = 0.5f,
    centerY: Float = 0.5f,
    content: @Composable () -> Unit
) {
    val radius by animateFloatAsState(
        targetValue = if (isActive) 1f else 0f,
        animationSpec = tween(
            durationMillis = AnimationDuration.fastMs,
            easing = EaseOut
        ),
        label = "rippleRadius"
    )
    
    val alpha by animateFloatAsState(
        targetValue = if (isActive) 0.3f else 0f,
        animationSpec = tween(
            durationMillis = AnimationDuration.fastMs,
            easing = EaseOut
        ),
        label = "rippleAlpha"
    )
    
    Box(
        modifier = Modifier
            .drawWithCache {
                onDrawBehind {
                    if (radius > 0) {
                        drawCircle(
                            color = Color.White.copy(alpha = alpha),
                            radius = size.minDimension * radius,
                            center = Offset(
                                size.width * centerX,
                                size.height * centerY
                            )
                        )
                    }
                }
            }
    ) {
        content()
    }
}

/**
 * Expansion animation for collapsible content.
 * Smoothly expands/collapses with fade effect.
 */
@Composable
fun ContentExpansionAnimation(
    isExpanded: Boolean,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = isExpanded,
        enter = expandVertically(
            animationSpec = tween(durationMillis = AnimationDuration.standardMs, easing = EaseOut)
        ) + fadeIn(
            animationSpec = tween(durationMillis = AnimationDuration.standardMs, easing = EaseOut)
        ),
        exit = shrinkVertically(
            animationSpec = tween(durationMillis = AnimationDuration.fastMs, easing = EaseIn)
        ) + fadeOut(
            animationSpec = tween(durationMillis = AnimationDuration.fastMs, easing = EaseIn)
        )
    ) {
        content()
    }
}

/**
 * Floating animation for subtle hover effect
 * Creates gentle up/down movement
 */
@Composable
fun FloatingAnimation(
    amplitude: Float = 4f,
    durationMillis: Int = 3000,
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "floating")
    val offsetY = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = amplitude,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = durationMillis,
                easing = EaseInOut
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatOffset"
    )
    
    Box(
        modifier = Modifier
            .graphicsLayer {
                translationY = offsetY.value
            }
    ) {
        content()
    }
}

/**
 * Glow/pulse animation for emphasis
 * Creates a glowing border or background effect
 */
@Composable
fun GlowAnimation(
    isActive: Boolean,
    color: Color = Color.White,
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val glowIntensity = infiniteTransition.animateFloat(
        initialValue = if (isActive) 0f else 0f,
        targetValue = if (isActive) 1f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1500,
                easing = EaseInOut
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowIntensity"
    )
    
    Box(
        modifier = Modifier
            .drawWithCache {
                onDrawBehind {
                    if (glowIntensity.value > 0) {
                        drawRect(
                            color = color.copy(alpha = glowIntensity.value * 0.2f),
                            blendMode = BlendMode.Screen
                        )
                    }
                }
            }
    ) {
        content()
    }
}
