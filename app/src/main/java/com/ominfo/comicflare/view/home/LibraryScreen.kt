package com.ominfo.comicflare.view.home

import android.util.Log
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.ComicSearchItems
import java.time.format.TextStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//@Preview(showBackground = true)
fun LibraryScreen(
    rootNavController: NavHostController
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
            .padding(horizontal = 16.dp)
            .navigationBarsPadding()
            .statusBarsPadding()
    ) {
        TopAppBar(
            windowInsets = WindowInsets(0, 0, 0, 0), // 🔥 removes top inse
            title = {
                Text(
                    text = "Library",
                    color = Color(0xFFFEFEFE),
                    fontSize = 22.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            },
            navigationIcon = {
                Image(
                    painter = painterResource(id = R.drawable.icon),
                    contentDescription = "App Icon",
                    modifier = Modifier.size(35.dp)
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black
            )
        )

        Spacer(Modifier.height(35.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Chips
           LibraryChips()
        }

        Spacer(Modifier.height(35.dp))

        var comicLibraryItems = listOf(
            ComicSearchItems(
                comicTitle = "Hunter x Hunter",
                comicIcon = "https://m.media-amazon.com/images/M/MV5BNzc4MTA1NTEzNV5BMl5BanBnXkFtZTgwMDE1OTE4MzE@._V1_.jpg",
                comicEditionYear = "2011",
                comicLanguage = "English",
                comicGenere = "Action, Adventure, Japan",
                comicPrice = "Rs. 100.00",
                comicRating = "4.0",
                id = 1
            ),
            ComicSearchItems(
                comicTitle = "Naruto Shippuden",
                comicIcon = "https://m.media-amazon.com/images/I/810Xo+d8xlL.jpg",
                comicEditionYear = "2007",
                comicLanguage = "English",
                comicGenere = "Action, Ninja, Japan",
                comicPrice = "Rs. 100.00",
                comicRating = "4.0",
                id = 2
            ),
            ComicSearchItems(
                comicTitle = "One Piece",
                comicIcon = "https://m.media-amazon.com/images/I/A1da7JNiqWL.jpg",
                comicEditionYear = "1999",
                comicLanguage = "English",
                comicGenere = "Adventure, Fantasy, Japan",
                comicPrice = "Rs. 100.00",
                comicRating = "4.0",
                id = 3
            ),
            ComicSearchItems(
                comicTitle = "Dragon Ball Z",
                comicIcon = "https://m.media-amazon.com/images/M/MV5BN2VlNTdlMzQtYzE5OC00YmYwLTgyZTItYjEzMWY0ZDNjMTJhXkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg",
                comicEditionYear = "1989",
                comicLanguage = "Hindi / English",
                comicGenere = "Action, Martial Arts, Japan",
                comicPrice = "Rs. 100.00",
                comicRating = "4.0",
                id = 4
            ),
            ComicSearchItems(
                comicTitle = "Dragon Ball Z Kai",
                comicIcon = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTDkHSQQy7DfVwScpVZ6ZfFQEl5O1Gc9is6Ig&s",
                comicEditionYear = "1989",
                comicLanguage = "Hindi / English",
                comicGenere = "Action, Martial Arts, Japan",
                comicPrice = "100.00",
                comicRating = "5.0",
                id = 5
            ),
            ComicSearchItems(
                comicTitle = "Dragon Ball AF",
                comicIcon = "https://i.pinimg.com/originals/3c/56/73/3c56738a4bff4a091d80a8b1a309ed97.jpg",
                comicEditionYear = "1989",
                comicLanguage = "Hindi / English",
                comicGenere = "Action, Martial Arts, Japan",
                comicPrice = "Rs. 150.00",
                comicRating = "4.4",
                id = 6
            ),
            ComicSearchItems(
                comicTitle = "Ninja Hattori",
                comicIcon = "https://wallpapers.com/images/hd/ninja-hattori-main-characters-un6rtriscf6m8op3.jpg",
                comicEditionYear = "1989",
                comicLanguage = "Hindi / English",
                comicGenere = "Action, Martial Arts, Japan",
                comicPrice = "Rs. 100.00",
                comicRating = "4.0",
                id = 7
            )
        )

     //   )//

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
                .wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(comicLibraryItems) { comicLibrary ->
                Row (
                    modifier = Modifier.fillMaxWidth()
                        .height(IntrinsicSize.Min)
                ) {
                    Box(
                        modifier = Modifier.weight(1f)
                            .border(width = 1.dp,
                                color = Color.Transparent,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(shape = RoundedCornerShape(12.dp))
                    ) {
                        AsyncImage(
                            modifier = Modifier.fillMaxWidth().aspectRatio(3f/4f),
                            model = comicLibrary.comicIcon,
                            contentDescription = "Library Image",
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    ) {
                        Text(
                            text = "${comicLibrary.comicTitle}",
                            style = androidx.compose.ui.text.TextStyle(
                                color = Color(0XFFF2F2F2),
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.inter_regular))
                            )
                        )

                        Log.d("LibraryScreen", "${comicLibrary.comicLanguage}")

                        val language = comicLibrary.comicLanguage
                            .split("/")
                            .map { it.trim() }

//                        var selectedGenre by rememberSaveable { mutableStateOf(genres.firstOrNull()) }

                        Spacer(Modifier.height(16.dp))

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            language.forEach { genre ->
                                Text(
                                    text = genre,
                                    color = Color(0xFFF2F2F2),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(
                                        Font(R.font.inter_regular)
                                    )
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                tint = Color.Yellow,
                                contentDescription = "Star Rating Icon"
                            )

                            Spacer(Modifier.width(5.dp))

                            Text(
                                text = "${comicLibrary.comicRating}",
                                style = androidx.compose.ui.text.TextStyle(
                                    color = Color(0XFFF2F2F2),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.inter_regular))
                                )
                            )
                        }

                        Spacer(
                            Modifier.height(16.dp)
                        )

                        val genres = comicLibrary.comicGenere.split(",")

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            genres.forEachIndexed { _, genre ->
                                OutlineChip(label = genre)
                            }
                        }
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
                .wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(comicLibraryItems) { searchedComics ->
                DisplaySearchedComics(searchedComics)
            }
        }
    }
}

@Composable
fun OutlineChip(label: String) {
    Box(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = Color(0xFF858585),
                shape = RoundedCornerShape(7.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color(0xFFF2F2F2),
            fontFamily = FontFamily(
                Font(R.font.inter_regular)
            )
        )
    }
}


@Composable
fun LibraryChips() {

    var selectedChip by rememberSaveable { mutableStateOf("Continue Reading") }

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DisplayChip(
            chipLabel = "Continue Reading",
            isSelected = selectedChip == "Continue Reading",
            onClick = { selectedChip = "Continue Reading" }
        )

        DisplayChip(
            chipLabel = "Purchased",
            isSelected = selectedChip == "Purchased",
            onClick = { selectedChip = "Purchased" }
        )
    }
}

@Composable
fun DisplayChip(
    chipLabel: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {

    val boxColor by animateColorAsState(
        targetValue = if (isSelected) Color(0xFFFFECED) else Color.Transparent,
        label = "BoxColor"
    )

    val textColor by animateColorAsState(
        targetValue = if (isSelected) Color(0xFFB52B35) else Color(0xFF858585),
        label = "TextColor"
    )

    val borderColor by animateColorAsState(
        targetValue = if (isSelected) Color(0xFFB52B35) else Color(0XFFF858585),
        label = "BorderColor"
    )

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                color = boxColor,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = chipLabel,
            color = textColor,
            fontSize = 14.sp
        )
    }
}
