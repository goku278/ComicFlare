package com.ominfo.comicflare.view.profile_language

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(
    onBackClick: () -> Unit
) {
    // State for switches
    var general by remember { mutableStateOf(true) }
    var newArrival by remember { mutableStateOf(true) }
    var newService by remember { mutableStateOf(false) }
    var newRelease by remember { mutableStateOf(false) }
    var appUpdates by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Notification",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )
        },
        containerColor = Color.Black
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {

            NotificationItem(
                title = "General Notification",
                checked = general,
                onCheckedChange = { general = it }
            )

            NotificationItem(
                title = "New Arrival",
                checked = newArrival,
                onCheckedChange = { newArrival = it }
            )

            NotificationItem(
                title = "New Service Available",
                checked = newService,
                onCheckedChange = { newService = it }
            )

            NotificationItem(
                title = "New Release Comic Book",
                checked = newRelease,
                onCheckedChange = { newRelease = it }
            )

            NotificationItem(
                title = "App Updates",
                checked = appUpdates,
                onCheckedChange = { appUpdates = it }
            )
        }
    }
}

@Composable
fun NotificationItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            color = Color(0xFFE0E0E0),
            fontSize = 14.sp
        )

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedTrackColor = Color(0xFFFF3C4B),
                checkedThumbColor = Color(0xFFF2F2F2),
                uncheckedTrackColor = Color(0xFFB6B6B6),
                uncheckedThumbColor = Color(0xFF414141)
            )
        )
    }
}
