package com.ominfo.comicflare.view.login_registration

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.routing.Screen
import com.ominfo.comicflare.view.util.pressScale

@Composable
//@Preview(showBackground = true)
fun ForgotPasswordScreen1(navController : NavHostController) {

//    navController : NavHostController

    val activity = LocalActivity.current ?: return

    SideEffect {
        // Status bar background = black
        activity.window.statusBarColor = Color.Black.toArgb()

        // Status bar icons = white
        WindowCompat.getInsetsController(activity.window, activity.window.decorView)
            ?.isAppearanceLightStatusBars = false

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState()),

    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 25.dp)
        ) {
            val (toolbar, icon, text, options, button) = createRefs()

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(toolbar) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top)
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "Back Arrow Icon"
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "Forgot Password",
                    style = TextStyle(
                        color = Color(0XFFF2F2F2),
                        fontSize = 22.sp,
                        fontFamily = FontFamily(
                            Font(R.font.inter_regular)
                        )
                    )
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .constrainAs(icon) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(toolbar.bottom, margin = 35.dp)
                    },
            ) {
                Image(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.4f),
                    painter = painterResource(id = R.drawable.welcome_icon),
                    contentDescription = "Welcome Icon"
                )
            }

            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom)
                    },
                horizontalArrangement = Arrangement.Start,
                verticalArrangement = Arrangement.Center

            ) {
                Text(
                    text = "Select which contact detail should we use to reset your password.",
                    style = TextStyle(
                        color = Color(0XFFFFFFFF),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(
                            Font(
                                R.font.inter_regular
                            )
                        )
                    )
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .constrainAs(options) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(text.bottom, margin = 25.dp)
                    }
            ) {
                var isTouched by remember { mutableStateOf(false) }

                val edgeColor by animateColorAsState(
                    targetValue = if (isTouched) Color.Red else Color.Gray,
                    label = "Edge color Animation"
                )

                // First Box
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .border(width = 1.dp, color = edgeColor, shape = RoundedCornerShape(16.dp))
                        .clip(shape = RoundedCornerShape(16.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = { isTouched = !isTouched }
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Image(
//                            modifier = Modifier.size(24.dp),
                            painter = painterResource(id = R.drawable.sms_icon),
                            contentDescription = "SMS ICON",
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(
                            modifier = Modifier.wrapContentSize()
                        ) {
                            Text(
                                text = "Via Sms",
                                style = TextStyle(
                                    color = Color(0XFFF2F2F2),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.inter_regular))
                                )
                            )

                            Spacer(
                                Modifier.height(12.dp)
                            )

                            Text(
                                text = "+91 ***** **9865",
                                style = TextStyle(
                                    color = Color(0XFFF2F2F2),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.inter_regular))
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))  // Changed from width() to height()

                var isTouched2 by remember { mutableStateOf(false) }

                val edgeColor2 by animateColorAsState(
                    targetValue = if (isTouched2) Color.Red else Color.Gray,
                    label = "Edge color Animation"
                )

                // Second Box
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .border(width = 1.dp, color = edgeColor2, shape = RoundedCornerShape(16.dp))
                        .clip(shape = RoundedCornerShape(16.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            onClick = { isTouched2 = !isTouched2 }
                        )
                        .background(color = Color(0XFF000000))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.email_icon),
                            contentDescription = "SMS ICON",
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(
                            modifier = Modifier.wrapContentSize()
                        ) {
                            Text(
                                text = "Via Email",
                                style = TextStyle(
                                    color = Color(0XFFF2F2F2),
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.inter_regular))
                                )
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = "tr*********te@gmail.com",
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

            val interactionSource = remember { MutableInteractionSource() }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(button) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(options.bottom, margin = 25.dp)
                    }
                    .pressScale(interactionSource),
                interactionSource = interactionSource,
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFFFF3C4B),
                    contentColor = Color(0XFFF2F2F2)
                ),
                onClick = {
                    navController.navigate(Screen.ForgotPassword2.route)
                }
            ) {
                Text(
                    text = "Continue",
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