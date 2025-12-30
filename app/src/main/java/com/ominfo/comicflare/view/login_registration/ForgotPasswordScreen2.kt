package com.ominfo.comicflare.view.login_registration

import android.R.attr.start
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.util.pressScale
import kotlinx.coroutines.NonDisposableHandle.parent
import kotlinx.coroutines.delay
import kotlin.coroutines.CoroutineContext

@Composable
//@Preview(showBackground = true)
fun ForgotPasswordScreen2(
    navController : NavHostController
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            val (toolbar, text, input, resendCode, button) = createRefs()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .constrainAs(toolbar) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(parent.top, margin = 25.dp)
                    },
                verticalAlignment = Alignment.CenterVertically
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
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                )
            }

            // FIXED: Using Text instead of FlowRow for single line text
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .constrainAs(text) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(toolbar.bottom, margin = 55.dp)
                    },
                text = "Code has been sent to +91 ***** **9865",
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )

            // FIXED: Call OTPInputField with proper parameters
            OTPInputField(
                modifier = Modifier.constrainAs(input) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(text.bottom, margin = 40.dp)
                },
                onOtpChange = { otp ->
                    // Handle OTP change
                    println("OTP entered: $otp")
                }
            )

            Spacer(
                Modifier.height(25.dp)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(resendCode) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        top.linkTo(input.bottom, margin = 35.dp)
                    }
            ) {
                ResendCodeTimer(
                    totalTime = 16,
                    onTimerFinished = {
                        // Optional: enable "Resend Code" button
                    }
                )
            }

            val interaction = remember { MutableInteractionSource() }
            Button(
                modifier = Modifier.fillMaxWidth()
                    .constrainAs(button) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom, margin = 25.dp)
                    }
                    .pressScale(interaction),
                interactionSource = interaction,
                    onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0XFFFF3C4B),
                    contentColor = Color(0XFFF2F2F2)
                )
            ) {
                Text(
                    text = "Verify",
                    style = TextStyle(
                        fontFamily = FontFamily(Font(R.font.inter_medium)),
                        fontSize = 16.sp
                    )
                )
            }
        }
    }
}

@Composable
fun ResendCodeTimer(
    totalTime: Int = 16, // seconds
    onTimerFinished: () -> Unit = {}
) {
    var timeLeft by remember { mutableStateOf(totalTime) }

    LaunchedEffect(key1 = timeLeft) {
        if (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        } else {
            onTimerFinished()
        }
    }

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Resend code in",
            style = TextStyle(
                color = Color(0XFFF2F2F2),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            )
        )

        Spacer(Modifier.width(7.dp))

        Text(
            text = "${timeLeft}s",
            style = TextStyle(
                color = Color(0XFFFF3C4B),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            )
        )
    }
}


@Composable
fun OTPInputField(
    modifier: Modifier = Modifier,
    otpLength: Int = 4,
    onOtpChange: (String) -> Unit
) {
    var otpText by remember { mutableStateOf("") }
    val focusManagers = remember { List(otpLength) { FocusRequester() } }

    // FIXED: Using Row instead of FlowRow for horizontal arrangement
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(otpLength) { index ->
            val digit = otpText.getOrNull(index)?.toString() ?: ""

            BasicTextField(
                value = digit,
                onValueChange = { newChar ->
                    if (newChar.length <= 1) {
                        when {
                            // Handle digit input
                            newChar.isNotEmpty() && newChar.all { it.isDigit() } -> {
                                val newOtp = otpText.toMutableList()

                                if (index < newOtp.size) {
                                    newOtp[index] = newChar[0]
                                } else {
                                    newOtp.add(newChar[0])
                                }

                                otpText = newOtp.joinToString("")
                                onOtpChange(otpText)

                                // Move focus to next field if available
                                if (index < otpLength - 1 && newChar.isNotEmpty()) {
                                    focusManagers.getOrNull(index + 1)?.requestFocus()
                                }
                            }

                            // Handle backspace/empty input
                            newChar.isEmpty() -> {
                                val newOtp = otpText.toMutableList()

                                if (index < newOtp.size) {
                                    // Remove at current index
                                    newOtp.removeAt(index)
                                } else if (newOtp.isNotEmpty()) {
                                    // Remove last character
                                    newOtp.removeAt(newOtp.size - 1)
                                }

                                otpText = newOtp.joinToString("")
                                onOtpChange(otpText)

                                // Move focus to previous field
                                if (index > 0) {
                                    focusManagers.getOrNull(index - 1)?.requestFocus()
                                }
                            }
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f).fillMaxHeight(0.1f)
                    .padding(horizontal = 8.dp)
                    .focusRequester(focusManagers[index]),
                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                ),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                width = 1.dp,
                                color = if (digit.isNotEmpty()) Color.Red else Color.Gray,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .background(
                                color = Color.Transparent,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(vertical = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (digit.isEmpty()) {
                            Text(
                                text = "0",
                                color = Color.White.copy(alpha = 0.5f),
                                fontSize = 24.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                        innerTextField()
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = if (index == otpLength - 1) ImeAction.Done else ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = {
                        if (index < otpLength - 1) {
                            focusManagers.getOrNull(index + 1)?.requestFocus()
                        }
                    }
                ),
                maxLines = 1,
                singleLine = true
            )
        }
    }

    // Auto-focus first field
    LaunchedEffect(Unit) {
        delay(100)
        focusManagers.firstOrNull()?.requestFocus()
    }
}