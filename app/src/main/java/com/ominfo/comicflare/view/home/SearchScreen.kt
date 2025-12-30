package com.ominfo.comicflare.view.home

import android.util.Log
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.ComicSearchItems
import com.ominfo.comicflare.model.ComicSearchResponse
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory
import com.ominfo.comicflare.viewmodel.SearchViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter

@OptIn(FlowPreview::class)
@Composable
//@Preview(showBackground = true)
fun SearchScreen(
    navController: NavHostController
) {

    val searchViewModel: SearchViewModel = viewModel(
        factory = ComicsViewModelFactory()
    )

    var searchText by remember { mutableStateOf("Hun") }

    val searchResults by searchViewModel.searchResults.collectAsState()
    val loading by searchViewModel.loading.collectAsState()

    LaunchedEffect(searchText) {
        searchViewModel.updateSearchQuery(searchText)
    }

    /* ------------------ DEBOUNCE (400ms) ------------------ */

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .navigationBarsPadding()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {
        var showPreviousSearches by remember { mutableStateOf(false) }
        var searchText by remember { mutableStateOf("") }

        val textFieldBorderColor by animateColorAsState(
            targetValue = if (showPreviousSearches) Color.Red else Color.White
        )
        Column(
            modifier = Modifier.fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = searchText,
                onValueChange = { searchText = it
                    Log.d("TEXT", "Typed: $it")
                    searchViewModel.searchComicsImmediately(searchText)
                },
                enabled = true,
                readOnly = false,
                singleLine = true,

                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 15.sp
                ),

                placeholder = {
                    Text(
                        text = "Search for comics",
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 14.sp
                    )
                },

                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (showPreviousSearches) showPreviousSearches = false
                            else showPreviousSearches = true
                        }
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.menu_icon),
                            contentDescription = "Menu Icon",
                            modifier = Modifier.size(30.dp),
                            tint = Color.White
                        )
                    }
                },

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Search
                ),

                keyboardActions = KeyboardActions(
                    onSearch = {
                        // handle search action
                    }
                ),

                shape = RoundedCornerShape(35.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = Color.Transparent,
                    unfocusedLabelColor = Color.Transparent,
                    focusedContainerColor = Color(0XFF0D0D0D),
                    unfocusedContainerColor = Color.Transparent
                ),

                interactionSource = remember { MutableInteractionSource() }
            )

//            callSearchApi(searchText, searchViewModel)

            /* var comicSearchItems = listOf(
                 ComicSearchItems(
                     comicTitle = "Hunter x Hunter",
                     comicIcon = "https://m.media-amazon.com/images/M/MV5BNzc4MTA1NTEzNV5BMl5BanBnXkFtZTgwMDE1OTE4MzE@._V1_.jpg",
                     comicEditionYear = "2011",
                     comicLanguage = "English",
                     comicGenere = "Action, Adventure, Japan",
                     comicPrice = "Rs. 100.00",
                     comicRating = "4.0"
                 ),
                 ComicSearchItems(
                     comicTitle = "Naruto Shippuden",
                     comicIcon = "https://m.media-amazon.com/images/I/810Xo+d8xlL.jpg",
                     comicEditionYear = "2007",
                     comicLanguage = "English",
                     comicGenere = "Action, Ninja, Japan",
                     comicPrice = "Rs. 100.00",
                     comicRating = "4.0"
                 ),
                 ComicSearchItems(
                     comicTitle = "One Piece",
                     comicIcon = "https://m.media-amazon.com/images/I/A1da7JNiqWL.jpg",
                     comicEditionYear = "1999",
                     comicLanguage = "English",
                     comicGenere = "Adventure, Fantasy, Japan",
                     comicPrice = "Rs. 100.00",
                     comicRating = "4.0"
                 ),
                 ComicSearchItems(
                     comicTitle = "Dragon Ball Z",
                     comicIcon = "https://m.media-amazon.com/images/M/MV5BN2VlNTdlMzQtYzE5OC00YmYwLTgyZTItYjEzMWY0ZDNjMTJhXkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg",
                     comicEditionYear = "1989",
                     comicLanguage = "Hindi / English",
                     comicGenere = "Action, Martial Arts, Japan",
                     comicPrice = "Rs. 100.00",
                     comicRating = "4.0"
                 ),
                 ComicSearchItems(
                     comicTitle = "Dragon Ball Z Kai",
                     comicIcon = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTDkHSQQy7DfVwScpVZ6ZfFQEl5O1Gc9is6Ig&s",
                     comicEditionYear = "1989",
                     comicLanguage = "Hindi / English",
                     comicGenere = "Action, Martial Arts, Japan",
                     comicPrice = "100.00",
                     comicRating = "5.0"
                 ),
                 ComicSearchItems(
                     comicTitle = "Dragon Ball AF",
                     comicIcon = "https://i.pinimg.com/originals/3c/56/73/3c56738a4bff4a091d80a8b1a309ed97.jpg",
                     comicEditionYear = "1989",
                     comicLanguage = "Hindi / English",
                     comicGenere = "Action, Martial Arts, Japan",
                     comicPrice = "Rs. 150.00",
                     comicRating = "4.4"
                 ),
                 ComicSearchItems(
                     comicTitle = "Ninja Hattori",
                     comicIcon = "https://wallpapers.com/images/hd/ninja-hattori-main-characters-un6rtriscf6m8op3.jpg",
                     comicEditionYear = "1989",
                     comicLanguage = "Hindi / English",
                     comicGenere = "Action, Martial Arts, Japan",
                     comicPrice = "Rs. 100.00",
                     comicRating = "4.0"
                 )

             )*/

