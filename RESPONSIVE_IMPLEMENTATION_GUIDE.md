/**
 * ═════════════════════════════════════════════════════════════════════════════
 * RESPONSIVE DESIGN - IMPLEMENTATION GUIDE
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * Quick Start: How to Make Screens Responsive
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * EXAMPLE 1: Simple Responsive Padding
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * BEFORE (Hardcoded padding):
 * ```kotlin
 * Column(
 *     modifier = Modifier
 *         .fillMaxSize()
 *         .padding(horizontal = 16.dp, vertical = 16.dp)
 * ) {
 *     // Content
 * }
 * ```
 * 
 * AFTER (Responsive):
 * ```kotlin
 * Column(
 *     modifier = Modifier
 *         .fillMaxSize()
 *         .padding(adaptivePadding())
 * ) {
 *     // Content - automatically scales on different screens
 * }
 * ```
 * 
 * Result:
 * • Compact (< 600dp): 16dp horizontal, 16dp vertical
 * • Medium (600-839dp): 24dp horizontal, 20dp vertical
 * • Expanded (>= 840dp): 48dp horizontal, 32dp vertical
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * EXAMPLE 2: Conditional Layout Based on Screen Size
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * BEFORE (Same layout on all screens):
 * ```kotlin
 * @Composable
 * fun MyScreen() {
 *     LazyColumn {
 *         items(routes) { route ->
 *             RouteCard(route)
 *         }
 *     }
 * }
 * ```
 * 
 * AFTER (Responsive):
 * ```kotlin
 * @Composable
 * fun MyScreen() {
 *     val layoutConfig = rememberResponsiveLayoutConfig()
 *     
 *     when (layoutConfig.layoutMode) {
 *         LayoutMode.SINGLE_COLUMN -> {
 *             LazyColumn {
 *                 items(routes) { route ->
 *                     RouteCard(route)
 *                 }
 *             }
 *         }
 *         LayoutMode.TWO_COLUMN -> {
 *             LazyColumn {
 *                 items(routes.chunked(2)) { routePair ->
 *                     Row(modifier = Modifier.fillMaxWidth()) {
 *                         RouteCard(routePair[0], modifier = Modifier.weight(1f))
 *                         if (routePair.size > 1) {
 *                             RouteCard(routePair[1], modifier = Modifier.weight(1f))
 *                         }
 *                     }
 *                 }
 *             }
 *         }
 *         LayoutMode.THREE_COLUMN -> {
 *             // Three column grid layout
 *         }
 *     }
 * }
 * ```
 * 
 * Result:
 * • Phones: Single column - one route per row
 * • Tablets portrait: Two columns - two routes side-by-side
 * • Tablets landscape: Three columns - three routes side-by-side
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * EXAMPLE 3: Landscape-Specific Layout
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * BEFORE (Same layout in all orientations):
 * ```kotlin
 * @Composable
 * fun TrackerScreen(viewModel: TrackerViewModel) {
 *     Column {
 *         HeaderRegion()
 *         LiveRouteMapCard()
 *         ActionButtons()
 *     }
 * }
 * ```
 * 
 * AFTER (Landscape-optimized):
 * ```kotlin
 * @Composable
 * fun TrackerScreen(viewModel: TrackerViewModel) {
 *     val landscape = isLandscape()
 *     
 *     if (landscape) {
 *         Row(modifier = Modifier.fillMaxSize()) {
 *             Column(modifier = Modifier.weight(1f)) {
 *                 HeaderRegion()
 *             }
 *             Column(modifier = Modifier.weight(1f)) {
 *                 LiveRouteMapCard()
 *                 ActionButtons()
 *             }
 *         }
 *     } else {
 *         Column {
 *             HeaderRegion()
 *             LiveRouteMapCard()
 *             ActionButtons()
 *         }
 *     }
 * }
 * ```
 * 
 * Result:
 * • Portrait: Vertical stack of components
 * • Landscape: Header on left, content on right (maximize screen usage)
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * EXAMPLE 4: Responsive Font Sizes
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * BEFORE (Hardcoded size):
 * ```kotlin
 * Text(
 *     text = \"Route Information\",
 *     style = MaterialTheme.typography.headlineSmall
 * )
 * ```
 * 
 * AFTER (Responsive):
 * ```kotlin
 * Text(
 *     text = \"Route Information\",
 *     style = MaterialTheme.typography.headlineSmall.copy(
 *         fontSize = MaterialTheme.typography.headlineSmall.fontSize * 
 *                    rememberResponsiveLayoutConfig().fontScale
 *     )
 * )
 * ```
 * 
 * Or better - use AppTextStyle semantic aliases (already built-in):
 * ```kotlin
 * Text(
 *     text = \"Route Information\",
 *     style = AppTextStyle.cardTitle  // Uses semantic sizing
 * )
 * ```
 * 
 * Result:
 * • Phones: 28sp
 * • Tablets portrait: 29.4sp (+5%)
 * • Tablets landscape: 30.8sp (+10%)
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * EXAMPLE 5: Adaptive Component Sizing
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * Current approach (all screens same size):
 * ```kotlin
 * Icon(
 *     imageVector = Icons.Outlined.DirectionsBus,
 *     modifier = Modifier.size(ComponentSize.iconMd)  // 24dp
 * )
 * ```
 * 
 * Future enhancement (for Phase 6+):
 * ```kotlin
 * val config = rememberResponsiveLayoutConfig()
 * val iconSize = when (config.layoutMode) {
 *     LayoutMode.SINGLE_COLUMN -> ComponentSize.iconMd
 *     LayoutMode.TWO_COLUMN -> ComponentSize.iconMd
 *     LayoutMode.THREE_COLUMN -> ComponentSize.iconLg  // 32dp
 * }
 * Icon(
 *     imageVector = Icons.Outlined.DirectionsBus,
 *     modifier = Modifier.size(iconSize)
 * )
 * ```
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * API REFERENCE
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * Responsive Design Composables:
 * 
 * 1. rememberResponsiveLayoutConfig(): ResponsiveLayoutConfig
 *    • Returns: Object with layoutMode, windowWidthSizeClass, etc.
 *    • Use when: Need to make layout decisions
 * 
 * 2. AdaptiveLayout(compactContent, expandedContent)
 *    • Params: Two lambda functions (composables)
 *    • Use when: Simple if-else between two layouts
 * 
 * 3. adaptivePadding(): PaddingValues
 *    • Returns: PaddingValues(horizontal, vertical)
 *    • Use when: Applying padding to containers
 * 
 * 4. adaptiveSpacing(): Dp
 *    • Returns: Single Dp value
 *    • Use when: Adding Spacer components
 * 
 * 5. isLandscape(): Boolean
 *    • Returns: true if landscape, false if portrait
 *    • Use when: Checking device orientation
 * 
 * 6. isPortrait(): Boolean
 *    • Returns: true if portrait, false if landscape
 *    • Use when: Checking device orientation
 * 
 * 7. screenDimensions(): Pair<Dp, Dp>
 *    • Returns: (width, height) of current screen
 *    • Use when: Precise dimension calculations needed
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * LAYOUT MODE ENUM
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * enum class LayoutMode {
 *     SINGLE_COLUMN,    // < 600dp (phones portrait)
 *     TWO_COLUMN,       // 600-839dp (tablets portrait)
 *     THREE_COLUMN      // >= 840dp (tablets landscape)
 * }
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * TESTING YOUR RESPONSIVE LAYOUTS
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * In Android Studio Emulator:
 * 1. Rotate device: Cmd+Left/Right (Mac) or Ctrl+Right (Windows)
 * 2. Resize window: Drag corner of emulator window
 * 3. Select device: AVD with specific screen size (5.5\", 7\", 10\")
 * 
 * Device Templates:
 * • Pixel 4 (5.7\") - Compact
 * • Pixel Tablet (10.95\") - Expanded
 * • Nexus 7 (7\") - Medium
 * • Nexus 10 (10.1\") - Expanded
 * • Foldable (5.3\" inner, 7.3\" outer) - Compact/Medium/Expanded
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * BEST PRACTICES
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * ✓ DO:
 * • Use Spacing tokens for all padding/margin
 * • Use ComponentSize tokens for all sizing
 * • Use rememberResponsiveLayoutConfig() for complex decisions
 * • Test on multiple screen sizes (5.5\", 7\", 10\")
 * • Test in both portrait and landscape orientations
 * • Ensure 48dp minimum touch targets on all sizes
 * • Use semantic color naming from theme
 * 
 * ✗ DON'T:
 * • Hardcode padding values (use Spacing.*)
 * • Use exact pixel dimensions outside design system
 * • Assume square/fixed aspect ratios
 * • Forget to test landscape orientation
 * • Use tiny touch targets (< 48dp)
 * • Hardcode text colors (use theme colors)
 * 
 * ═════════════════════════════════════════════════════════════════════════════
 * MIGRATION CHECKLIST
 * ═════════════════════════════════════════════════════════════════════════════
 * 
 * To make an existing screen fully responsive:
 * 
 * [ ] Review all hardcoded padding/margin values
 * [ ] Replace with Spacing tokens (sm, md, lg, xl, xxl, xxxl)
 * [ ] Review all button/icon sizes
 * [ ] Ensure all are >= 48dp touch targets
 * [ ] Check typography sizes
 * [ ] Verify contrast ratios (4.5:1 minimum)
 * [ ] Test on 5.5\" phone (compact)
 * [ ] Test on 7\" tablet (medium)
 * [ ] Test on 10\" tablet (expanded)
 * [ ] Test in portrait and landscape
 * [ ] Verify all interactive elements accessible
 * [ ] Add contentDescription to all buttons
 * [ ] Test with keyboard navigation
 * \n * ═════════════════════════════════════════════════════════════════════════════
 */
