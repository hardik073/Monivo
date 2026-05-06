package com.monivo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.monivo.presentation.screens.home.HomeScreen
import com.monivo.presentation.screens.settings.SettingsScreen
import com.monivo.presentation.screens.statistics.StatisticsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier
    ) {
        composable(route = BottomNavItem.Home.route) {
            HomeScreen()
        }
        composable(route = BottomNavItem.Statistics.route) {
            StatisticsScreen()
        }
        composable(route = BottomNavItem.Settings.route) {
            SettingsScreen()
        }
    }
}
