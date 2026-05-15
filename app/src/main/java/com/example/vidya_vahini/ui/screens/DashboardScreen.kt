package com.example.vidya_vahini.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.vidya_vahini.ui.components.UserAvatar
import com.example.vidya_vahini.ui.responsive.rememberResponsiveLayoutConfig
import com.example.vidya_vahini.ui.theme.*
import com.example.vidya_vahini.ui.viewmodel.RouteInfo
import com.example.vidya_vahini.ui.viewmodel.TrackerViewModel

@Composable
fun DashboardScreen(
    viewModel: TrackerViewModel,
    onRouteClick: (RouteInfo) -> Unit,
    onLogout: () -> Unit
) {
    val user = viewModel.repository.getUser()
    val fullName = user?.displayName ?: "Student"
    val firstName = fullName.split(" ").firstOrNull() ?: "Student"
    val photoUrl = user?.photoUrl?.toString()
    val routes = viewModel.myRoutes
    val config = rememberResponsiveLayoutConfig()

    var selectedId by remember { mutableStateOf(routes.firstOrNull()?.id ?: "") }
    var visible by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { visible = true }

    val filteredRoutes = remember(searchQuery, routes) {
        if (searchQuery.isEmpty()) routes
        else routes.filter { 
            it.name.contains(searchQuery, ignoreCase = true) || 
            it.from.contains(searchQuery, ignoreCase = true) || 
            it.to.contains(searchQuery, ignoreCase = true) 
        }
    }

    Scaffold(
        containerColor = BackgroundCream,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(BackgroundCream, BackgroundCream.copy(alpha = 0.9f))
                        )
                    )
                    .statusBarsPadding()
                    .padding(horizontal = config.horizontalPadding, vertical = Spacing.lg)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        UserAvatar(
                            name = fullName,
                            photoUrl = photoUrl,
                            size = ComponentSize.avatarLg,
                            borderColor = PrimaryGreen,
                            backgroundColor = PrimaryGreen.copy(alpha = 0.1f)
                        )
                        Spacer(modifier = Modifier.width(Spacing.lg))
                        Column {
                            Text(
                                text = "Namaste, $firstName 👋",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = DarkTextSecondary
                            )
                            Text(
                                text = "Your Commute",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = (-0.5).sp
                                ),
                                color = DarkText
                            )
                        }
                    }

                    IconButton(
                        onClick = onLogout,
                        modifier = Modifier
                            .size(ComponentSize.touchTargetMin)
                            .clip(CircleShape)
                            .background(AlertRed.copy(alpha = 0.1f))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Logout",
                            tint = AlertRed,
                            modifier = Modifier.size(ComponentSize.iconSm)
                        )
                    }
                }
            }
        },
        bottomBar = {
            AnimatedVisibility(
                visible = selectedId.isNotEmpty(),
                enter = slideInVertically { it } + fadeIn(),
                exit = slideOutVertically { it } + fadeOut()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(ComponentSize.elevationXl, RoundedCornerShape(topStart = CornerRadius.xxl, topEnd = CornerRadius.xxl)),
                    color = White,
                    shape = RoundedCornerShape(topStart = CornerRadius.xxl, topEnd = CornerRadius.xxl)
                ) {
                    Button(
                        onClick = {
                            val chosen = routes.find { it.id == selectedId }
                            if (chosen != null) onRouteClick(chosen)
                        },
                        shape = RoundedCornerShape(CornerRadius.xl),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = config.horizontalPadding, vertical = Spacing.xl)
                            .height(ComponentSize.buttonHeightXl),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = Spacing.sm)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                "TRACK BUS NOW",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.5.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(Spacing.md))
                            Icon(Icons.Default.ChevronRight, null)
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(config.columnCount),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg),
            horizontalArrangement = Arrangement.spacedBy(Spacing.lg),
            contentPadding = PaddingValues(
                start = config.horizontalPadding, 
                end = config.horizontalPadding, 
                top = Spacing.sm, 
                bottom = 120.dp
            )
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }

            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = "AVAILABLE ROUTES",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = SecondaryText,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Black
                    ),
                    modifier = Modifier.padding(vertical = Spacing.sm)
                )
            }

            if (filteredRoutes.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EmptyState(query = searchQuery)
                }
            }

            itemsIndexed(filteredRoutes) { index, route ->
                val isSelected = route.id == selectedId
                val state = viewModel.routeStates[route.id]
                val memberCount = viewModel.routeMemberCounts[route.id] ?: 0
                
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(600, delayMillis = index * 80)) +
                            slideInVertically(tween(600, delayMillis = index * 80)) { 40 }
                ) {
                    RoutePickCard(
                        route = route,
                        selected = isSelected,
                        memberCount = memberCount,
                        lastPing = viewModel.formatTimestamp(state?.timestamp ?: 0L),
                        isBreakdown = state?.broken ?: false,
                        onClick = { selectedId = route.id }
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = Spacing.sm),
        placeholder = { Text("Search routes, stops...", color = SecondaryText) },
        leadingIcon = { Icon(Icons.Default.Search, null, tint = SecondaryText) },
        shape = RoundedCornerShape(CornerRadius.lg),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = White,
            unfocusedContainerColor = White.copy(alpha = 0.6f),
            focusedBorderColor = PrimaryGreen,
            unfocusedBorderColor = GrayBorder.copy(alpha = 0.5f),
            focusedLeadingIconColor = PrimaryGreen
        ),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge
    )
}

