package com.example.vidya_vahini.ui.screens

import android.content.Intent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vidya_vahini.ui.components.VVButton
import com.example.vidya_vahini.ui.components.VVOutlinedButton
import com.example.vidya_vahini.ui.theme.*
import com.example.vidya_vahini.ui.viewmodel.DataFreshness
import com.example.vidya_vahini.ui.viewmodel.TrackerViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackerScreen(
    viewModel: TrackerViewModel,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val freshness = viewModel.freshness
    val isBreakdown = viewModel.isBreakdown
    val breakdownReason = viewModel.breakdownReason
    val isTripCompleted = viewModel.isTripCompleted

    val heroBgColor by animateColorAsState(
        targetValue = if (isBreakdown) AlertRed else freshness.color,
        animationSpec = tween(AnimationDuration.verySlowMs),
        label = "heroBg"
    )
    
    val contentColor = if (freshness == DataFreshness.STALE && !isBreakdown) DarkText else White

    var showBreakdownSheet by remember { mutableStateOf(false) }
    var showPingSheet      by remember { mutableStateOf(false) }
    var showResetSheet     by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(ComponentSize.elevationXl, RoundedCornerShape(topStart = CornerRadius.xxl, topEnd = CornerRadius.xxl)),
                color = White,
                shape = RoundedCornerShape(topStart = CornerRadius.xxl, topEnd = CornerRadius.xxl)
            ) {
                Column(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(Spacing.xl),
                    verticalArrangement = Arrangement.spacedBy(Spacing.lg)
                ) {
                    if (isTripCompleted) {
                        // Premium Safe Arrival Sharing Button using design tokens
                        VVButton(
                            text = "SHARE SAFE ARRIVAL",
                            onClick = {
                                val sendIntent: Intent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, viewModel.getShareMessage())
                                    type = "text/plain"
                                }
                                val shareIntent = Intent.createChooser(sendIntent, null)
                                context.startActivity(shareIntent)
                            },
                            containerColor = SuccessGreen
                        )
                    } else {
                        PingButton(
                            onClick = { showPingSheet = true },
                            lastPingTime = viewModel.pingTimestamp,
                            enabled = !isBreakdown
                        )
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
                        VVOutlinedButton(
                            text = if (isBreakdown) "RESOLVE" else "REPORT ISSUE",
                            onClick = { if (isBreakdown) viewModel.resolveBreakdown() else showBreakdownSheet = true },
                            modifier = Modifier.weight(1f),
                            contentColor = if (isBreakdown) SuccessGreen else AlertRed,
                            borderColor = if (isBreakdown) SuccessGreen.copy(alpha = 0.3f) else AlertRed.copy(alpha = 0.3f)
                        )

                        VVOutlinedButton(
                            text = "RESET",
                            onClick = { showResetSheet = true },
                            modifier = Modifier.weight(0.6f),
                            contentColor = DarkTextSecondary,
                            borderColor = GrayBorder
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            Column(modifier = Modifier.fillMaxSize()) {
                
                // --- PREMIUM HERO SECTION ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = CornerRadius.xxl, bottomEnd = CornerRadius.xxl))
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(heroBgColor, heroBgColor.copy(alpha = 0.9f))
                            )
                        )
                        .statusBarsPadding()
                        .padding(bottom = Spacing.xxl)
                ) {
                    // Subtle Decorative Pattern Overlay
                    Canvas(modifier = Modifier.matchParentSize()) {
                        drawCircle(
                            color = White.copy(alpha = 0.05f),
                            radius = size.width * 0.4f,
                            center = Offset(size.width * 0.9f, 0f)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.lg, vertical = Spacing.sm),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = onBack,
                                modifier = Modifier.background(White.copy(alpha = 0.15f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = contentColor)
                            }
                            Text(
                                text = viewModel.activeRoute.name,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = contentColor,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center
                            )
                            IconButton(
                                onClick = onLogout,
                                modifier = Modifier.background(White.copy(alpha = 0.15f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, "Logout", tint = contentColor)
                            }
                        }

                        Spacer(modifier = Modifier.height(Spacing.lg))

                        // Animated ETA transition
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            AnimatedContent(
                                targetState = viewModel.etaMinutes ?: 0,
                                transitionSpec = {
                                    (fadeIn() + scaleIn(initialScale = 0.8f)).togetherWith(fadeOut() + scaleOut(targetScale = 1.2f))
                                }, label = "etaAnimation"
                            ) { eta ->
                                Text(
                                    text = if (viewModel.currentBusStopIndex < 0 || viewModel.userStopIndex == -1 || isBreakdown || isTripCompleted) "--" else "$eta",
                                    style = AppTextStyle.etaTime.copy(
                                        color = contentColor, 
                                        fontSize = 110.sp,
                                        letterSpacing = (-4).sp
                                    )
                                )
                            }
                            
                            Text(
                                text = if (isTripCompleted) "ARRIVED AT DESTINATION" else "MINUTES AWAY",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 3.sp,
                                    color = contentColor.copy(alpha = 0.6f)
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(Spacing.xxl))

                        // Status Badge with Glassmorphism
                        Surface(
                            shape = RoundedCornerShape(CornerRadius.xl),
                            color = White.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, White.copy(alpha = 0.2f)),
                            modifier = Modifier.padding(horizontal = Spacing.xl)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = Spacing.lg, vertical = Spacing.md)
                            ) {
                                UserAvatar(
                                    name = viewModel.pingUserName,
                                    size = ComponentSize.avatarMd,
                                    borderColor = contentColor
                                )
                                Spacer(modifier = Modifier.width(Spacing.md))
                                Column {
                                    Text(
                                        text = if (isTripCompleted) "Trip Completed" else "Last update ${viewModel.dataFreshnessString}",
                                        style = MaterialTheme.typography.labelSmall.copy(color = contentColor.copy(alpha = 0.7f))
                                    )
                                    Text(
                                        text = viewModel.pingUserName.ifEmpty { "System Update" },
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = contentColor
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // --- LIVE JOURNEY PROGRESS ---
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(Spacing.xl)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "LIVE JOURNEY",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = DarkTextSecondary,
                                letterSpacing = 1.5.sp,
                                fontWeight = FontWeight.Black
                            )
                        )
                        if (viewModel.userStopIndex != -1) {
                            Text(
                                "MY STOP: ${viewModel.stops[viewModel.userStopIndex].uppercase()}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = InfoBlue,
                                    fontWeight = FontWeight.Black
                                ),
                                modifier = Modifier
                                    .background(InfoBlue.copy(alpha = 0.1f), RoundedCornerShape(CornerRadius.sm))
                                    .padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(Spacing.xxl))
                    
                    if (viewModel.userStopIndex == -1 && !isTripCompleted) {
                        Surface(
                            color = InfoBlueLightest.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(CornerRadius.lg),
                            border = BorderStroke(1.dp, InfoBlue.copy(alpha = 0.1f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(Spacing.lg), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Info, null, tint = InfoBlue, modifier = Modifier.size(ComponentSize.iconSm))
                                Spacer(modifier = Modifier.width(Spacing.md))
                                Text(
                                    "Tap a stop to calculate your ETA",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = InfoBlue
                                    )
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(Spacing.lg))
                    
                    LiveRouteVisual(
                        stops = viewModel.stops,
                        currentBusIndex = viewModel.currentBusStopIndex,
                        userStopIndex = viewModel.userStopIndex,
                        isBreakdown = isBreakdown,
                        isTripCompleted = isTripCompleted,
                        onStopClick = { if (!isTripCompleted) viewModel.setUserStop(it) }
                    )
                }
            }

            // --- DESTINATION REACHED BANNER ---
            AnimatedVisibility(
                visible = isTripCompleted,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Spacing.lg)
                        .statusBarsPadding(),
                    color = SuccessGreen,
                    shape = RoundedCornerShape(CornerRadius.xl),
                    shadowElevation = ComponentSize.elevationXl
                ) {
                    Row(
                        modifier = Modifier.padding(Spacing.xl),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(ComponentSize.avatarXl),
                            shape = CircleShape,
                            color = White.copy(alpha = 0.2f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("🎉", fontSize = 28.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(Spacing.lg))
                        Column {
                            Text(
                                "Bus Arrived Safely!",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, color = White)
                            )
                            Text(
                                "Students have reached ${viewModel.activeRoute.stops.last()} safely.",
                                style = MaterialTheme.typography.bodyMedium.copy(color = White.copy(alpha = 0.9f))
                            )
                        }
                    }
                }
            }

            // --- CRITICAL ALERT OVERLAY ---
            AnimatedVisibility(
                visible = isBreakdown,
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = AlertRed,
                    shadowElevation = ComponentSize.elevationLg
                ) {
                    Row(
                        modifier = Modifier
                            .statusBarsPadding()
                            .padding(Spacing.lg),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Warning, null, tint = White)
                        Spacer(modifier = Modifier.width(Spacing.lg))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "BUS BREAKDOWN",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Black,
                                    color = White,
                                    letterSpacing = 1.sp
                                )
                            )
                            Text(
                                text = breakdownReason.ifEmpty { "Technical issue reported." },
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = White
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    if (showPingSheet) {
        ModalBottomSheet(
            onDismissRequest = { showPingSheet = false },
            containerColor = White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = GrayBorder) }
        ) {
            PingSheetContent(
                stops = viewModel.stops,
                currentBusIndex = viewModel.currentBusStopIndex
            ) { idx ->
                viewModel.moveBusToStop(idx)
                showPingSheet = false
            }
        }
    }

    if (showBreakdownSheet) {
        ModalBottomSheet(onDismissRequest = { showBreakdownSheet = false }, containerColor = White) {
            BreakdownSheetContent { reason ->
                viewModel.reportBreakdown(reason)
                showBreakdownSheet = false
            }
        }
    }

    if (showResetSheet) {
        AlertDialog(
            onDismissRequest = { showResetSheet = false },
            containerColor = White,
            shape = RoundedCornerShape(CornerRadius.xxl),
            title = { Text("Reset Trip Tracking?", fontWeight = FontWeight.Black) },
            text = { Text("This will clear the bus position for everyone. Only use if a new journey has started.") },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.resetTrip(); showResetSheet = false }
                ) {
                    Text("RESET", color = AlertRed, fontWeight = FontWeight.Black)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetSheet = false }) {
                    Text("CANCEL", color = SecondaryText)
                }
            }
        )
    }
}

