package com.ominfo.comicflare.view.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.ComicSearchItems

@Composable
//@Preview(showBackground = true)
fun SearchScreen2(
    comicSearchItems: List<ComicSearchItems>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .navigationBarsPadding()
            .statusBarsPadding()
//            .padding(horizontal = 16.dp, vertical = 25.dp)
    ) {
        var search by rememberSaveable { mutableStateOf("") }
        var searchClicked by rememberSaveable { mutableStateOf(false) }

        Log.d("SearcScreen2", "COMIC SEARCH ITEMS => $comicSearchItems")

        Spacer(Modifier.height(25.dp))

        Text(
            text = "Top Rated Comics",
            style = TextStyle(
                color = Color(0XFFFFFFFF),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular)),
            )
        )

        Spacer(Modifier.height(35.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
                .wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(comicSearchItems) { searchedComics ->
                DisplaySearchedComics(searchedComics)
            }
        }
    }
}

@Composable
fun DisplaySearchedComics(comicSearchItems: ComicSearchItems) {
    Row(
        modifier = Modifier.fillMaxWidth().wrapContentHeight(),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Box(
            modifier = Modifier
                .weight(1f)
                .wrapContentHeight()
                .border(
                    width = 1.dp, color = Color.Transparent,
                    shape = RoundedCornerShape(16.dp)
                )
                .clip(shape = RoundedCornerShape(16.dp)),
        ) {
            AsyncImage(
                model = comicSearchItems.comicIcon,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f/4f),
                contentScale = ContentScale.Crop,
                contentDescription = "Searched Comic Image"
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "${comicSearchItems.comicTitle}",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 15.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )

            var languageList = comicSearchItems.comicLanguage.split("/")
            var count by rememberSaveable { mutableStateOf(1) }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Top
            ) {
//                for (i in languageList) {
                Box(
                    modifier = Modifier
                        .wrapContentSize()
                        .padding(horizontal = 5.dp, vertical = 5.dp)
                        .align(Alignment.Top),
                ) {
                    Text(
                        text = "${languageList.joinToString(" | ")} | ${comicSearchItems.comicEditionYear}",
                        style = TextStyle(
                            color = Color.White,
                            fontSize = 15.sp,
                            fontFamily = FontFamily(Font(R.font.inter_regular))
                        )
                    )

//                    }
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    tint = Color.Yellow,
                    contentDescription = "Taring star Icon",
                    imageVector = Icons.Default.Star,
                )

                Spacer(Modifier.width(5.dp))

                Text(
                    text = "${comicSearchItems.comicRating}",
                    style = TextStyle(
                        color = Color.Gray,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            Spacer(Modifier.height(5.dp))

            Text(
                text = "${comicSearchItems.comicPrice}",
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )

            Spacer(Modifier.height(5.dp))

            var list = comicSearchItems.comicGenere.split(",")

            list.forEach { item ->
                Box(
                    modifier = Modifier
                        .wrapContentSize()
                        .padding(end = 6.dp, bottom = 5.dp)
                        .border(1.dp, Color.Gray, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = item.trim(),
                        style = TextStyle(
                            color = Color(0XFFF2F2F2),
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.inter_regular))
                        )
                    )
                }
            }
        }
    }
}