package com.ominfo.comicflare.view.login_registration

import CustomCheckbox
import android.util.Log
import android.widget.ProgressBar
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.room.Room
import com.ominfo.comicflare.R
import com.ominfo.comicflare.db.AppDatabase
import com.ominfo.comicflare.db.AppDatabase.Companion.MIGRATION_1_2
import com.ominfo.comicflare.db.UserDao
import com.ominfo.comicflare.model.LoginResponse
import com.ominfo.comicflare.network.RetrofitClient
import com.ominfo.comicflare.network.UiState
import com.ominfo.comicflare.network.UserRepository
import com.ominfo.comicflare.view.routing.Screen
import com.ominfo.comicflare.view.util.IconCircularProgress
import com.ominfo.comicflare.view.util.pressScale
import com.ominfo.comicflare.viewmodel.LoginViewModel
import com.ominfo.comicflare.viewmodel.LoginViewModelFactory
import java.nio.file.WatchEvent

@Composable
//@Preview(showBackground = true)
fun SignInScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize()
        .background(color = Color.Black)
        .statusBarsPadding()
        .navigationBarsPadding()
        .padding(horizontal = 16.dp)
    ) {

        val api = RetrofitClient.create()

        val context = LocalContext.current

        val database = remember {
            Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "my_database"
            ).addMigrations(MIGRATION_1_2)
            .build()
        }

        val userDao = database.userDao()

        val repo = UserRepository(api, userDao)  // ✅ PASS BOTH ARGUMENTS


        val factory = remember { LoginViewModelFactory(repo) }

        val viewModel: LoginViewModel = viewModel(factory = factory)

        val state by viewModel.loginState.collectAsState() // remember import kotlinx.coroutines.flow.collectAsState

        when (state) {
            is UiState.Idle -> {
                // Show nothing or show login form here
            }

            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
//                    CircularProgressIndicator()

                    IconCircularProgress(
                        iconRes = R.drawable.logo_icon, // your app logo
                        progressColor = Color(0XFFFF3C4B),
                        size = 72.dp
                    )
                }
            }

            is UiState.Success -> {
                val resp = (state as UiState.Success<LoginResponse>).data
                Text(text = "Message: ${resp.message ?: "No message"}")
                Text(text = "UserId: ${resp.userId ?: "N/A"}")

                Log.d("SignInScreen", "DATA Message is ==> " + resp.message)
                Log.d("SignInScreen", "DATA UserId is ==> " + resp.userId)

                // Save only userId + code in Room
                LaunchedEffect(resp.userId) {
                    viewModel.saveUserToLocal(resp)

                    navController.navigate(Screen.Dashboard.route)
                }
            }

            is UiState.Error -> {
                val err = (state as UiState.Error).message
                Text(text = "Error: $err")
            }
        }



        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
           val (toolbar,
               text,
               subText,
               input,
               checkBox,
               button,
               forgotPassword,
               divider,
               signInOptions
           ) = createRefs()

            Row (modifier = Modifier.fillMaxWidth()
                .constrainAs(toolbar) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(parent.top, margin = 25.dp)
                }) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "Back Arrow Icon"
                )
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth().wrapContentHeight()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(toolbar.bottom, margin = 50.dp)
                    },
                horizontalArrangement = Arrangement.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Hello there \uD83D\uDC4B",
                    style = TextStyle(
                        color = Color(0XFFF2F2F2),
                        fontSize = 28.sp,
                        fontFamily = FontFamily(
                            Font(
                                R.font.inter_regular
                            )
                        )
                    )
                )
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth().wrapContentHeight()
                    .constrainAs(subText) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(text.bottom, margin = 35.dp)
                    },
                horizontalArrangement = Arrangement.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Please enter your email and password to sign in.",
                    style = TextStyle(
                        color = Color(0XFFACACAC),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(
                            Font(
                                R.font.inter_regular
                            )
                        )
                    )
                )
            }

            var email by rememberSaveable { mutableStateOf("") }

            var password by rememberSaveable { mutableStateOf("") }
            var acceptTerms by rememberSaveable { mutableStateOf(false) }

            // For password visibility toggle
            var passwordVisible by rememberSaveable { mutableStateOf(false) }

            val slimBorder = 0.7.dp

            Column(
                modifier = Modifier.fillMaxWidth()
                    .wrapContentHeight()
                    .constrainAs(input) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(subText.bottom, margin = 16.dp)
                    }
            ) {

                // remember must be called inside a @Composable
//                var email by remember { mutableStateOf("") }

                val slimBorder = 0.8.dp
                val interactionSource = remember { MutableInteractionSource() }

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(color = Color.White),
                    label = {
                        Text(
                            text = "Email",
                            color = Color.White
                        )
                    },
                    placeholder = {
                        Text(
                            text = "Enter Email",
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(25.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0xFFFF3C4B),
                        unfocusedBorderColor = Color.Gray,
                    )
                )


                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(color = Color.White),
                    label = {
                        Text(
                            text = "Password",
                            color = Color.White
                        )
                    },
                    placeholder = {
                        Text(
                            text = "Enter Password",
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Password Icon",
                            tint = Color(0xFFB8B8B8)
                        )
                    },
                    trailingIcon = {
                        IconButton(
                            modifier = Modifier.padding(end = 12.dp),
                            onClick = {
                            }
                        ) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.Visibility
                                else Icons.Default.VisibilityOff,
                                contentDescription = if (passwordVisible) "Hide password"
                                else "Show password",
                                tint = Color(0xFFB8B8B8)
                            )
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    shape = RoundedCornerShape(25.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0xFFFF3C4B),
                        unfocusedBorderColor = Color.Gray,
                    )
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(checkBox) {
                        start.linkTo(parent.start, margin = 16.dp)
                        end.linkTo(parent.end)
                        top.linkTo(input.bottom, margin = 25.dp)
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                var checked by remember { mutableStateOf(false) }

                CustomCheckbox(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    checkedBorderColor = Color.Red,
                    uncheckedBorderColor = Color.Gray,
                    borderWidth = 2.dp,
                    checkedFillColor = Color.Red.copy(alpha = 0.2f),
                    checkmarkColor = Color.White,
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Text(
                    text = "Remember me?",
                    style = TextStyle(
                        color = Color(0XFFACACAC),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(
                            Font(
                                R.font.inter_regular
                            )
                        )
                    )
                )
            }

            val interactionSource = remember { MutableInteractionSource() }
            Button(
                onClick = { viewModel.login(email, password)},
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(button) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(checkBox.bottom, margin = 35.dp)
                    }
                    .pressScale(interactionSource),
                interactionSource = interactionSource,
                enabled = true,
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFFFF3C4B),
                    contentColor = Color(0XFFF2F2F2)
                ),
                contentPadding = PaddingValues(12.dp),
            ) {
                Text(
                    text = "Sign In",
                    style = TextStyle(
                        color = Color(0XFFF2F2F2),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.inter_medium))
                    )
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(forgotPassword) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(button.bottom, margin = 16.dp)
                    }.clickable(
                        onClick = { navController.navigate(Screen.ForgotPassword1.route)}
                    ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Forgot Password?",
                    style = TextStyle(
                        color = Color(0XFFF2F2F2),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(
                            Font(R.font.inter_regular)
                        )
                    )
                )
            }

            Row (
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(divider) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(forgotPassword.bottom, margin = 35.dp)
                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box (
                    modifier = Modifier.weight(1f)
                        .height(1.dp)
                        .background(color = Color.Gray)
                )

                Spacer(
                    Modifier.width(7.dp)
                )

                Text (
                    text = "Or continue with",
                    style = TextStyle(
                        color = Color(0XFFF2F2F2),
                        fontSize = 16.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )

                Spacer(
                    Modifier.width(7.dp)
                )

                Box (
                    modifier = Modifier.weight(1f)
                        .height(1.dp)
                        .background(color = Color.Gray)
                )
            }

            Row (
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(signInOptions) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(divider.bottom, margin = 50.dp)
                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.google_icon),
                    contentDescription = "Google Icon"
                )

                Spacer(Modifier.width(12.dp))

                Image(
                    painter = painterResource(id = R.drawable.facebook_icon),
                    contentDescription = "Google Icon"
                )
            }
        }
    }
}