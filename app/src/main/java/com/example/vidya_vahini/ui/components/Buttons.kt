package com.example.vidya_vahini.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.draw.drawWithCache
import com.example.vidya_vahini.ui.animation.SpringAnimations
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vidya_vahini.ui.theme.AccentAmber
import com.example.vidya_vahini.ui.theme.AccentAmberGradientEnd
import com.example.vidya_vahini.ui.theme.AccentAmberGradientStart
import com.example.vidya_vahini.ui.theme.AppShapes
import com.example.vidya_vahini.ui.theme.AnimationDuration
import com.example.vidya_vahini.ui.theme.ButtonEnabledContainer
import com.example.vidya_vahini.ui.theme.ButtonEnabledContent
import com.example.vidya_vahini.ui.theme.ButtonDisabledContainer
import com.example.vidya_vahini.ui.theme.ButtonDisabledContent
import com.example.vidya_vahini.ui.theme.ButtonHoverContainer
import com.example.vidya_vahini.ui.theme.ComponentSize
import com.example.vidya_vahini.ui.theme.GrayBorder
import com.example.vidya_vahini.ui.theme.GrayLight
import com.example.vidya_vahini.ui.theme.GrayText
import com.example.vidya_vahini.ui.theme.PrimaryGreen
import com.example.vidya_vahini.ui.theme.PrimaryGreenGradientEnd
import com.example.vidya_vahini.ui.theme.PrimaryGreenGradientStart
import com.example.vidya_vahini.ui.theme.PrimaryGreenLighter
import com.example.vidya_vahini.ui.theme.Spacing
import com.example.vidya_vahini.ui.theme.White

/**
 * Primary filled button with enhanced micro-interactions and accessibility.
 * Features:
 * - Gradient background for visual emphasis
 * - Scale animation on press (0.97x)
 * - Dynamic shadow elevation (2-6dp)
 * - Minimum 48dp touch target height
 * - Better disabled state styling
 * - Full width by default
 */
@Composable
fun VVButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = PrimaryGreen,
    contentColor: Color = White,
    borderColor: Color? = null,
    height: Dp = ComponentSize.buttonHeightLg,
    enabled: Boolean = true,
    useGradient: Boolean = true,
    contentDescription: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    
    // Enhanced spring animation for scale on press/hover
    val scale by animateFloatAsState(
        targetValue = when {
            !enabled -> 1f
            isPressed -> 0.97f
            isHovered -> 1.03f
            else -> 1f
        },
        animationSpec = SpringAnimations.gentleSpring,
        label = "buttonScale"
    )
    
    // Animation for elevation (shadow) with spring
    val elevation by animateFloatAsState(
        targetValue = when {
            !enabled -> 2f
            isPressed -> 2f
            isHovered -> 12f
            isFocused -> 10f
            else -> 6f
        },
        animationSpec = SpringAnimations.bouncySpring,
        label = "buttonElevation"
    )
    
    // Glow intensity for hover effect
    val glowIntensity by animateFloatAsState(
        targetValue = when {
            isHovered && enabled -> 1f
            isFocused && enabled -> 0.8f
            else -> 0f
        },
        animationSpec = tween(durationMillis = AnimationDuration.fastMs),
        label = "glowIntensity"
    )
    
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(height.coerceAtLeast(ComponentSize.touchTargetMin))
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .drawWithCache {
                onDrawBehind {
                    // Draw glow effect
                    if (glowIntensity > 0) {
                        drawCircle(
                            color = PrimaryGreenLighter.copy(alpha = glowIntensity * 0.3f),
                            radius = size.minDimension * 0.6f,
                            center = center,
                            blendMode = BlendMode.Screen
                        )
                    }
                }
            }
            .shadow(
                elevation = elevation.dp,
                shape = AppShapes.buttonLarge,
                clip = false,
                ambientColor = if (glowIntensity > 0) PrimaryGreenLighter.copy(alpha = 0.3f) else Color.Black,
                spotColor = if (glowIntensity > 0) PrimaryGreenLighter.copy(alpha = 0.2f) else Color.Black
            )
            .then(
                if (contentDescription != null) {
                    Modifier.semantics {
                        this.contentDescription = contentDescription
                    }
                } else Modifier
            )
            .border(
                width = if (isFocused && enabled) 2.dp else 0.dp,
                color = if (isFocused && enabled) PrimaryGreenLighter else Color.Transparent,
                shape = AppShapes.buttonLarge
            ),
        enabled = enabled,
        shape = AppShapes.buttonLarge,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (useGradient && containerColor == PrimaryGreen) {
                Color.Transparent
            } else {
                containerColor
            },
            contentColor = contentColor,
            disabledContainerColor = ButtonDisabledContainer,
            disabledContentColor = ButtonDisabledContent
        ),
        border = borderColor?.let { BorderStroke(2.dp, it) },
        contentPadding = PaddingValues(horizontal = Spacing.lg, vertical = Spacing.md),
        interactionSource = interactionSource,
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            hoveredElevation = 0.dp,
            focusedElevation = 0.dp,
            disabledElevation = 0.dp
        )
    ) {
        // Gradient background for primary buttons
        if (useGradient && containerColor == PrimaryGreen && enabled) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(AppShapes.buttonLarge)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                PrimaryGreenGradientStart,
                                PrimaryGreenGradientEnd
                            ),
                            start = Offset(0f, 0f),
                            end = Offset(100f, 100f)
                        )
                    )
            )
        }
        
        // Animated content scale
        Box(
            modifier = Modifier
                .graphicsLayer {
                    scaleX = if (isPressed && enabled) 0.98f else 1f
                    scaleY = if (isPressed && enabled) 0.98f else 1f
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontWeight = FontWeight.Black,
                fontSize = 15.sp,
                letterSpacing = 2.sp,
                modifier = Modifier.offset(y = if (isPressed && enabled) 1.dp else 0.dp)
            )
        }
    }
}

