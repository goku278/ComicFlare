package com.ominfo.comicflare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.ominfo.comicflare.ui.theme.ComicFlareTheme
import com.ominfo.comicflare.view.routing.AppNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComicFlareTheme {
//                SplashScreen()

                ComicFlareTheme {
                    val navController = rememberNavController()
                    AppNavHost(
                        navController = navController,
                    )
//                    CardScreen()
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun CardScreen() {

    val mainImage =
        "https://www.hdwallpapers.in/thumbs/2020/village_near_alps_lake_around_mountain_panorama_switzerland_hd_travel-t2.jpg"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .navigationBarsPadding()
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0XFFFEEBE7))
                .padding(12.dp)
        ) {

            Column {

                // 🔹 Main Image
                AsyncImage(
                    model = mainImage,
                    contentDescription = "Travel Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(12.dp))
                )

                Spacer(Modifier.height(12.dp))

                // 🔹 Title + Favorite
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Hill Climbing",
                        color = Color.White,
                        fontSize = 16.sp
                    )

                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Favourite",
                        tint = Color.Red,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(Modifier.height(8.dp))

                // 🔹 Location
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location",
                        tint = Color.Gray,
                        modifier = Modifier.size(18.dp)
                    )

                    Text(
                        text = "San Francisco",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }

                Spacer(Modifier.height(20.dp))

                // 🔹 Circular Image List
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DisplayRoundedBox(mainImage, overlap = false)

                    DisplayRoundedBox(
                        "https://wallpapersok.com/images/high/explore-nature-whether-up-close-or-from-afar-6210ais2mr76sby7.webp",
                        overlap = true
                    )

                    DisplayRoundedBox(
                        "https://m.media-amazon.com/images/I/81hzrFrTgIL.png",
                        overlap = true
                    )
                }
            }
        }
    }
}

@Composable
fun DisplayRoundedBox(
    image: String,
    overlap: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .then(
                if (overlap) Modifier.offset(x = (-16).dp)
                else Modifier
            )
            .clip(CircleShape)
            .background(Color.LightGray)
            .border(2.dp, Color.White, CircleShape), // helps separation
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

