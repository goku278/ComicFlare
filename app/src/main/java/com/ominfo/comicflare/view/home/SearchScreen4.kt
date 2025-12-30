package com.ominfo.comicflare.view.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun SearchScreen4() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
    ) {
        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
            val (icon, texts) = createRefs()

            Image(
                painter = painterResource(id = R.drawable.not_found),
                contentDescription = "Not Found Image",
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(icon) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                    }
            )

            Column(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(texts) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom, margin =15.dp)
                    }
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Not Found",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontFamily = FontFamily(Font(R.font.inter_regular)),
                        fontSize = 32.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(25.dp))

                Text(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = "Sorry, the keyword you entered could not be found. Try to check again or search with another keyword. ",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontFamily = FontFamily(Font(R.font.inter_regular)),
                        fontSize = 16.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}