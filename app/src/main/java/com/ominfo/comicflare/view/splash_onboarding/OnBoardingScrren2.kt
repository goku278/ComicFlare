package com.ominfo.comicflare.view.splash_onboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.routing.Screen
import com.ominfo.comicflare.view.util.pressScale

@Composable
fun OnBoardingScreen2(navController: NavHostController) {

    val swipeThreshold = 120f
    var totalDrag by remember { mutableStateOf(0f) }
    var navigated by remember { mutableStateOf(false) }

    Column (modifier = Modifier.fillMaxSize()
        .background(color = Color.Black)
        .statusBarsPadding()
        .navigationBarsPadding()

        .pointerInput(Unit) {
            detectHorizontalDragGestures(
                onHorizontalDrag = { change, dragAmount ->
                    change.consume()
                    totalDrag += dragAmount
                },
                onDragEnd = {
                    // RIGHT swipe → positive drag
                    if (totalDrag < -swipeThreshold && !navigated) {
                        navigated = true
                        navController.navigate(Screen.Onboarding4.route)
                    }

                    if (totalDrag > swipeThreshold && !navigated) {
                        navigated = true
                        navController.navigate(Screen.Onboarding1.route)
                    }
                    totalDrag = 0f
                }
            )
        }

    ) {

        ConstraintLayout(
            modifier = Modifier.fillMaxSize(),
        ) {
            val (icon, text, subText, indicatorDots, buttons) = createRefs()

            val fontInterRegular = FontFamily(
                Font(
                    R.font.inter_regular, FontWeight.Normal
                )
            )

            Image(
                modifier = Modifier.fillMaxWidth().
                fillMaxHeight(0.4f).
                constrainAs(icon) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                }.
                padding(horizontal = 16.dp, vertical = 25.dp)
                    .offset(y = 50.dp),
                painter = painterResource(id = R.drawable.onboarding_screen2),
                contentDescription = "OnBoarding Screen Icon"
            )

            Text(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom)
                    }
                    .padding(top = 50.dp, start = 16.dp, end = 16.dp),
                text = "Seamless Reading, Just the Way You Like",
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 32.sp,
                    fontFamily = fontInterRegular
                ),
                textAlign = TextAlign.Center
            )

            Text(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(subText) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(text.bottom)
                    }.offset(y = 25.dp)
                    .padding(horizontal = 16.dp),
                text = "Vertical scroll or page swipe - enjoy the way you like.",
                style = TextStyle(
                    color = Color(0XFFACACAC),
                    fontSize = 16.sp,
                    fontFamily = fontInterRegular
                ),
                textAlign = TextAlign.Center
            )

            Row (
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(indicatorDots) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(subText.bottom)
                    }.offset(y = 25.dp)
                    .padding(horizontal = 16.dp, vertical = 35.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box (
                    modifier = Modifier.size(8.dp)
                        .border(width = 1.dp,
                            color = Color.Transparent,
                            shape = RoundedCornerShape(16.dp),
                        )
                        .clip(shape = RoundedCornerShape(16.dp))
                        .background(color = Color.Gray),

                    )

                Spacer(Modifier.width(8.dp))

                Box (
                    modifier = Modifier.width(22.dp).height(8.dp)
                        .border(width = 1.dp,
                            color = Color.Transparent,
                            shape = RoundedCornerShape(16.dp),
                        )
                        .clip(shape = RoundedCornerShape(16.dp))
                        .background(color = Color.Red),
                )

                Spacer(Modifier.width(8.dp))

                Box (
                    modifier = Modifier.size(8.dp)
                        .border(width = 1.dp,
                            color = Color.Transparent,
                            shape = RoundedCornerShape(16.dp),
                        )
                        .clip(shape = RoundedCornerShape(16.dp))
                        .background(color = Color.Gray),

                    )
            }

            Row (
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(buttons) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                    }
                    .padding(vertical = 35.dp, horizontal = 16.dp)
            ) {
                val skipInteractionSource = remember { MutableInteractionSource() }

                Button(
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp)
                        .pressScale(skipInteractionSource),
                    onClick = {
                        navController.navigate(Screen.Welcome.route)
                    },
                    interactionSource = skipInteractionSource,
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Transparent
                    ),
                    border = BorderStroke(1.dp, Color.Gray),
                ) {
                    Text(
                        text = "Skip",
                        style = TextStyle(
                            color = Color(0XFFF2F2F2),
                            fontSize = 16.sp,
                            fontFamily = fontInterRegular
                        )
                    )
                }

                Spacer(Modifier.width(12.dp))

                val nextInteractionSource = remember { MutableInteractionSource() }

                Button(
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp)
                        .pressScale(nextInteractionSource),
                    onClick = {
                        navController.navigate(Screen.Onboarding4.route)
                    },
                    interactionSource = nextInteractionSource,
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color.Red
                    ),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            tint = Color(0XFFF2F2F2),
                            contentDescription = null
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Next",
                            style = TextStyle(
                                color = Color(0XFFF2F2F2),
                                fontSize = 16.sp,
                                fontFamily = fontInterRegular
                            )
                        )
                    }
                }
            }
        }
    }
}