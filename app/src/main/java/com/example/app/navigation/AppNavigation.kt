package com.example.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.app.data.AppDatabase
import com.example.app.data.network.RetrofitClient
import com.example.app.QuoteRepository
import com.example.app.ui.MainScreen
import com.example.app.ui.MainViewModelFactory
import com.example.app.ui.FavoritesViewModelFactory
import com.example.app.ui.FavoritesScreen
import com.example.app.SettingsManager
import com.example.app.ui.SettingsScreen
import com.example.app.ui.SettingsViewModelFactory

@Composable
fun AppNavigation(isDarkMode: Boolean) {
    val navController = rememberNavController()

    val items = listOf(
        Screen.Main,
        Screen.Favorites,
        Screen.Settings
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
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
        NavHost(
            navController = navController,
            startDestination = Screen.Main.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Main.route) {

                val context = LocalContext.current

                val quoteDao = AppDatabase.getDatabase(context).quoteDao()
                val apiService = RetrofitClient.instance
                val repository = QuoteRepository(apiService, quoteDao)

                val viewModelFactory = MainViewModelFactory(repository)

                MainScreen(
                    mainViewModel = viewModel(factory = viewModelFactory),
                    isDarkMode = isDarkMode
                )
            }
            composable(Screen.Favorites.route) {
                val context = LocalContext.current
                val quoteDao = AppDatabase.getDatabase(context).quoteDao()
                val apiService = RetrofitClient.instance
                val repository = QuoteRepository(apiService, quoteDao)
                val viewModelFactory = FavoritesViewModelFactory(repository)
                FavoritesScreen(
                    favoritesViewModel = viewModel(factory = viewModelFactory)
                )}
            composable(Screen.Settings.route) {
                val context = LocalContext.current
                val settingsManager = SettingsManager(context.applicationContext)
                val viewModelFactory = SettingsViewModelFactory(settingsManager)
                SettingsScreen(
                    settingsViewModel = viewModel(factory = viewModelFactory)
                )
            }
        }
    }
}