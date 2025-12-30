package com.ominfo.comicflare.view.routing

import android.os.Build
import android.window.SplashScreen
import androidx.annotation.RequiresApi

sealed class Screen(val route: String) {

    /* ================= AUTH / ONBOARDING ================= */

    data object Splash : Screen("splash")
    data object Onboarding1 : Screen("onboarding1")
    data object Onboarding2 : Screen("onboarding2")
    data object Onboarding4 : Screen("onboarding4")
    data object Welcome : Screen("welcome")
    data object Register : Screen("register")
    data object Login : Screen("login")
    data object ForgotPassword1 : Screen("forgotpassword1")
    data object ForgotPassword2 : Screen("forgotpassword2")
    data object CreatePassword : Screen("createpassword")
    data object GenereScreen : Screen("generescreen")
    data object RecommendedScreen : Screen("recommendedscreen")
    data object ComicDetailsScreen : Screen("comicdetailsscreen")
    data object ComicReaderScreen : Screen("comicreaderscreen")

    /* ================= DASHBOARD ROOT ================= */
    data object Dashboard : Screen("dashboard")

    /* ================= BOTTOM NAV SCREENS ================= */
    data object HomeScreen : Screen("homescreen")
    data object Library : Screen("library")
    data object Search : Screen("search")
    data object Settings : Screen("settings")

    /* ================= PROFILE / SETTINGS ================= */

    data object EditProfile : Screen("edit_profile")
    data object Language : Screen("language")
    data object PrivacyScreen : Screen("privacy_policy")
    data object HelpCenter : Screen("help_center")
    data object Security : Screen("security")
    data object Notification : Screen("notification")
}