@Composable
private fun LiveRouteVisual(
    stops: List<String>,
    currentBusIndex: Int,
    userStopIndex: Int,
    isBreakdown: Boolean = false,
    isTripCompleted: Boolean = false,
    onStopClick: (Int) -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxWidth().height(200.dp)) {
        // Dash track line
        Canvas(modifier = Modifier
            .align(Alignment.Center)
            .fillMaxWidth()
            .padding(horizontal = Spacing.xxl)
            .height(4.dp)
        ) {
            drawLine(
                color = GrayLightMedium,
                start = Offset(0f, size.height / 2),
                end = Offset(size.width, size.height / 2),
                strokeWidth = StrokeWidth.medium.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            stops.forEachIndexed { index, stop ->
                val isPassed = index < currentBusIndex
                val isCurrent = index == currentBusIndex
                val isUserStop = index == userStopIndex

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally, 
                    modifier = Modifier
                        .width(72.dp)
                        .clip(RoundedCornerShape(CornerRadius.md))
                        .clickable { onStopClick(index) }
                        .padding(Spacing.xs)
                ) {
                    // Pulsing effect for current bus stop
                    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                    val pulseScale by infiniteTransition.animateFloat(
                        initialValue = 1f,
                        targetValue = 1.4f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(1500, easing = EaseInOutSine),
                            repeatMode = RepeatMode.Reverse
                        ), label = "pulseAnimation"
                    )

                    Box(contentAlignment = Alignment.Center, modifier = Modifier.height(40.dp)) {
                        if (isCurrent && !isBreakdown && !isTripCompleted) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp * pulseScale)
                                    .clip(CircleShape)
                                    .background(SuccessGreen.copy(alpha = 0.2f))
                            )
                        }

                        val dotSize by animateDpAsState(targetValue = if (isUserStop) 24.dp else 16.dp, label = "dotSize")
                        val dotColor by animateColorAsState(
                            targetValue = when {
                                isUserStop -> InfoBlue
                                isPassed || (isTripCompleted && index == stops.lastIndex) -> SuccessGreen
                                isCurrent -> if (isBreakdown) AlertRed else SuccessGreen
                                else -> GrayBorderDark
                            }, label = "dotColor"
                        )

                        Box(
                            modifier = Modifier
                                .size(dotSize)
                                .clip(CircleShape)
                                .background(dotColor)
                                .border(
                                    width = if (isUserStop) StrokeWidth.thick else 0.dp,
                                    color = White,
                                    shape = CircleShape
                                )
                                .shadow(if (isUserStop) ComponentSize.elevationMd else 0.dp, CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.height(Spacing.md))

                    Text(
                        text = stop,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isUserStop || isCurrent) FontWeight.Black else FontWeight.Bold,
                            color = if (index > currentBusIndex && !isTripCompleted) SecondaryText else DarkText,
                            fontSize = 11.sp
                        ),
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        lineHeight = 14.sp
                    )
                }
            }
        }

        // Animated Bus Icon
        if (currentBusIndex >= 0 || isTripCompleted) {
            val targetIndex = if (isTripCompleted) stops.size - 1 else currentBusIndex
            val progress by animateFloatAsState(
                targetValue = targetIndex.toFloat() / (stops.size - 1).coerceAtLeast(1),
                animationSpec = tween(1200, easing = EaseInOutQuart),
                label = "busProgress"
            )

            BoxWithConstraints(modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.xxl).align(Alignment.Center)) {
                val constraints = this
                val xOffset = constraints.maxWidth * progress - 25.dp

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(50.dp)
                        .offset(x = xOffset, y = (-55).dp)
                ) {
                    Surface(
                        modifier = Modifier.size(ComponentSize.avatarMd + 4.dp),
                        shape = RoundedCornerShape(CornerRadius.md),
                        color = if (isBreakdown) AlertRed else PrimaryGreen,
                        shadowElevation = ComponentSize.elevationLg,
                        border = BorderStroke(StrokeWidth.medium, White.copy(alpha = 0.3f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.DirectionsBus, null, tint = White, modifier = Modifier.size(ComponentSize.iconMd))
                        }
                    }
                    Spacer(modifier = Modifier.height(Spacing.xs))
                    Text(
                        if (isBreakdown) "🚨" else if (isTripCompleted) "🏁" else "🚌",
                        fontSize = 20.sp,
                        modifier = Modifier.graphicsLayer { rotationZ = if (isBreakdown) 15f else 0f }
                    )
                }
            }
        }
    }
}

