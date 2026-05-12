package com.example.vidya_vahini.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ═════════════════════════════════════════════════════════════════════════════
// VIDYA-VAHINI COLOR SCHEME
// ═════════════════════════════════════════════════════════════════════════════
// Enhanced Material3 color scheme with improved contrast ratios and semantic colors.
// Designed for accessibility (WCAG AA minimum) and visual hierarchy.

private val VidyaVahiniColorScheme = lightColorScheme(
    // ─ Primary Colors ─────────────────────────────────────────────────────────
    // Used for primary actions, highlights, focus states
    primary = PrimaryGreen,
    onPrimary = White,
    primaryContainer = PrimaryGreenLightest,
    onPrimaryContainer = PrimaryGreen,
    
    // ─ Secondary Colors ───────────────────────────────────────────────────────
    // Used for secondary actions and accents
    secondary = AccentAmber,
    onSecondary = White,
    secondaryContainer = AccentAmberLightest,
    onSecondaryContainer = AccentAmber,
    
    // ─ Tertiary Colors ────────────────────────────────────────────────────────
    // Used for alternative accents and special states
    tertiary = SuccessGreen,
    onTertiary = White,
    tertiaryContainer = SuccessGreenLightest,
    onTertiaryContainer = SuccessGreen,
    
    // ─ Background & Surface ───────────────────────────────────────────────────
    background = BackgroundCream,
    onBackground = DarkText,
    
    surface = White,
    onSurface = DarkText,
    surfaceVariant = GrayLight,
    onSurfaceVariant = DarkTextSecondary,
    
    // ─ Error States ────────────────────────────────────────────────────────────
    error = AlertRed,
    onError = White,
    errorContainer = AlertRedLightest,
    onErrorContainer = AlertRed,
    
    // ─ Outlines & Borders ──────────────────────────────────────────────────────
    outline = GrayBorderMedium,
    outlineVariant = GrayBorder,
    
    // ─ Inverse Colors (for snackbars, modals) ─────────────────────────────────
    inverseSurface = DarkText,
    inverseOnSurface = White,
    inversePrimary = PrimaryGreenLight
)

// ═════════════════════════════════════════════════════════════════════════════
// MATERIAL3 SHAPES
// ═════════════════════════════════════════════════════════════════════════════
private val appShapes = Shapes(
    extraSmall = AppShapes.buttonSmall,
    small = AppShapes.cardSmall,
    medium = AppShapes.cardMedium,
    large = AppShapes.cardLarge
)

@Composable
fun VidyaVahiniTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VidyaVahiniColorScheme,
        typography = Typography,
        shapes = appShapes,
        content = content
    )
}