//            comicSearchItems = listOf<ComicSearchItems>()

            if (showPreviousSearches) {
                // Display previous searches
                DisplayPreviousSearches(
                    modifier = Modifier.weight(1f) // 🔥 IMPORTANT
                )
            } else {
                var comicSearchItems = mutableListOf<ComicSearchItems>()
                if (comicSearchItems.isNullOrEmpty()) SearchScreen4()
                else {
                    comicSearchItems = mutableListOf()
                    Log.d("SearchScreen", "searchResults => $searchResults")

                    mapSearchResultsToComicSearchItems(searchResults, comicSearchItems)

                    SearchScreen2(comicSearchItems)
                }
            }
        }
    }
}

private fun mapSearchResultsToComicSearchItems(
    searchResults: List<ComicSearchResponse>,
    comicSearchItems: MutableList<ComicSearchItems>
): List<ComicSearchItems> {
    return searchResults.map { search ->
        ComicSearchItems(
            id = search.id,
            comicTitle = search.comicTitle,
            comicIcon = search.comicIcon,
            comicPrice = search.price.toString(),
            comicLanguage = search.language,
            comicRating = search.rating.toString(),
            comicEditionYear = search.editionYear.toString(),
            comicGenere = "Action | Adventure"
        )
    }
}


@Composable
fun DisplayPreviousSearches(
    modifier: Modifier
) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Previous Search"
        )
    }

    Spacer(Modifier.height(35.dp))

    Divider(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.DarkGray)
            .border(width = 1.dp, color = Color.DarkGray)
    )

    Spacer(Modifier.height(25.dp))

    val previousSearchList = mutableListOf<String>()

    previousSearchList.add("Chainsaw Man")
    previousSearchList.add("Hunter X Hunter")
    previousSearchList.add("Dragon Ball Z")
    previousSearchList.add("Naruto")
    previousSearchList.add("My Hero Academia")

    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(previousSearchList) { previousSearch ->
            DisplayPreviousSearch(previousSearch)
        }
    }

}

@Composable
fun DisplayPreviousSearch(previousSearch: String) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$previousSearch",
            style = TextStyle(
                color = Color(0XFFFFFFFF),
                fontSize = 18.sp
            )
        )

        Icon(
            imageVector = Icons.Default.Cancel,
            contentDescription = "Menu Icon",
            tint = Color.White
        )
    }
}


/*
@Composable
fun SearchScreen(
    navController: NavHostController
) {
    var showPreviousSearches by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .navigationBarsPadding()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {

        */
/* ================= SEARCH FIELD ================= *//*

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = searchText,
            onValueChange = { searchText = it },
            singleLine = true,

            textStyle = TextStyle(color = Color.White, fontSize = 15.sp),

            placeholder = {
                Text(
                    text = "Search for comics",
                    color = Color.White.copy(alpha = 0.6f)
                )
            },

            trailingIcon = {
                IconButton(
                    onClick = { showPreviousSearches = !showPreviousSearches }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.menu_icon),
                        contentDescription = "Menu Icon",
                        tint = Color.White
                    )
                }
            },

            shape = RoundedCornerShape(35.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color.Red,
                unfocusedBorderColor = Color.White,
                focusedContainerColor = Color(0XFF0D0D0D),
                unfocusedContainerColor = Color(0XFF0D0D0D)
            )
        )

        */
/* 🔥 MOVED OUTSIDE ROW *//*

        if (showPreviousSearches) {
            Spacer(modifier = Modifier.height(16.dp))
            DisplayPreviousSearches(
                modifier = Modifier.weight(1f) // 🔥 IMPORTANT
            )
        }
    }
}

@Composable
fun DisplayPreviousSearches(
    modifier: Modifier = Modifier
) {
    val previousSearchList = remember {
        listOf(
            "Chainsaw Man",
            "Hunter X Hunter",
            "Dragon Ball Z",
            "Naruto",
            "My Hero Academia"
        )
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        Text(
            text = "Previous Searches",
            color = Color.White,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(12.dp))

        Divider(color = Color.DarkGray)

        Spacer(Modifier.height(12.dp))

        LazyColumn {
            items(previousSearchList) { previousSearch ->
                DisplayPreviousSearch(previousSearch)
            }
        }
    }
}

@Composable
fun DisplayPreviousSearch(previousSearch: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = previousSearch,
            color = Color.White,
            fontSize = 18.sp
        )

        Icon(
            imageVector = Icons.Default.Cancel,
            contentDescription = "Remove",
            tint = Color.White
        )
    }
}*/
