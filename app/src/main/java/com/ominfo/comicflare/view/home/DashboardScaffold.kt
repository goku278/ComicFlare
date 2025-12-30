package com.ominfo.comicflare.view.home

import EditProfileScreen
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ominfo.comicflare.view.routing.DashboardBottomBar
import com.ominfo.comicflare.view.routing.Screen

@Composable
fun DashboardScaffold(
    rootNavController: NavHostController
) {
    val dashboardNavController = rememberNavController() // ✅ THIS ONE

    Scaffold(
        containerColor = Color.Black,
        bottomBar = {
            DashboardBottomBar(dashboardNavController) // ✅ PASS DASHBOARD CONTROLLER
        }
    ) { innerPadding ->

        NavHost(
            navController = dashboardNavController,
            startDestination = Screen.HomeScreen.route,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Screen.HomeScreen.route) {
                HomeScreen2(rootNavController)
            }

            composable(Screen.Library.route) {
                LibraryScreen(rootNavController)
            }

            composable(Screen.Search.route) {
                SearchScreen(rootNavController)
            }

            composable(Screen.Settings.route) {
                SettingsScreen(rootNavController)
            }

            /*composable(Screen.EditProfile.route) {
                EditProfileScreen(
                    rootNavController,
                )
            }*/
        }
    }
}

/*@Composable
fun SettingsScreen(
    rootNavController: NavHostController
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Settings Screen"
        )
    }
}*/

/*
@Composable
fun SearchScreen(
    rootNavController: NavHostController
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Search Screen"
        )
    }
}
*/

/*@Composable
fun LibraryScreen(
    rootNavController: NavHostController
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Library Screen"
        )
    }
}*/
