package com.ominfo.comicflare.view.login_registration

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.SendToMobile
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.ominfo.comicflare.R

import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.lint.kotlin.metadata.Visibility
import androidx.navigation.NavHostController


@Composable
fun Registration(navController : NavHostController) {
    // State variables for form fields
    var email by rememberSaveable { mutableStateOf("") }
    var username by rememberSaveable { mutableStateOf("") }
    var mobileNo by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var acceptTerms by rememberSaveable { mutableStateOf(false) }

    // For password visibility toggle
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    // Font family - in a real app, load this from resources
    val fontFamily = FontFamily.Default // Replace with your actual font

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState()) // Add scroll for small screens
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 35.dp, horizontal = 16.dp)
        ) {
            val (
                toolbar,
                text,
                subText,
                userInput,
                checkBox,
                signUpButton,
                signInRequest
            ) = createRefs()

            // Toolbar with clickable back button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(toolbar) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top)
                    }
            ) {
                IconButton(
                    onClick = { /* Handle back navigation */ },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(25.dp),
                        imageVector = Icons.Default.ArrowBack,
                        tint = Color.White,
                        contentDescription = "Back Arrow Icon"
                    )
                }
            }

            // Title
            Text(
                text = "Create your account \uD83D\uDC64",
                modifier = Modifier.fillMaxWidth().constrainAs(text) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(toolbar.bottom, margin = 50.dp)
                },
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 28.sp,
                    fontFamily = fontFamily
                ),
                textAlign = TextAlign.Start
            )

            // Subtitle
            Text(
                text = "Enter your email, username and password. If you forget it, then you have to forget your password.",
                modifier = Modifier.constrainAs(subText) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(text.bottom, margin = 25.dp)
                },
                style = TextStyle(
                    color = Color(0XFFACACAC),
                    fontSize = 16.sp,
                    fontFamily = fontFamily
                )
            )

            // Form fields
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(userInput) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(subText.bottom, margin = 24.dp)
                    }
            ) {
                // Email field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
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
                            text = "Enter Email Address",
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email Icon",
                            tint = Color(0xFFB8B8B8)
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(25.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0XFFFFFFFF),
                        unfocusedTextColor = Color(0XFFFFFFFF),
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0XFFFF3C4B),
                        unfocusedBorderColor = Color.Gray
                    ),
                )

                // Username field
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(color = Color.White),
                    label = {
                        Text(
                            text = "Username",
                            color = Color.White
                        )
                    },
                    placeholder = {
                        Text(
                            text = "Enter Username",
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_person), // Add your own icon
                            contentDescription = "Username Icon",
                            tint = Color(0xFFB8B8B8)
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(25.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0XFFFFFFFF),
                        unfocusedTextColor = Color(0XFFFFFFFF),
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0XFFFF3C4B),
                        unfocusedBorderColor = Color.Gray
                    ),
                )

                // Password field
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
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
                        IconButton(modifier = Modifier.padding(end = 12.dp),
                            onClick = {
                                passwordVisible = !passwordVisible
                            }) {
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
                        focusedTextColor = Color(0XFFFFFFFF),
                        unfocusedTextColor = Color(0XFFFFFFFF),
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0XFFFF3C4B),
                        unfocusedBorderColor = Color.Gray
                    ),
                )

                Spacer(
                    Modifier.height(16.dp)
                )

                // Mobile Number field

                OutlinedTextField(
                    value = mobileNo,
                    onValueChange = { mobileNo = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(color = Color.White),
                    label = {
                        Text(
                            text = "Mobile No",
                            color = Color.White
                        )
                    },
                    placeholder = {
                        Text(
                            text = "Enter Mobile No.",
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.SendToMobile, // Add your own icon
                            contentDescription = "Mobile No. Icon",
                            tint = Color(0xFFB8B8B8)
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(25.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0XFFFFFFFF),
                        unfocusedTextColor = Color(0XFFFFFFFF),
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedBorderColor = Color(0XFFFF3C4B),
                        unfocusedBorderColor = Color.Gray
                    ),
                )
            }

            // Terms checkbox
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .constrainAs(checkBox) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(userInput.bottom, margin = 16.dp)
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = acceptTerms,
                    onCheckedChange = { acceptTerms = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.White,
                        uncheckedColor = Color.Gray,
                        checkmarkColor = Color.Black
                    )
                )
                Text(
                    text = "I agree to the Terms & Conditions",
                    modifier = Modifier.padding(start = 8.dp),
                    color = Color.White,
                    fontFamily = fontFamily
                )
            }

            // Sign Up Button
            Button(
                onClick = { /* Handle registration */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(top = 24.dp)
                    .constrainAs(signUpButton) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(checkBox.bottom, margin = 16.dp)
                    },
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFFFF3C4B),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 18.sp,
                    fontFamily = fontFamily
                )
            }

            // Sign In prompt
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .constrainAs(signInRequest) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(signUpButton.bottom, margin = 16.dp)
                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account?",
                    color = Color.Gray,
                    fontFamily = fontFamily
                )
                TextButton(onClick = { /* Navigate to sign in */ }) {
                    Text(
                        text = "Sign In",
                        color = Color(0XFFFF3C4B),
                        fontFamily = fontFamily,
                        fontWeight = FontWeight.Bold,
                        style = TextStyle(
                            color = Color(0XFFFF3C4B),
                            fontSize = 16.sp,
                            fontFamily = FontFamily(
                                Font(
                                    R.font.inter_regular
                                )
                            )
                        )
                    )
                }
            }
        }
    }
}