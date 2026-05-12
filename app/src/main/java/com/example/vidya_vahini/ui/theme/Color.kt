package com.example.vidya_vahini.ui.theme

import androidx.compose.ui.graphics.Color

// ── Vidya-Vahini Enhanced Brand Palette ──────────────────────────────────────

// ═════════════════════════════════════════════════════════════════════════════
// CORE BRAND COLORS
// ═════════════════════════════════════════════════════════════════════════════

// Primary Green - Main brand color
val PrimaryGreen         = Color(0xFF1B5E20) // Deep Green (primary action)
val PrimaryGreenLight    = Color(0xFF2E7D32) // Medium Green
val PrimaryGreenLighter  = Color(0xFF43A047) // Light Green (hover/focus)
val PrimaryGreenLightest = Color(0xFFC8E6C9) // Very Light Green (background/disabled)

// Accent Amber - Highlights & special actions
val AccentAmber          = Color(0xFFFF6F00) // Deep Amber (primary accent)
val AccentAmberLight     = Color(0xFFFF9800) // Medium Amber
val AccentAmberLighter   = Color(0xFFFFB74D) // Light Amber (hover/focus)
val AccentAmberLightest  = Color(0xFFFFE0B2) // Very Light Amber (background)

// Alert Red - Warnings, errors, breakdowns
val AlertRed             = Color(0xFFD32F2F) // Deep Red (error/warning)
val AlertRedLight        = Color(0xFFEF5350) // Medium Red
val AlertRedLighter      = Color(0xFFF44336) // Light Red (hover/focus)
val AlertRedLightest     = Color(0xFFFFCDD2) // Very Light Red (background)

// Background Cream - Main background
val BackgroundCream      = Color(0xFFFFF8E1) // Warm Cream
val BackgroundCreamDark  = Color(0xFFFFF3CD) // Slightly darker cream (sections)

// ═════════════════════════════════════════════════════════════════════════════
// SEMANTIC COLORS - State & Meaning
// ═════════════════════════════════════════════════════════════════════════════

// Success States
val SuccessGreen         = Color(0xFF388E3C) // Success/Positive action
val SuccessGreenLight    = Color(0xFF66BB6A) // Success hover
val SuccessGreenLightest = Color(0xFFC8E6C9) // Success background

// Warning States
val WarningOrange        = Color(0xFFFF9800) // Warning/Caution
val WarningOrangeLight   = Color(0xFFFFB74D) // Warning hover
val WarningOrangeLightest= Color(0xFFFFE0B2) // Warning background

// Info States
val InfoBlue             = Color(0xFF2196F3) // Info/Informational
val InfoBlueLighter      = Color(0xFF64B5F6) // Info hover
val InfoBlueLightest     = Color(0xFFBBDEFB) // Info background

// ═════════════════════════════════════════════════════════════════════════════
// NEUTRAL PALETTE - Text, Borders, Surfaces
// ═════════════════════════════════════════════════════════════════════════════

// Text Colors
val DarkText             = Color(0xFF212121) // Primary text (high contrast)
val DarkTextSecondary    = Color(0xFF424242) // Secondary text (medium contrast)
val SecondaryText        = Color(0xFF757575) // Semantic alias for tertiary text
val GrayText             = Color(0xFF757575) // Tertiary text (lower contrast)
val GrayTextLight        = Color(0xFF9E9E9E) // Disabled text
val GrayTextLighter      = Color(0xFFBDBDBD) // Placeholder text

// Border & Divider Colors
val GrayBorder           = Color(0xFFE0E0E0) // Subtle borders
val GrayBorderMedium     = Color(0xFFCECECE) // Medium borders
val GrayBorderDark       = Color(0xFFBDBDBD) // Strong borders

// Gray Shades for Surfaces
val GrayLight            = Color(0xFFF5F5F5) // Lightest background
val GrayLightMedium      = Color(0xFFEEEEEE) // Light background
val GrayMedium           = Color(0xFF9E9E9E) // Medium gray
val GrayDark             = Color(0xFF616161) // Dark gray

