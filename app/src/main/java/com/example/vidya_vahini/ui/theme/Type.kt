package com.example.vidya_vahini.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val BrandFont = FontFamily.SansSerif

// ═════════════════════════════════════════════════════════════════════════════
// MATERIAL3 TYPOGRAPHY SCALE
// ═════════════════════════════════════════════════════════════════════════════
// Enhanced typography with improved line heights for better readability and
// visual hierarchy. All styles include increased line height for accessibility.

val Typography = Typography(
    // ─────────────────────────────────────────────────────────────────────────
    // Display Styles - For large hero text (headings, big CTAs)
    // ─────────────────────────────────────────────────────────────────────────
    displayLarge = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Black,
        fontSize = 48.sp,
        lineHeight = 64.sp,  // Increased from 56sp for better readability
        letterSpacing = (-0.5).sp
    ),
    displayMedium = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Black,
        fontSize = 36.sp,
        lineHeight = 48.sp,  // Increased from 44sp
        letterSpacing = 0.sp
    ),
    displaySmall = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Black,
        fontSize = 30.sp,
        lineHeight = 40.sp,  // Increased from 38sp
        letterSpacing = 0.sp
    ),
    
    // ─────────────────────────────────────────────────────────────────────────
    // Headline Styles - For section titles and primary content headers
    // ─────────────────────────────────────────────────────────────────────────
    headlineLarge = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 44.sp,  // Increased from 40sp
        letterSpacing = 0.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 36.sp,  // Increased from 32sp
        letterSpacing = 0.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 32.sp,  // Increased from 28sp
        letterSpacing = 0.sp
    ),
    
    // ─────────────────────────────────────────────────────────────────────────
    // Title Styles - For card titles, section headers, important text
    // ─────────────────────────────────────────────────────────────────────────
    titleLarge = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 32.sp,  // Increased from 28sp
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 28.sp,  // Increased from 24sp
        letterSpacing = 0.1.sp
    ),
    titleSmall = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,  // Increased from 22sp
        letterSpacing = 0.1.sp
    ),
    
    // ─────────────────────────────────────────────────────────────────────────
    // Body Styles - For main content and body text
    // ─────────────────────────────────────────────────────────────────────────
    bodyLarge = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 28.sp,  // Increased from 26sp
        letterSpacing = 0.5.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 26.sp,  // Increased from 24sp
        letterSpacing = 0.25.sp
    ),
    bodySmall = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 22.sp,  // Increased from 20sp
        letterSpacing = 0.4.sp
    ),
    
    // ─────────────────────────────────────────────────────────────────────────
    // Label Styles - For buttons, captions, labels, UI labels
    // ─────────────────────────────────────────────────────────────────────────
    labelLarge = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    labelMedium = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 20.sp,  // Increased from 18sp
        letterSpacing = 0.5.sp
    ),
    labelSmall = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 18.sp,  // Increased from 16sp
        letterSpacing = 0.5.sp
    )
)

// ═════════════════════════════════════════════════════════════════════════════
// SEMANTIC TEXT STYLE ALIASES
// ═════════════════════════════════════════════════════════════════════════════
// Use these semantic names for consistent text usage across screens.
// Example: Text(..., style = AppTextStyle.routeTitle)

object AppTextStyle {
    // ─ Titles & Headlines ─
    val screenTitle = Typography.titleLarge
    val cardTitle = Typography.titleMedium
    val sectionHeader = Typography.headlineMedium
    val largeTitle = Typography.displaySmall
    
    // ─ Buttons ─
    val buttonText = Typography.labelLarge
    val buttonTextSmall = Typography.labelMedium
    
    // ─ Body Content ─
    val bodyContent = Typography.bodyMedium
    val bodyContentLarge = Typography.bodyLarge
    val bodyContentSmall = Typography.bodySmall
    
    // ─ Labels & Metadata ─
    val caption = Typography.labelSmall
    val label = Typography.labelMedium
    val metadata = Typography.labelSmall.copy(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.3.sp
    )
    
    // ─ Route/Trip Information ─
    val routeName = Typography.titleMedium.copy(fontWeight = FontWeight.Bold)
    val routeStatus = Typography.bodyMedium
    val stopName = Typography.bodyMedium
    
    // ─ ETA/Time Display ─
    val etaTime = Typography.displaySmall.copy(
        fontSize = 48.sp,
        lineHeight = 64.sp,
        fontWeight = FontWeight.Black
    )
    val etaSubtext = Typography.labelMedium
    
    // ─ Status Messages ─
    val statusMessage = Typography.bodyMedium
    val errorMessage = Typography.bodySmall.copy(
        fontSize = 13.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.4.sp
    )
    
    // ─ Secondary Text ─
    val secondaryText = Typography.bodySmall
    val tertiaryText = Typography.labelSmall
    val placeholderText = Typography.bodySmall
    
    // ─ Disabled Text ─
    val disabledText = Typography.bodySmall.copy(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.4.sp
    )
}
