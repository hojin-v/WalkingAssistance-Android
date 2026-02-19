package com.walkingassistance.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.walkingassistance.feature.auth.presentation.AuthScreen
import com.walkingassistance.feature.guardian.presentation.GuardianHomeScreen
import com.walkingassistance.feature.guardian.presentation.GuardianSettingsScreen
import com.walkingassistance.feature.guardian.presentation.GuardianVideoCallScreen
import com.walkingassistance.feature.walker.presentation.GuideScreen
import com.walkingassistance.feature.walker.presentation.WalkerGuidanceScreen
import com.walkingassistance.feature.walker.presentation.WalkerHomeScreen
import com.walkingassistance.feature.walker.presentation.WalkerSettingsScreen
import com.walkingassistance.feature.walker.presentation.WalkerVideoCallScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.ModeSelect.route,
    ) {
        composable(AppRoute.ModeSelect.route) {
            AuthScreen(
                onWalkerClick = { navController.navigate(AppRoute.WalkerHome.route) },
                onGuardianClick = { navController.navigate(AppRoute.GuardianHome.route) },
            )
        }
        composable(AppRoute.WalkerHome.route) {
            WalkerHomeScreen(
                onGuidanceClick = { navController.navigate(AppRoute.WalkerGuidance.route) },
                onVideoCallClick = { navController.navigate(AppRoute.WalkerVideoCall.route) },
                onSettingsClick = { navController.navigate(AppRoute.WalkerSettings.route) },
                onGuideClick = { navController.navigate(AppRoute.WalkerGuide.route) },
            )
        }
        composable(AppRoute.WalkerGuidance.route) {
            WalkerGuidanceScreen(
                onVideoCallClick = { navController.navigate(AppRoute.WalkerVideoCall.route) },
            )
        }
        composable(AppRoute.WalkerVideoCall.route) {
            WalkerVideoCallScreen(onBackClick = { navController.popBackStack() })
        }
        composable(AppRoute.WalkerSettings.route) {
            WalkerSettingsScreen(
                isDarkMode = isDarkTheme,
                onDarkModeChange = onThemeChange,
            )
        }
        composable(AppRoute.WalkerGuide.route) {
            GuideScreen(
                onStartGuidanceClick = { navController.navigate(AppRoute.WalkerGuidance.route) },
            )
        }

        composable(AppRoute.GuardianHome.route) {
            GuardianHomeScreen(
                onSettingsClick = { navController.navigate(AppRoute.GuardianSettings.route) },
                onVideoCallClick = { navController.navigate(AppRoute.GuardianVideoCall.route) },
            )
        }
        composable(AppRoute.GuardianSettings.route) {
            GuardianSettingsScreen(
                isDarkMode = isDarkTheme,
                onDarkModeChange = onThemeChange,
            )
        }
        composable(AppRoute.GuardianVideoCall.route) {
            GuardianVideoCallScreen(onBackClick = { navController.popBackStack() })
        }
    }
}

sealed class AppRoute(val route: String) {
    data object ModeSelect : AppRoute("mode_select")
    data object WalkerHome : AppRoute("walker_home")
    data object WalkerGuidance : AppRoute("walker_guidance")
    data object WalkerVideoCall : AppRoute("walker_video_call")
    data object WalkerSettings : AppRoute("walker_settings")
    data object WalkerGuide : AppRoute("walker_guide")
    data object GuardianHome : AppRoute("guardian_home")
    data object GuardianSettings : AppRoute("guardian_settings")
    data object GuardianVideoCall : AppRoute("guardian_video_call")
}
