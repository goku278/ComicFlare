package com.ominfo.comicflare.view.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.ominfo.comicflare.R

@Composable
@Preview(showBackground = true)
fun LibraryScreen2() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
            .padding(horizontal = 16.dp, vertical = 25.dp)
            .navigationBarsPadding()
            .statusBarsPadding()
    ) {
        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
            val (toolbar, icon, text, subText) = createRefs()

            Row(
                modifier = Modifier.fillMaxWidth().constrainAs(toolbar) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "Arrow Icon",
                    modifier = Modifier.size(25.dp)
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "Library",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            Image(
                modifier = Modifier.fillMaxWidth().constrainAs(icon) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(toolbar.bottom)
                    bottom.linkTo(parent.bottom)
                },
                painter = painterResource(id = R.drawable.not_found),
                contentDescription = "No Found Image"
            )

            Text(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom)
                    },
                text = "Your List is Empty",
                style = TextStyle(
                    color = Color(0XFFFEFEFE),
                    fontSize = 32.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                ),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(25.dp))

            Text(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(subText) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(text.bottom, margin = 16.dp)
                    },
                text = "It seems you haven’t added anything to the anime favourites",
                style = TextStyle(
                    color = Color(0XFFFEFEFE),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                ),
                textAlign = TextAlign.Center
            )
        }

    }

}