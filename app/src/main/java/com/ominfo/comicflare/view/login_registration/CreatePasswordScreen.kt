package com.ominfo.comicflare.view.login_registration

import CustomCheckbox
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R

@Composable
fun CreatePasswordScreen(navController : NavHostController) {
    // states for the two fields
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordVisible by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 25.dp, horizontal = 16.dp)
        ) {
            val (toolBar, icon, texts, inputs, checkBox, button) = createRefs()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(toolBar) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top)
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(25.dp),
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color(0XFFFFFFFF),
                    contentDescription = "Back Arrow Icon",
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "Create Password",
                    style = TextStyle(
                        color = Color(0XFFFEFEFE),
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.4f)
                    .constrainAs(icon) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(toolBar.bottom, margin = 35.dp)
                    },
                painter = painterResource(id = R.drawable.create_icon),
                contentDescription = "Create Password Icon",
                contentScale = ContentScale.Fit
            )

            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(texts) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(icon.bottom, margin = 35.dp)
                    },
                verticalArrangement = Arrangement.Center,
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text = "Create your new password",
                    style = TextStyle(
                        color = Color(0XFFE7E7E7),
                        fontFamily = FontFamily(Font(R.font.inter_regular)),
                        fontSize = 28.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }

            // -------------------------
            // inputs: Password + Confirm
            // -------------------------
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(inputs) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(texts.bottom, margin = 28.dp)
                    }
            ) {
                // Re-usable TextField colors that match the dark rounded box look
//                val textFieldColors = TextFieldDefaults.outlinedTextFieldColors(
//                    textColor = Color(0xFFE7E7E7),
//                    focusedBorderColor = Color.Transparent,
//                    unfocusedBorderColor = Color.Transparent,
//                    cursorColor = Color(0xFFE7E7E7),
//                    containerColor = Color(0xFF101010) // inner dark background
//                )

                val textFieldColors = TextFieldDefaults.colors(
                    focusedTextColor = Color(0xFFE7E7E7),
                    unfocusedTextColor = Color(0xFFE7E7E7),

                    focusedContainerColor = Color(0xFF101010),
                    unfocusedContainerColor = Color(0xFF101010),

                    cursorColor = Color(0xFFE7E7E7),

                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,

                    focusedLeadingIconColor = Color(0xFF9E9E9E),
                    unfocusedLeadingIconColor = Color(0xFF9E9E9E),

                    focusedTrailingIconColor = Color(0xFF9E9E9E),
                    unfocusedTrailingIconColor = Color(0xFF9E9E9E),

                    disabledContainerColor = Color(0xFF101010)
                )


                // Single field container to mimic rounded stroke around both fields
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 0.dp)
                ) {
                    Column {
                        // Password
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .padding(horizontal = 0.dp, vertical = 6.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(Color(0xFF101010)),
                            textStyle = TextStyle(
                                color = Color(0xFFE7E7E7),
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.inter_regular))
                            ),
                            singleLine = true,
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock, // replace with your lock resource or use Icons.Default.Lock
                                    contentDescription = "Lock Icon",
                                    modifier = Modifier.size(20.dp),
                                    tint = Color(0xFF9E9E9E)
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                        tint = Color(0xFF9E9E9E)
                                    )
                                }
                            },
                            placeholder = {
                                Text(
                                    text = "Password",
                                    style = TextStyle(color = Color(0xFF9E9E9E), fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.inter_regular)))
                                )
                            },
                            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
                            colors = textFieldColors,
                            shape = RoundedCornerShape(28.dp)
                        )

                        // Confirm Password
                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .padding(horizontal = 0.dp, vertical = 6.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(Color(0xFF101010)),
                            textStyle = TextStyle(
                                color = Color(0xFFE7E7E7),
                                fontSize = 16.sp,
                                fontFamily = FontFamily(Font(R.font.inter_regular))
                            ),
                            singleLine = true,
                            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Lock Icon",
                                    modifier = Modifier.size(20.dp),
                                    tint = Color(0xFF9E9E9E)
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                    Icon(
                                        imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password",
                                        tint = Color(0xFF9E9E9E)
                                    )
                                }
                            },
                            placeholder = {
                                Text(
                                    text = "Confirm Password",
                                    style = TextStyle(color = Color(0xFF9E9E9E), fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.inter_regular)))
                                )
                            },
                            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Password),
                            colors = textFieldColors,
                            shape = RoundedCornerShape(28.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().constrainAs(checkBox) {
                    start.linkTo(parent.start, margin = 16.dp)
                    end.linkTo(parent.end)
                    top.linkTo(inputs.bottom, margin = 16.dp)
                },
                horizontalArrangement = Arrangement.Start,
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
                    Modifier.width(12.dp)
                )

                Text(
                    text = "Remember me?",
                    style = TextStyle(
                        color = Color(0XFFACACAC),
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            // You already declared checkBox and button in createRefs — place them below if needed.
            // Example placeholder button anchored below the inputs:
            Button(
                onClick = { /* handle create password */ },
                modifier = Modifier
                    .constrainAs(button) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(checkBox.bottom, margin = 24.dp)
                    }
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFFFF3C4B),
                    contentColor = Color(0XFFF2F2F2)
                ),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text(text = "Continue", color = Color.White)
            }
        }
    }
}