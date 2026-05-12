package com.example.vidya_vahini.ui.theme

import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

/**
 * Unified spacing and dimension tokens for VidyaVahini application.
 * Ensures consistent 8dp grid-based spacing across all screens and components.
 */
object Spacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
    val xxxl = 48.dp
}

/**
 * Size tokens for consistent component dimensions.
 */
object ComponentSize {
    val iconXs = 16.dp
    val iconSm = 20.dp
    val iconMd = 24.dp
    val iconLg = 32.dp
    val iconXl = 48.dp
    
    val avatarXs = 24.dp
    val avatarSm = 32.dp
    val avatarMd = 40.dp
    val avatarLg = 56.dp
    val avatarXl = 72.dp
    
    val touchTargetMin = 48.dp
    
    val buttonHeightXs = 36.dp
    val buttonHeightSm = 40.dp
    val buttonHeightMd = 48.dp
    val buttonHeightLg = 56.dp
    val buttonHeightXl = 64.dp
    
    val inputFieldHeight = 48.dp
    
    val elevationNone = 0.dp
    val elevationSm = 2.dp
    val elevationMd = 4.dp
    val elevationLg = 8.dp
    val elevationXl = 12.dp
}

/**
 * Corner radius tokens aligned with Material3 shape scale.
 */
object CornerRadius {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
}

/**
 * Animation duration tokens for consistent micro-interactions.
 */
object AnimationDuration {
    val veryFastMs = 100
    val fastMs = 150
    val standardMs = 300
    val slowMs = 500
    val verySlowMs = 800
}

/**
 * Stroke/Border width tokens.
 */
object StrokeWidth {
    val thin = 1.dp
    val medium = 2.dp
    val thick = 3.dp
}
