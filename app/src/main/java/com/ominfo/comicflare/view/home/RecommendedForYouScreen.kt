package com.ominfo.comicflare.view.home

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.RecommendedComics
import com.ominfo.comicflare.view.routing.Screen
import com.ominfo.comicflare.viewmodel.ComicsViewModel
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory

@Composable
//@Preview(showBackground = true)
fun RecommendedForYouScreen(navController: NavHostController, viewModel: ComicsViewModel = viewModel(factory = ComicsViewModelFactory())) {

    val comics by viewModel.comics.collectAsState()
    val comicsRecommended by viewModel.comicsRecommended.collectAsState()
    val comicsGenre by viewModel.comicsGenre.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .navigationBarsPadding()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {
        RecommendedComicsAppBar(
            onBackClick = {
                navController.popBackStack()
            },
            onMenuClick = {}
        )

        Spacer(
            Modifier.height(55.dp)
        )

        val recommendedComicsList: List<RecommendedComics>? = null

        initApi2(viewModel = viewModel, recommendedComicsList, navController)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendedComicsAppBar(
    onBackClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    TopAppBar(
        windowInsets = WindowInsets(0, 0, 0, 0), // keeps it visually similar to Row
        title = {
            Text(
                text = "Recommended Comics",
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular)),
                color = Color.White
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back Arrow",
                    tint = Color.White,
                    modifier = Modifier.size(25.dp)
                )
            }
        },
        actions = {
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = Color.White,
                    modifier = Modifier.size(25.dp)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        )
    )
}


@Composable
fun initApi2(viewModel: ComicsViewModel,
             recommendedComics2: List<RecommendedComics>?,
             navController: NavHostController
) {
    val comics by viewModel.comics.collectAsState()
    val recommendedComics by viewModel.comicsRecommended.collectAsState()
    val comicsGenre by viewModel.comicsGenre.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Spacer(Modifier.height(35.dp))

//    recommendedComics2 = recommendedComics

//    DisplayGenereList(comicsGenre)

    val comicGenresMap: Map<Int, List<String>> = mapOf(
        1 to listOf("Action", "Drama", "Fantasy"),
        2 to listOf("Action", "Adventure", "Ninja"),
        3 to listOf("Adventure", "Comedy", "Fantasy"),
        4 to listOf("Action", "Dark Fantasy", "Supernatural"),
        5 to listOf("Superhero", "Action", "School"),
        6 to listOf("Action", "Curse", "Dark Fantasy"),
        7 to listOf("Action", "Martial Arts", "Sci-Fi"),
        8 to listOf("Action", "Soul Reaper", "Supernatural"),
        9 to listOf("Horror", "Psychological", "Dark Fantasy"),
        10 to listOf("Thriller", "Mystery", "Psychological"),
        11 to listOf("Adventure", "Alchemy", "Fantasy"),
        12 to listOf("Action", "Horror", "Dark Comedy")
    )

//    recommendedComics.get(0).g


    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(recommendedComics) { comic ->
            RecommendedComicItem(
                recommendedComics = comic,
                genres = comicGenresMap[comic.id].orEmpty(),
                navController
            )
        }
    }
}


@Composable
fun RecommendedComicItem(
    recommendedComics: RecommendedComics,
    genres: List<String>,
    navController: NavHostController
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                // ✅ SEND DATA
                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("recommendedComic", recommendedComics)

                // ✅ NAVIGATE
                navController.navigate(Screen.ComicDetailsScreen.route)
            },
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(180.dp)
                .border(
                    width = 1.dp,
                    color = Color.Transparent,
                    shape = RoundedCornerShape(16.dp)
                )
                .clip(shape = RoundedCornerShape(16.dp))

        ) {
            AsyncImage(
                model = recommendedComics.icon,
                contentDescription = "Recommended Icon",
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        width = 1.dp,
                        color = Color.Transparent,
                        shape = RoundedCornerShape(18.dp)
                    ),
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(
                text = recommendedComics.title,
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                genres.forEachIndexed { index, genre ->
                    Text(
                        text = if (index == genres.lastIndex)
                            genre
                        else
                            "$genre |",
                        style = TextStyle(
                            color = Color(0xFFACACAC),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.inter_regular))
                        )
                    )
                }
            }

            Spacer(
                Modifier.height(25.dp)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    modifier = Modifier.size(15.dp),
                    imageVector = Icons.Default.Star,
                    tint = Color.Yellow,
                    contentDescription = "Star Rating Icon"
                )

                Spacer(Modifier.width(7.dp))

                Text(
                    text = "${recommendedComics.rating}",
                    style = TextStyle(
                        color = Color(0XFFACACAC),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            Spacer(Modifier.height(25.dp))

            Text(
                text = "${recommendedComics.price}",
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )
        }
    }
}