// White & Black
val White                = Color(0xFFFFFFFF) // Cards, surfaces
val Black                = Color(0xFF000000) // Pure black (minimal use)
val BlackLight           = Color(0xFF1A1A1A) // Slightly lighter black

// ═════════════════════════════════════════════════════════════════════════════
// TRANSPARENCY & OVERLAY COLORS
// ═════════════════════════════════════════════════════════════════════════════

// Semi-transparent overlays (for hover, focus, disabled states)
val PrimaryGreenTransparent12  = PrimaryGreen.copy(alpha = 0.12f)
val PrimaryGreenTransparent20  = PrimaryGreen.copy(alpha = 0.20f)
val PrimaryGreenTransparent08  = PrimaryGreen.copy(alpha = 0.08f)

val AccentAmberTransparent12   = AccentAmber.copy(alpha = 0.12f)
val AccentAmberTransparent20   = AccentAmber.copy(alpha = 0.20f)
val AccentAmberTransparent08   = AccentAmber.copy(alpha = 0.08f)

val AlertRedTransparent12      = AlertRed.copy(alpha = 0.12f)
val AlertRedTransparent20      = AlertRed.copy(alpha = 0.20f)
val AlertRedTransparent08      = AlertRed.copy(alpha = 0.08f)

val WhiteTransparent80         = White.copy(alpha = 0.80f) // Glassmorphism
val WhiteTransparent85         = White.copy(alpha = 0.85f) // Glassmorphism
val WhiteTransparent90         = White.copy(alpha = 0.90f) // Glassmorphism
val BlackTransparent12         = Black.copy(alpha = 0.12f) // Scrim
val BlackTransparent32         = Black.copy(alpha = 0.32f) // Scrim (darker)
val BlackTransparent56         = Black.copy(alpha = 0.56f) // Modal scrim

// ═════════════════════════════════════════════════════════════════════════════
// COMPONENT STATE COLORS
// ═════════════════════════════════════════════════════════════════════════════

// Button States
val ButtonEnabledContainer    = PrimaryGreen
val ButtonEnabledContent      = White
val ButtonDisabledContainer   = GrayLight
val ButtonDisabledContent     = GrayTextLight
val ButtonHoverContainer      = PrimaryGreenLighter
val ButtonFocusContainer      = PrimaryGreenLight
val ButtonPressedContainer    = PrimaryGreen.copy(alpha = 0.95f)

// Card States
val CardSurfaceDefault        = White
val CardSurfaceHover          = GrayLight
val CardBorderDefault         = GrayBorder
val CardBorderHover           = GrayBorderMedium
val CardShadowDefault         = BlackTransparent12
val CardShadowHover           = BlackTransparent32

// Input Field States
val InputFieldBorderDefault   = GrayBorder
val InputFieldBorderFocus     = PrimaryGreen
val InputFieldBorderError     = AlertRed
val InputFieldBackgroundDefault = White
val InputFieldBackgroundFocus  = GrayLight
val InputFieldBackgroundError  = AlertRedLightest

// ═════════════════════════════════════════════════════════════════════════════
// GRADIENT VARIANTS (Use sparingly)
// ═════════════════════════════════════════════════════════════════════════════

val PrimaryGreenGradientStart = Color(0xFF1B5E20)
val PrimaryGreenGradientEnd   = Color(0xFF4CAF50)
val AccentAmberGradientStart  = Color(0xFFFF6F00)
val AccentAmberGradientEnd    = Color(0xFFFFB74D)
val BackgroundGradientStart   = Color(0xFFFFF8E1)
val BackgroundGradientEnd     = Color(0xFFF5F0E6)

// ═════════════════════════════════════════════════════════════════════════════
// SHADOW & DEPTH COLORS
// ═════════════════════════════════════════════════════════════════════════════

val ShadowLight               = Color(0x1A000000)  // Elevation 1-2dp
val ShadowMedium              = Color(0x33000000)  // Elevation 4-8dp
val ShadowDark                = Color(0x4D000000)  // Elevation 12dp+
