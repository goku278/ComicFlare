package com.ominfo.comicflare.view.profile_language

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.compose.rememberNavController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.ui.theme.ComicFlareTheme
import com.ominfo.comicflare.view.routing.AppNavHost
import com.ominfo.comicflare.view.routing.ProfileNavHost
import com.ominfo.comicflare.view.routing.Screen

class ProfileAndLanguageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val startRoute =
            intent.getStringExtra("start_route") ?: Screen.EditProfile.route

        setContent {
                 ComicFlareTheme {
                val navController = rememberNavController()

                ProfileNavHost(
                    navController = navController,
                    startDestination = startRoute
                )
            }
        }
    }
}