package com.example.finalproject.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finalproject.ui.screens.HomeScreen
import com.example.finalproject.ui.screens.InfoScreen
import com.example.finalproject.viewmodel.WeatherViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Info : Screen("info")
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    weatherViewModel: WeatherViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = weatherViewModel,
                onNavigateToInfo = { navController.navigate(Screen.Info.route) }
            )
        }
        composable(Screen.Info.route) {
            InfoScreen(
                onNavigateBack = { navController.navigateUp() }
            )
        }
    }
}
