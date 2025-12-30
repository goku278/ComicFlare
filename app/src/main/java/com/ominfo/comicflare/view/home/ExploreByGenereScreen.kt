package com.ominfo.comicflare.view.home

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MenuOpen
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.viewmodel.ComicsViewModel
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory

@Composable
//@Preview
fun ExploreByGenereScreen(
    rootNavController: NavHostController,
    viewModel: ComicsViewModel = viewModel(factory = ComicsViewModelFactory())
) {

//    initApi(viewModel)

    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1.5f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "Back Arrow"
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "Explore By Genere",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontSize = 22.sp,
                        fontFamily = FontFamily(
                            Font(
                                R.font.inter_regular
                            )
                        )
                    )
                )
            }

            Row(
                modifier = Modifier.weight(0.4f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    imageVector = Icons.Default.MenuOpen,
                    tint = Color.White,
                    contentDescription = "Back Arrow"
                )
            }

        }

      /*  var genereList = mutableListOf<GenreResponse>()

        var genreResponse = GenreResponse(id = 1,
            genreIcon = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRTdWP4Bp47LtmGtyA_YZXJNe88y85JWo-A1w&s",
            genreTitle = "Title-1")

        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)
        genereList.add(genreResponse)

        Spacer(Modifier.height(35.dp))*/

//        DisplayGenereList(genereList)

        initApi(viewModel)
    }
}

@Composable
fun initApi(viewModel: ComicsViewModel) {
    val comics by viewModel.comics.collectAsState()
    val comicsRecommended by viewModel.comicsRecommended.collectAsState()
    val comicsGenre by viewModel.comicsGenre.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Spacer(Modifier.height(35.dp))

    DisplayGenereList(comicsGenre)
}

@Composable
fun DisplayGenereList(genereResponse: List<GenreResponse>) {
    Log.d("Explore", "Genere Response => $genereResponse")
    LazyVerticalGrid(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(genereResponse) { genre ->
            GenericGridItem(genre)

        }
    }
}

@Composable
fun GenericGridItem(genere: GenreResponse) {
    Box (modifier = Modifier.fillMaxWidth()) {
        AsyncImage(
            model = genere.genreIcon,
            contentDescription = "Genere Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth(1f)
                .height(150.dp)
                .border(width = 1.dp, color = Color.LightGray, shape = RoundedCornerShape(18.dp))
                .clip(shape = RoundedCornerShape(18.dp))
        )

        Box (
            modifier = Modifier.fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(vertical = 25.dp, horizontal = 16.dp),
        ) {
            genere.genreTitle?.let {
                Text(
                    text = it,
                    style = TextStyle(
                        color = Color(0XFFFFFFFF),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

        }
    }
}