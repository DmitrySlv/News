package com.dscreate_app.news.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dscreate_app.news.presentation.screens.settings.SettingsScreen
import com.dscreate_app.news.presentation.screens.subscriptions.SubscriptionsScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Subscriptions.route
    ) {
       composable(Screen.Subscriptions.route) {
           SubscriptionsScreen(
               onNavigateToSettings = {
                   navController.navigate(Screen.Settings.route)
               }
           )
       }
        composable(Screen.Settings.route) {
            SettingsScreen(
               onBackClick = {
                   navController.popBackStack()
               }
            )
        }
    }
}

sealed class Screen(val route: String) {

    data object Subscriptions : Screen("subscriptions")

    data object Settings : Screen("settings")
}
