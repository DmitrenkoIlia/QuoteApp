package com.example.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Main : Screen(
        route = "main",
        title = "Головний",
        icon = Icons.Default.Home
    )

    object Favorites : Screen(
        route = "favorites",
        title = "Обране",
        icon = Icons.Default.Favorite
    )

    object Settings : Screen(
        route = "settings",
        title = "Налаштування",
        icon = Icons.Default.Settings
    )
}