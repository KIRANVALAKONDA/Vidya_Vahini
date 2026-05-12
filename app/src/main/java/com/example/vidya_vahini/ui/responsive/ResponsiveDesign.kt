package com.example.vidya_vahini.ui.responsive

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.unit.dp

/**
 * Responsive design helpers for adaptive layouts across different screen sizes.
 */

object ResponsivePadding {
    fun getHorizontalPadding(windowWidthSizeClass: WindowWidthSizeClass) = when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> 16.dp
        WindowWidthSizeClass.Medium -> 24.dp
        WindowWidthSizeClass.Expanded -> 48.dp
        else -> 16.dp
    }
    
    fun getVerticalPadding(windowWidthSizeClass: WindowWidthSizeClass) = when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> 16.dp
        WindowWidthSizeClass.Medium -> 20.dp
        WindowWidthSizeClass.Expanded -> 32.dp
        else -> 16.dp
    }
}

enum class LayoutMode {
    SINGLE_COLUMN,
    TWO_COLUMN,
    THREE_COLUMN
}

fun getLayoutMode(windowWidthSizeClass: WindowWidthSizeClass): LayoutMode = when (windowWidthSizeClass) {
    WindowWidthSizeClass.Compact -> LayoutMode.SINGLE_COLUMN
    WindowWidthSizeClass.Medium -> LayoutMode.TWO_COLUMN
    WindowWidthSizeClass.Expanded -> LayoutMode.THREE_COLUMN
    else -> LayoutMode.SINGLE_COLUMN
}

object ResponsiveGrid {
    fun getColumnCount(windowWidthSizeClass: WindowWidthSizeClass): Int = when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> 1
        WindowWidthSizeClass.Medium -> 2
        WindowWidthSizeClass.Expanded -> 3
        else -> 1
    }
}

object ResponsiveTextScale {
    fun getScale(windowWidthSizeClass: WindowWidthSizeClass): Float = when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact -> 1.0f
        WindowWidthSizeClass.Medium -> 1.05f
        WindowWidthSizeClass.Expanded -> 1.1f
        else -> 1.0f
    }
}

data class SafeAreaInsets(
    val top: androidx.compose.ui.unit.Dp = 0.dp,
    val bottom: androidx.compose.ui.unit.Dp = 0.dp,
    val start: androidx.compose.ui.unit.Dp = 0.dp,
    val end: androidx.compose.ui.unit.Dp = 0.dp
)