/**
 * Secondary outlined button for secondary actions.
 * Features:
 * - Border-based styling for visual hierarchy
 * - Animated border width on interaction
 * - Scale animation on press
 * - Better focus/hover states
 * - Minimum 48dp touch target height
 */
@Composable
fun VVOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color = GrayBorder,
    contentColor: Color = GrayText,
    height: Dp = ComponentSize.buttonHeightLg,
    animated: Boolean = true,
    enabled: Boolean = true,
    contentDescription: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    
    // Animation for border width
    val borderWidth by animateFloatAsState(
        targetValue = when {
            !enabled -> 1f
            isPressed && animated -> 2.5f
            isHovered && animated -> 2f
            isFocused && animated -> 2.2f
            else -> 1.5f
        },
        animationSpec = tween(durationMillis = AnimationDuration.fastMs),
        label = "borderWidth"
    )
    
    // Animation for background
    val bgColor by animateFloatAsState(
        targetValue = if (isHovered && animated && enabled) 0.05f else 0f,
        animationSpec = tween(durationMillis = AnimationDuration.fastMs),
        label = "bgAlpha"
    )
    
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(height.coerceAtLeast(ComponentSize.touchTargetMin))
            .graphicsLayer {
                scaleX = if (isPressed && animated && enabled) 0.98f else 1f
                scaleY = if (isPressed && animated && enabled) 0.98f else 1f
            }
            .then(
                if (contentDescription != null) {
                    Modifier.semantics { 
                        this.contentDescription = contentDescription 
                    }
                } else Modifier
            ),
        shape = AppShapes.buttonLarge,
        border = BorderStroke(borderWidth.dp, (if (isFocused && animated && enabled) PrimaryGreenLighter else borderColor).copy(alpha = if (enabled) 1f else 0.5f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (bgColor > 0) borderColor.copy(alpha = bgColor) else White,
            contentColor = if (enabled) contentColor else contentColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        ),
        contentPadding = PaddingValues(horizontal = Spacing.lg, vertical = Spacing.md),
        interactionSource = interactionSource,
        enabled = enabled
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.graphicsLayer {
                scaleX = if (isPressed && animated && enabled) 0.99f else 1f
                scaleY = if (isPressed && animated && enabled) 0.99f else 1f
            }
        ) {
            Text(
                text = text,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                letterSpacing = 2.sp
            )
        }
    }
}

/**
 * Accent button with amber gradient for special/secondary prominent actions.
 * Features:
 * - Amber gradient background
 * - Loading state with pulse animation
 * - Smooth scale animations
 * - Better visual emphasis
 */
@Composable
fun VVAnimatedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    height: Dp = ComponentSize.buttonHeightLg,
    enabled: Boolean = true,
    contentDescription: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Scale animation
    val scale by animateFloatAsState(
        targetValue = when {
            !enabled -> 1f
            isLoading -> 1f
            isPressed -> 0.96f
            else -> 1f
        },
        animationSpec = tween(durationMillis = AnimationDuration.fastMs),
        label = "animatedButtonScale"
    )
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height.coerceAtLeast(ComponentSize.touchTargetMin))
            .shadow(
                elevation = if (isPressed) 4.dp else 8.dp,
                shape = AppShapes.buttonLarge,
                spotColor = AccentAmber.copy(alpha = 0.3f)
            )
            .clip(AppShapes.buttonLarge)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        AccentAmberGradientStart,
                        AccentAmberGradientEnd
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(100f, 100f)
                )
            )
            .then(if (!enabled) Modifier.graphicsLayer { alpha = 0.6f } else Modifier)
            .then(
                if (contentDescription != null) {
                    Modifier.semantics { 
                        this.contentDescription = contentDescription 
                    }
                } else Modifier
            )
    ) {
        // Pulsing background effect when loading
        if (isLoading) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                AccentAmber.copy(alpha = 0.3f),
                                Color.Transparent
                            ),
                            center = Offset(0.5f, 0.5f),
                            radius = 200f
                        )
                    )
            )
        }
        
        // Button content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Spacing.lg, vertical = Spacing.md),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(AppShapes.buttonPill)
                        .background(White.copy(alpha = 0.8f))
                )
            } else {
                Text(
                    text = text,
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp,
                    letterSpacing = 2.sp,
                    color = White,
                    modifier = Modifier.offset(y = if (isPressed) 1.dp else 0.dp)
                )
            }
        }
    }
}
