package com.example.vidya_vahini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vidya_vahini.ui.navigation.Routes
import com.example.vidya_vahini.ui.screens.DashboardScreen
import com.example.vidya_vahini.ui.screens.LoginScreen
import com.example.vidya_vahini.ui.screens.SplashScreen
import com.example.vidya_vahini.ui.screens.TrackerScreen
import com.example.vidya_vahini.ui.theme.AnimationDuration
import com.example.vidya_vahini.ui.theme.VidyaVahiniTheme
import com.example.vidya_vahini.ui.viewmodel.TrackerViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Install the splash screen and immediately remove it to avoid the "double splash" effect.
        // This ensures the system splash screen hands off to our Compose SplashScreen.kt instantly.
        val splashScreen = installSplashScreen()
        splashScreen.setOnExitAnimationListener { splashScreenView ->
            splashScreenView.remove()
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            VidyaVahiniTheme {
                VidyaVahiniApp()
            }
        }
    }
}

@Composable
fun VidyaVahiniApp() {
    val navController = rememberNavController()
    val viewModel: TrackerViewModel = viewModel()
    
    val onLogoutAction = {
        viewModel.signOut()
        navController.navigate(Routes.LOGIN) {
            popUpTo(0) { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
        enterTransition = { fadeIn(animationSpec = tween(AnimationDuration.standardMs)) + slideInHorizontally(animationSpec = tween(AnimationDuration.standardMs)) { it / 2 } },
        exitTransition = { fadeOut(animationSpec = tween(AnimationDuration.standardMs)) + slideOutHorizontally(animationSpec = tween(AnimationDuration.standardMs)) { -it / 2 } },
        popEnterTransition = { fadeIn(animationSpec = tween(AnimationDuration.standardMs)) + slideInHorizontally(animationSpec = tween(AnimationDuration.standardMs)) { -it / 2 } },
        popExitTransition = { fadeOut(animationSpec = tween(AnimationDuration.standardMs)) + slideOutHorizontally(animationSpec = tween(AnimationDuration.standardMs)) { it / 2 } }
    ) {
        // ── Splash Screen ──
        composable(Routes.SPLASH) {
            SplashScreen(
                onSplashFinished = {
                    val nextDest = if (viewModel.repository.getUser() != null)
                        Routes.DASHBOARD else Routes.LOGIN
                    navController.navigate(nextDest) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // ── Login Screen ──
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = viewModel,
                onNavigateToDashboard = {
                    viewModel.startDashboardMonitoring()
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        // ── Dashboard Screen ──
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel,
                onRouteClick = { route ->
                    viewModel.selectRoute(route)
                    navController.navigate(Routes.TRACKER)
                },
                onLogout = onLogoutAction
            )
        }

        // ── Tracker Screen ──
        composable(Routes.TRACKER) {
            TrackerScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onLogout = onLogoutAction
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun VidyaVahiniAppPreview() {
    VidyaVahiniTheme {
        VidyaVahiniApp()
    }
}
