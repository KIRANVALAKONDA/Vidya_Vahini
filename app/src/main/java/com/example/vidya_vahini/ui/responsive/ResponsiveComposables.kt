package com.example.vidya_vahini.ui.responsive

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

data class ResponsiveLayoutConfig(
    val layoutMode: LayoutMode,
    val windowWidthSizeClass: WindowWidthSizeClass,
    val columnCount: Int,
    val horizontalPadding: androidx.compose.ui.unit.Dp,
    val verticalPadding: androidx.compose.ui.unit.Dp,
    val fontScale: Float,
    val isLargeScreen: Boolean
)

@Composable
fun rememberResponsiveLayoutConfig(): ResponsiveLayoutConfig {
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    
    val windowWidthSizeClass = when {
        screenWidthDp < 600 -> WindowWidthSizeClass.Compact
        screenWidthDp < 840 -> WindowWidthSizeClass.Medium
        else -> WindowWidthSizeClass.Expanded
    }
    
    val layoutMode = getLayoutMode(windowWidthSizeClass)
    val columnCount = ResponsiveGrid.getColumnCount(windowWidthSizeClass)
    val horizontalPadding = ResponsivePadding.getHorizontalPadding(windowWidthSizeClass)
    val verticalPadding = ResponsivePadding.getVerticalPadding(windowWidthSizeClass)
    val fontScale = ResponsiveTextScale.getScale(windowWidthSizeClass)
    val isLargeScreen = windowWidthSizeClass != WindowWidthSizeClass.Compact
    
    return ResponsiveLayoutConfig(
        layoutMode = layoutMode,
        windowWidthSizeClass = windowWidthSizeClass,
        columnCount = columnCount,
        horizontalPadding = horizontalPadding,
        verticalPadding = verticalPadding,
        fontScale = fontScale,
        isLargeScreen = isLargeScreen
    )
}

@Composable
fun AdaptiveLayout(
    compactContent: @Composable () -> Unit,
    expandedContent: @Composable () -> Unit = compactContent
) {
    val layoutConfig = rememberResponsiveLayoutConfig()
    if (layoutConfig.isLargeScreen) {
        expandedContent()
    } else {
        compactContent()
    }
}

@Composable
fun adaptivePadding(): androidx.compose.foundation.layout.PaddingValues {
    val config = rememberResponsiveLayoutConfig()
    return androidx.compose.foundation.layout.PaddingValues(
        horizontal = config.horizontalPadding,
        vertical = config.verticalPadding
    )
}

@Composable
fun adaptiveSpacing(): androidx.compose.ui.unit.Dp {
    val config = rememberResponsiveLayoutConfig()
    return config.verticalPadding
}

@Composable
fun isLandscape(): Boolean {
    val configuration = LocalConfiguration.current
    return configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
}

@Composable
fun isPortrait(): Boolean {
    val configuration = LocalConfiguration.current
    return configuration.orientation == android.content.res.Configuration.ORIENTATION_PORTRAIT
}

@Composable
fun screenDimensions(): Pair<androidx.compose.ui.unit.Dp, androidx.compose.ui.unit.Dp> {
    val configuration = LocalConfiguration.current
    return Pair(
        configuration.screenWidthDp.dp,
        configuration.screenHeightDp.dp
    )
}
