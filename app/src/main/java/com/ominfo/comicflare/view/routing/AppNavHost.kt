package com.ominfo.comicflare.view.routing

import EditProfileScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ominfo.comicflare.view.home.ComicDetailsScreen
import com.ominfo.comicflare.view.home.ComicReaderScreen
import com.ominfo.comicflare.view.home.DashboardScaffold
import com.ominfo.comicflare.view.home.ExploreByGenereScreen
import com.ominfo.comicflare.view.home.HomeScreen2
import com.ominfo.comicflare.view.home.RecommendedForYouScreen
import com.ominfo.comicflare.view.login_registration.CreatePasswordScreen
import com.ominfo.comicflare.view.login_registration.ForgotPasswordScreen1
import com.ominfo.comicflare.view.login_registration.ForgotPasswordScreen2
import com.ominfo.comicflare.view.login_registration.Registration
import com.ominfo.comicflare.view.login_registration.SignInScreen
import com.ominfo.comicflare.view.profile_language.SecurityScreen
import com.ominfo.comicflare.view.splash_onboarding.OnBoardingScreen1
import com.ominfo.comicflare.view.splash_onboarding.OnBoardingScreen2
import com.ominfo.comicflare.view.splash_onboarding.OnBoardingScreen4
import com.ominfo.comicflare.view.splash_onboarding.SplashScreen
import com.ominfo.comicflare.view.splash_onboarding.WelcomeScreen

@Composable
fun AppNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Onboarding1.route) {
            OnBoardingScreen1(navController)
        }

        composable(Screen.Onboarding2.route) {
            OnBoardingScreen2(navController)
        }

        composable(Screen.Onboarding4.route) {
            OnBoardingScreen4(navController)
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Register.route) {
            Registration(navController)
        }

        composable(Screen.Login.route) {
            SignInScreen(navController)
        }

        composable(Screen.ForgotPassword1.route) {
            ForgotPasswordScreen1(navController)
        }

        composable(Screen.ForgotPassword2.route) {
            ForgotPasswordScreen2(navController)
        }

        composable(Screen.CreatePassword.route) {
            CreatePasswordScreen(navController)
        }

        composable(Screen.GenereScreen.route) {
            ExploreByGenereScreen(navController)
        }

        composable(Screen.RecommendedScreen.route) {
            RecommendedForYouScreen(navController)
        }

        composable(Screen.ComicDetailsScreen.route) {
            ComicDetailsScreen(navController)
        }

        composable(Screen.ComicReaderScreen.route) {
            ComicReaderScreen(navController)
        }

        composable(Screen.EditProfile.route) {
//            EditProfileScreen(navController)
        }

      /*  composable(Screen.Security.route) {
            SecurityScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }*/

        /* 🔥 DASHBOARD ENTRY POINT */
        composable(Screen.Dashboard.route) {
            DashboardScaffold(
                rootNavController = navController
            )
        }
    }
}