@Composable
private fun EmptyState(query: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = Spacing.xxxl),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(80.dp),
            shape = CircleShape,
            color = GrayLight
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Search, null, modifier = Modifier.size(40.dp), tint = GrayTextLight)
            }
        }
        Spacer(modifier = Modifier.height(Spacing.xl))
        Text(
            text = "No routes found matching \"$query\"", 
            color = SecondaryText, 
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun RoutePickCard(
    route: RouteInfo,
    selected: Boolean,
    memberCount: Int,
    lastPing: String,
    isBreakdown: Boolean,
    onClick: () -> Unit
) {
    val statusColor by animateColorAsState(
        targetValue = when {
            isBreakdown -> AlertRed
            memberCount > 5 -> SuccessGreen
            memberCount > 0 -> WarningOrange
            else -> GrayTextLight
        }, label = "statusColor"
    )

    val elevation by animateDpAsState(targetValue = if (selected) ComponentSize.elevationXl else 0.dp, label = "elevation")
    val cardScale by animateFloatAsState(targetValue = if (selected) 1.02f else 1f, label = "cardScale")

    // Pulse animation for LIVE status
    val infiniteTransition = rememberInfiniteTransition(label = "livePulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "pulseAlpha"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = cardScale
                scaleY = cardScale
            }
            .shadow(elevation, RoundedCornerShape(CornerRadius.xl))
            .clickable { onClick() },
        shape = RoundedCornerShape(CornerRadius.xl),
        color = if (selected) White else White.copy(alpha = 0.6f),
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) PrimaryGreen else GrayBorder.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier
                .padding(Spacing.xl)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(CornerRadius.md))
                    .background(if (selected) PrimaryGreen else GrayLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.DirectionsBus,
                    contentDescription = null,
                    tint = if (selected) White else PrimaryGreen,
                    modifier = Modifier.size(ComponentSize.iconLg)
                )
            }

            Spacer(modifier = Modifier.width(Spacing.lg))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(Spacing.sm)
                            .clip(CircleShape)
                            .background(statusColor.copy(alpha = if (memberCount > 0) pulseAlpha else 1f))
                    )
                    Spacer(modifier = Modifier.width(Spacing.sm))
                    Text(
                        text = when {
                            isBreakdown -> "BREAKDOWN"
                            memberCount > 5 -> "HIGH ACTIVITY"
                            memberCount > 0 -> "LIVE UPDATES"
                            else -> "IDLE"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Black,
                            color = statusColor,
                            letterSpacing = 1.2.sp
                        )
                    )
                }
                
                Text(
                    text = route.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = DarkText,
                        fontSize = 18.sp
                    )
                )
                
                Text(
                    text = "${route.from} ➔ ${route.to}",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = SecondaryText
                )

                Spacer(modifier = Modifier.height(Spacing.md))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = GrayLight,
                        shape = RoundedCornerShape(CornerRadius.sm)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = Spacing.sm, vertical = Spacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.People, null, modifier = Modifier.size(ComponentSize.iconXs), tint = SecondaryText)
                            Spacer(modifier = Modifier.width(Spacing.xs))
                            Text(
                                text = "$memberCount",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = DarkTextSecondary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(Spacing.md))
                    Text(
                        text = "• $lastPing",
                        style = MaterialTheme.typography.labelSmall,
                        color = SecondaryText
                    )
                }
            }

            if (selected) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(ComponentSize.iconLg)
                )
            } else {
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = GrayBorderDark,
                    modifier = Modifier.size(ComponentSize.iconSm)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DashboardScreenPreview() {
    VidyaVahiniTheme { 
        DashboardScreen(
            viewModel = viewModel<TrackerViewModel>(), 
            onRouteClick = {}, 
            onLogout = {}
        ) 
    }
}
