package com.ominfo.comicflare.view.home

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.routing.DashboardBottomBar
import com.ominfo.comicflare.view.routing.Screen
import com.ominfo.comicflare.view.util.IconCircularProgress
import com.ominfo.comicflare.viewmodel.ComicsViewModel
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory
import kotlinx.coroutines.launch


@Composable
fun WiggleNotificationIcon(
    onClick: () -> Unit = {}
) {
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }

    IconButton(
        onClick = {
            scope.launch {
                // Reset to center
                rotation.snapTo(0f)

                // Pendulum swings (decreasing amplitude)
                val swings = listOf(
                    -12f,  // left
                    12f,   // right
                    -8f,
                    8f,
                    -4f,
                    0f
                )

                for (angle in swings) {
                    rotation.animateTo(
                        targetValue = angle,
                        animationSpec = tween(
                            durationMillis = 120,
                            easing = LinearOutSlowInEasing
                        )
                    )
                }
            }

            onClick()
        }
    ) {
        // ✅ Use rotation.value inside Modifier so recomposition happens
        Image(
            painter = painterResource(id = R.drawable.notification_icon),
            contentDescription = "Notification Icon",
            modifier = Modifier
                .size(35.dp)
                .graphicsLayer {
                    rotationZ = rotation.value
                    transformOrigin = TransformOrigin(0.5f, 0f) // pivot from top (bell effect)
                }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen2(
    rootNavController: NavHostController,
    viewModel: ComicsViewModel = viewModel(factory = ComicsViewModelFactory())
) {

    val comics by viewModel.comics.collectAsState()
    val comicsRecommended by viewModel.comicsRecommended.collectAsState()
    val comicsGenre by viewModel.comicsGenre.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp)
    ) {

        /* ================= TOP BAR ================= */

        TopAppBar(
            windowInsets = WindowInsets(0, 0, 0, 0), // keeps it visually higher like Row
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.icon),
                        contentDescription = "Comic Icon",
                        modifier = Modifier.size(35.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "ComicFlare",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular)),
                        color = Color(0xFFF2F2F2)
                    )
                }
            },
            actions = {

                WiggleNotificationIcon {
                    // This runs AFTER the wiggle animation
                    // Example:
                    // navController.navigate("notifications")
                }

            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (loading) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
//                CircularProgressIndicator(color = Color.White)

                IconCircularProgress(
                    iconRes = R.drawable.logo_icon, // your app logo
                    progressColor = Color(0XFFFF3C4B),
                    size = 72.dp
                )
            }

        } else {

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(comics) { ComicItem(it) }
            }

            Spacer(modifier = Modifier.height(35.dp))

            SectionHeader("Genre Comics", 1, rootNavController)

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(comicsGenre) { ComicGenreItem(it) }
            }

            Spacer(modifier = Modifier.height(35.dp))

            SectionHeader("Recommended Comics", 0, rootNavController)

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(comicsRecommended) { ComicRecommendedItem(it) }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, isGenereScreen : Int, rootNavController: NavHostController) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.outfit_regular))
        )

        if (isGenereScreen == 1) {
            Text(
                modifier = Modifier.clickable(
                    onClick = { rootNavController.navigate(Screen.GenereScreen.route)}
                ),
                text = "View More >",
                color = Color.White,
                fontSize = 14.sp
            )
        }
        else {
            Text(
                modifier = Modifier.clickable(
                    onClick = { rootNavController.navigate(Screen.RecommendedScreen.route)}
                ),
                text = "View More >",
                color = Color.White,
                fontSize = 14.sp
            )
        }
    }

    Spacer(modifier = Modifier.height(25.dp))
}
