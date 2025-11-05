package com.example.group2.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.group2.ui.screens.CityExplorerScreen
import com.example.group2.ui.screens.SevenDayForecastScreen
import com.example.group2.ui.screens.TodayOverviewScreen

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object TodayOverview : Screen("today_overview", "Today", Icons.Default.Home)
    object SevenDayForecast : Screen("seven_day_forecast", "7-Day", Icons.Default.DateRange)
    object CityExplorer : Screen("city_explorer", "Search", Icons.Default.Search)
}

val items = listOf(
    Screen.TodayOverview,
    Screen.SevenDayForecast,
    Screen.CityExplorer,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherNavigation() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.TodayOverview.route, Modifier.padding(innerPadding)) {
            composable(Screen.TodayOverview.route) { TodayOverviewScreen() }
            composable(Screen.SevenDayForecast.route) { SevenDayForecastScreen() }
            composable(Screen.CityExplorer.route) { CityExplorerScreen() }
        }
    }
}