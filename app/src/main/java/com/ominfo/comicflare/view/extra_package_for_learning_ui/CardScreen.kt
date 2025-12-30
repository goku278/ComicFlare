package com.ominfo.comicflare.view.extra_package_for_learning_ui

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
import androidx.compose.foundation.layout.size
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
import coil.compose.AsyncImage

@Composable
@Preview(showBackground = true)
fun CardScreen() {
    // https://www.hdwallpapers.in/thumbs/2020/village_near_alps_lake_around_mountain_panorama_switzerland_hd_travel-t2.jpg

    Box(
        modifier = Modifier.width(150.dp).aspectRatio(3f/4f)
            .border(width = 1.dp, color = Color.Transparent, shape = RoundedCornerShape(12.dp))
            .clip(shape = RoundedCornerShape(12.dp))
            .background(color = Color(0XFFFEEBE7))
    ) {

        val image = "https://www.hdwallpapers.in/thumbs/2020/village_near_alps_lake_around_mountain_panorama_switzerland_hd_travel-t2.jpg"

        Box (
            modifier = Modifier.wrapContentSize(),

        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                AsyncImage(
                    model = image,
                    contentScale = ContentScale.Crop,
                    contentDescription = "Travel Image"
                )

                Spacer(Modifier.height(15.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Hill Climbing",
                        style = TextStyle(
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    )

                    Box(
                        modifier = Modifier.size(80.dp).clip(shape = CircleShape)
                            .border(width = 1.dp, color = Color.Transparent, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier.size(45.dp),
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favourite Icon",
                        )
                    }
                }

                Row (
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(45.dp),
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Location Icon",
                        tint = Color(0XFFA1A1A1)
                    )

                    Text(
                        text = "San Fransisco",
                        style = TextStyle(
                            color = Color(0XFFA1A1A1),
                            fontSize = 15.sp,
                        )
                    )
                }

                Spacer(Modifier.height(35.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.weight(0.5f).wrapContentHeight(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val image = "https://www.hdwallpapers.in/thumbs/2020/village_near_alps_lake_around_mountain_panorama_switzerland_hd_travel-t2.jpg"
                        DisplayRoundedBox(image)
                        val image2 = "https://wallpapersok.com/images/high/explore-nature-whether-up-close-or-from-afar-6210ais2mr76sby7.webp"
                        DisplayRoundedBox(image2)
                        val image4 = "https://m.media-amazon.com/images/I/81hzrFrTgIL.png"
                        DisplayRoundedBox(image4)
                    }
                }
            }
        }
    }
}

@Composable
fun DisplayRoundedBox(image: String) {
    Box(
        modifier = Modifier.size(45.dp)
            .border(width = 1.dp, color = Color.Transparent, shape = CircleShape)
            .clip(shape = CircleShape)
    ) {
        AsyncImage(
            modifier = Modifier.size(25.dp),
            model = image,
            contentDescription = "Image List As Icon"
        )
    }
}