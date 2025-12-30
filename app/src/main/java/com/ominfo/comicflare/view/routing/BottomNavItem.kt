package com.ominfo.comicflare.view.routing

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    object Home : BottomNavItem("homescreen", Icons.Default.Home, "Home")
    object Library : BottomNavItem("library", Icons.Default.Dashboard, "Library")
    object Search : BottomNavItem("search", Icons.Default.Search, "Search")
    object Settings : BottomNavItem("settings", Icons.Default.Settings, "Settings")
}
