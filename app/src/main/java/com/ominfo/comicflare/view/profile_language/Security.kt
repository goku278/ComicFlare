package com.ominfo.comicflare.view.profile_language

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ominfo.comicflare.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
//@Preview(showBackground = true)
fun SecurityScreen(
    onBackClick: () -> Unit,
) {

    // ✅ State should live here
    var isDarkMode by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Security",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onBackClick() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color.Black
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(paddingValues) // ✅ IMPORTANT
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Top
        ) {

            DisplaySwitch(
                data = "Remember Me",
                isChecked = true,
                onCheckedChange = {
                    isDarkMode = it
                    Log.d("Security", "$isDarkMode")
                }
            )

            Spacer(Modifier.height(25.dp))

            DisplaySwitch(
                data = "Biometric ID",
                isChecked = isDarkMode,
                onCheckedChange = {
                    isDarkMode = it
                    Log.d("Security", "$isDarkMode")
                }
            )

            Spacer(Modifier.height(25.dp))

            DisplaySwitch(
                data = "face ID",
                isChecked = isDarkMode,
                onCheckedChange = {
                    isDarkMode = it
                    Log.d("Security", "$isDarkMode")
                }
            )

            Spacer(Modifier.height(25.dp))


        }
    }
}


@Composable
fun CustomColoredSwitch(
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Switch(
        checked = isChecked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            checkedTrackColor = Color(0xFFFF3C4B),
            checkedThumbColor = Color(0xFFF2F2F2),
            uncheckedTrackColor = Color(0xFFB6B6B6),
            uncheckedThumbColor = Color(0xFF414141)
        )
    )
}


@Composable
fun DisplaySwitch(
    data: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = data,
            style = TextStyle(
                color = Color(0xFFF2F2F2),
                fontFamily = FontFamily(Font(R.font.inter_regular)),
                fontSize = 16.sp
            )
        )

        CustomColoredSwitch(
            isChecked = isChecked,
            onCheckedChange = onCheckedChange
        )
    }
}



