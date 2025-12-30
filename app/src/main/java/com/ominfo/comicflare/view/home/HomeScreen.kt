package com.ominfo.comicflare.view.home

import android.R.attr.onClick
import android.util.Log
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.google.gson.Gson
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.ComicResponse
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.model.RecommendedComics
import com.ominfo.comicflare.view.util.IconCircularProgress
import com.ominfo.comicflare.viewmodel.ComicsViewModel
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComicFlareTopAppBar(
    onNotificationClick: () -> Unit = {}
) {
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

            /*WiggleNotificationIcon {
                // This runs AFTER the wiggle animation
                // Example:
                // navController.navigate("notifications")
            }
*/
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black
        )
    )
}

/*@Composable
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
}*/



@Composable
//@Preview(showBackground = true)
fun HomeScreen(
    navController: NavHostController,
    viewModel: ComicsViewModel = viewModel(factory = ComicsViewModelFactory())
) {

    val comics by viewModel.comics.collectAsState()

    val comicsRecommended by viewModel.comicsRecommended.collectAsState()

    val comicsGenre by viewModel.comicsGenre.collectAsState()

    val loading by viewModel.loading.collectAsState()


    /* ✅ SAFE logging (optional, for debugging only) */
    LaunchedEffect(comics) {
//        viewModel.fetchComics()
        Log.d("HomeScreen", Gson().toJson(comics))
    }

    ComicFlareTopAppBar ( onNotificationClick = {
        // handle click
    })

    Spacer(modifier = Modifier.height(20.dp))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {

        /* ===================== CONTENT ===================== */

        if (loading) {

            //* ---------- LOADING STATE ---------- *//*
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                /*CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp
                )*/

                IconCircularProgress(
                    iconRes = R.drawable.logo_icon, // your app logo
                    progressColor = Color(0XFFFF3C4B),
                    size = 72.dp
                )
            }

        } else {

            //* ---------- COMICS LIST ---------- *//*
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
//                verticalAlignment = Alignment.CenterVertically
            ) {
                items(comics) { comic ->
                    ComicItem(comic)
                }
            }

            Spacer(Modifier.height(35.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Genere Comics",
                    style = TextStyle(
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.outfit_regular)),
                        fontSize = 16.sp
                    )
                )

                Text(
                    text = "View More >",
                    style = TextStyle(
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.outfit_regular)),
                        fontSize = 16.sp
                    )
                )
            }

            Spacer(Modifier.height(25.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
//                verticalAlignment = Alignment.CenterVertically
            ) {
                items(comicsGenre) { comic ->
                    ComicGenreItem(comic)
                }
            }

            Spacer(Modifier.height(35.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Recommended Comics",
                    style = TextStyle(
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.outfit_regular)),
                        fontSize = 16.sp
                    )
                )

                Text(
                    text = "View More >",
                    style = TextStyle(
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.outfit_regular)),
                        fontSize = 16.sp
                    )
                )
            }

            Spacer(Modifier.height(25.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
//                verticalAlignment = Alignment.CenterVertically
            ) {
                items(comicsRecommended) { comic ->
                    ComicRecommendedItem(comic)
                }
            }


        }
    }
}

@Composable
fun ComicGenreItem(genreComics: GenreResponse) {
    Box(
        modifier = Modifier
            .width(120.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {

        /* ---------- IMAGE ---------- */
        AsyncImage(
            model = genreComics.genreIcon,
            contentDescription = "Genere Comics",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        /* ---------- TITLE OVERLAY ---------- */
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.7f)
                        )
                    )
                )
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            genreComics.genreTitle?.let {
                Text(
                    text = it,
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    ),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun ComicRecommendedItem(recommendedComics: RecommendedComics) {

    Box(
        modifier = Modifier
            .width(120.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {

        /* ---------- IMAGE ---------- */
        AsyncImage(
            model = recommendedComics.icon,
            contentDescription = "Recommended Comics",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        /* ---------- TITLE OVERLAY ---------- */
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.7f)
                        )
                    )
                )
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = recommendedComics.title,
                style = TextStyle(
                    color = Color.White,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
fun ComicItem(comic: ComicResponse) {

    Column(
        modifier = Modifier
            .width(130.dp)
            .wrapContentHeight()
    ) {

        /* ================= IMAGE CARD ================= */
        AsyncImage(
            model = comic.comicIcon,
            contentDescription = "Comic Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(8.dp))

        /* ================= COMIC TITLE ================= */
        Text(
            text = comic.comicTitle ?: "Solo Leveling",
            style = TextStyle(
                color = Color.White,
                fontSize = 15.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        /* ================= RATING + PRICE ================= */
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.StarRate,
                contentDescription = "Rating",
                tint = Color(0xFFFFBB33),
                modifier = Modifier.size(14.dp)
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "4.9",
                style = TextStyle(
                    color = Color(0xFFB5B5B5),
                    fontSize = 13.sp
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "₹149",
                style = TextStyle(
                    color = Color(0xFFB5B5B5),
                    fontSize = 13.sp
                )
            )
        }
    }
}
