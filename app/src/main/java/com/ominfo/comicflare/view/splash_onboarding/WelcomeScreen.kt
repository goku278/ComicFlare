package com.ominfo.comicflare.view.splash_onboarding

import android.widget.Space
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.VerticalAlign
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.routing.Screen

@Composable
//@Preview(showBackground = true)
fun WelcomeScreen(navController: NavHostController) {

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0XFF121212))
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(scrollState)       // ✅ vertical scroll
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()                // ✅ let height wrap to content
                .padding(horizontal = 16.dp, vertical = 25.dp)
        ) {
            val (toolbar, icon, text, signInOptions, divider, signInButton, signUp) = createRefs()

            val fontRegular = FontFamily(
                Font(R.font.inter_regular, FontWeight.Normal)
            )
            val fontMedium = FontFamily(
                Font(R.font.inter_medium, FontWeight.Normal)
            )

            // Top toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(toolbar) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top)
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "Back Arrow"
                    // .clickable { navController.popBackStack() } // when needed
                )
            }

            // Big illustration
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.4f)
                    .constrainAs(icon) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(toolbar.bottom)
                    }
                    .offset(y = 50.dp),
                painter = painterResource(id = R.drawable.welcome_icon),
                contentDescription = "Welcome Icon"
            )

            // Title
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom)
                    }
                    .offset(y = 70.dp),
                text = "Let’s you in",
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 32.sp,
                    fontFamily = fontRegular
                ),
                textAlign = TextAlign.Center
            )

            // Social sign-in buttons
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(signInOptions) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(text.bottom)
                    }
                    .offset(y = 90.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { /* TODO */ },
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color(0XFF0D0D0D)
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            modifier = Modifier.size(25.dp),
                            painter = painterResource(id = R.drawable.google_icon),
                            contentDescription = "Google Icon",
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Sign in with Google",
                            style = TextStyle(
                                color = Color(0XFFF2F2F2),
                                fontSize = 16.sp,
                                fontFamily = fontMedium
                            )
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { /* TODO */ },
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,
                        containerColor = Color(0XFF0D0D0D)
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            modifier = Modifier.size(25.dp),
                            painter = painterResource(id = R.drawable.facebook_icon),
                            contentDescription = "Facebook Icon",
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Sign in with Facebook",
                            style = TextStyle(
                                color = Color(0XFFF2F2F2),
                                fontSize = 16.sp,
                                fontFamily = fontMedium
                            )
                        )
                    }
                }
            }

            // OR divider
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(divider) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(signInOptions.bottom, margin = 100.dp)
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(color = Color.Gray)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "OR",
                    style = TextStyle(
                        color = Color(0XFFFFFFFF)
                    )
                )

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(color = Color.Gray)
                )
            }

            // Main sign-in button
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(signInButton) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(divider.bottom, margin = 40.dp)
                    }
                ,
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color(0XFFF2F2F2),
                    containerColor = Color(0XFFFF3C4B)
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().clickable(
                        onClick = { navController.navigate(Screen.Login.route)}
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        modifier = Modifier.size(25.dp),
                        imageVector = Icons.Default.ArrowForward,
                        tint = Color.White,
                        contentDescription = "SignIn Icon"
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "Sign in with password",
                        style = TextStyle(
                            color = Color(0XFFF2F2F2),
                            fontSize = 16.sp,
                            fontFamily = fontMedium
                        )
                    )
                }
            }

            // 👇 Bottom "Don't have an account?" row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(signUp) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(signInButton.bottom, margin = 40.dp) // ✅ below button, not parent.bottom
                    }.clickable(
                        onClick = { navController.navigate(Screen.Register.route) }
                    ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don’t have an account?",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontSize = 16.sp,
                        fontFamily = fontRegular
                    )
                )
                Spacer(Modifier.width(7.dp))
                Text(
                    text = "Sign up",
                    style = TextStyle(
                        color = Color(0XFFFF3C4B),
                        fontSize = 16.sp,
                        fontFamily = fontRegular
                    )
                )
            }
        }
    }
}