@Composable
private fun PingButton(onClick: () -> Unit, lastPingTime: Long, enabled: Boolean) {
    var phase by remember { mutableIntStateOf(0) } 

    LaunchedEffect(lastPingTime) {
        if (lastPingTime != 0L) {
            val now = System.currentTimeMillis()
            val diff = now - lastPingTime
            if (diff < 5000) {
                phase = 1
                delay(5000 - diff)
                phase = 2
            } else if (diff < 30000) {
                phase = 2
            } else { phase = 0 }
        } else { phase = 0 }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "btnPulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1000), RepeatMode.Reverse),
        label = "pulse"
    )

    Surface(
        onClick = onClick,
        enabled = phase == 0 && enabled,
        modifier = Modifier
            .fillMaxWidth()
            .height(ComponentSize.buttonHeightXl)
            .shadow(if (phase == 0) ComponentSize.elevationLg else 0.dp, RoundedCornerShape(CornerRadius.xl)),
        shape = RoundedCornerShape(CornerRadius.xl),
        color = if (phase == 1) SuccessGreen else if (phase == 2 || !enabled) GrayLight else PrimaryGreen,
        contentColor = if (phase == 2 || !enabled) DarkTextSecondary else White
    ) {
        AnimatedContent(targetState = phase, label = "buttonText") { state ->
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                when (state) {
                    1 -> {
                        Icon(Icons.Default.CheckCircle, null, tint = White)
                        Spacer(modifier = Modifier.width(Spacing.md))
                        Text("LOCATION UPDATED!", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black))
                    }
                    2 -> {
                        Text("RECENTLY UPDATED", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    }
                    else -> {
                        Icon(Icons.Default.LocationOn, null, tint = White.copy(alpha = pulseAlpha))
                        Spacer(modifier = Modifier.width(Spacing.md))
                        Text("I SEE THE BUS", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp))
                    }
                }
            }
        }
    }
}

