package com.ominfo.comicflare.view.routing

import EditProfileScreen
import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.activity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ominfo.comicflare.view.profile_language.HelpCenter
import com.ominfo.comicflare.view.profile_language.LanguageScreen
import com.ominfo.comicflare.view.profile_language.NotificationScreen
import com.ominfo.comicflare.view.profile_language.PrivacyPolicyScreen
import com.ominfo.comicflare.view.profile_language.SecurityScreen

@Composable
fun ProfileNavHost(
    navController: NavHostController,
    startDestination: String
) {
    // ✅ VALID: composable scope
    val context = LocalContext.current
    val activity = context as? Activity

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(Screen.EditProfile.route) {
            EditProfileScreen(
               onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
               }
            )
        }

        composable(Screen.Language.route) {
            LanguageScreen(
                onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
                }
            )
        }

        composable(Screen.Security.route) {
            SecurityScreen(
                onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
                }
            )
        }

        composable(Screen.Notification.route) {
            NotificationScreen (
                onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
                }
            )
        }

        composable(Screen.PrivacyScreen.route) {
            PrivacyPolicyScreen (
                onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
                }
            )
        }

        composable(Screen.HelpCenter.route) {
            HelpCenter (
                onBackClick = {
                    // First try Nav backstack
                    if (!navController.popBackStack()) {
                        activity?.finish()
                    }
                }
            )
        }
    }
}