@Composable
private fun UserAvatar(name: String, size: Dp, borderColor: Color) {
    Surface(
        modifier = Modifier.size(size).clip(CircleShape).border(StrokeWidth.medium, borderColor.copy(alpha = 0.4f), CircleShape),
        color = White.copy(alpha = 0.2f)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = name.firstOrNull()?.toString()?.uppercase() ?: "?",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                color = borderColor
            )
        }
    }
}

@Composable
private fun PingSheetContent(stops: List<String>, currentBusIndex: Int, onSelect: (Int) -> Unit) {
    Column(modifier = Modifier.padding(Spacing.xl).navigationBarsPadding()) {
        Text(
            "Where is the bus now?",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black)
        )
        Text(
            "Help other students by updating the current stop.",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )
        Spacer(modifier = Modifier.height(Spacing.xl))

        stops.forEachIndexed { index, stop ->
            val isPassed = index <= currentBusIndex
            val isNextPossible = index == currentBusIndex + 1

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Spacing.xs)
                    .clickable(enabled = !isPassed) { onSelect(index) },
                shape = RoundedCornerShape(CornerRadius.xl),
                color = if (isPassed) GrayLight.copy(alpha = 0.4f) else if (isNextPossible) PrimaryGreen.copy(alpha = 0.05f) else GrayLight,
                border = BorderStroke(
                    width = if (isNextPossible) StrokeWidth.medium else StrokeWidth.thin,
                    color = if (isNextPossible) PrimaryGreen else if (isPassed) Color.Transparent else GrayBorder
                )
            ) {
                Row(modifier = Modifier.padding(Spacing.lg), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(Spacing.md),
                        shape = CircleShape,
                        color = if (isPassed) GrayBorderDark else if (isNextPossible) PrimaryGreen else GrayMedium
                    ) {}
                    Spacer(modifier = Modifier.width(Spacing.lg))
                    Text(
                        text = stop,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = if (isNextPossible) FontWeight.Black else FontWeight.Bold,
                            color = if (isPassed) SecondaryText else DarkText
                        )
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    if (isPassed) {
                        Icon(Icons.Default.Check, null, tint = SecondaryText, modifier = Modifier.size(ComponentSize.iconSm))
                    } else if (isNextPossible) {
                        Text(
                            "NEXT STOP",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Black,
                                color = PrimaryGreen
                            ),
                            modifier = Modifier.background(PrimaryGreen.copy(alpha = 0.1f), RoundedCornerShape(CornerRadius.xs)).padding(horizontal = Spacing.sm, vertical = Spacing.xs)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BreakdownSheetContent(onReport: (String) -> Unit) {
    val reasons = listOf("Flat Tire", "Engine Issue", "Heavy Traffic", "Driver Emergency")
    Column(modifier = Modifier.padding(Spacing.xl).navigationBarsPadding()) {
        Text("Report Bus Issue", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black, color = AlertRed))
        Text("This will alert everyone tracking this route.", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
        Spacer(modifier = Modifier.height(Spacing.xl))
        reasons.forEach { reason ->
            VVOutlinedButton(
                text = reason,
                onClick = { onReport(reason) },
                modifier = Modifier.padding(vertical = Spacing.xs),
                contentColor = AlertRed,
                borderColor = AlertRed.copy(alpha = 0.3f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackerScreenPreview() {
    VidyaVahiniTheme {
        TrackerScreen(viewModel<TrackerViewModel>(), {}, {})
    }
}
