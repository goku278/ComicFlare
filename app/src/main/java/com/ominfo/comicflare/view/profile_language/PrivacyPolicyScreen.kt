package com.ominfo.comicflare.view.profile_language

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.format.TextStyle


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Privacy Policy",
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
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {

            Text(
                text = "Effective Date: January 1, 2025",
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "At ComicFlare, your privacy is important to us. We collect minimal information necessary to improve your reading experience and personalize your library.",
                style = BODY_TEXT_STYLE
            )

            Spacer(Modifier.height(24.dp))

            SectionTitle("What We Collect")

            BulletPoint("Email address (for account access)")
            BulletPoint("Reading history (to sync across devices)")
            BulletPoint("Downloads and bookmarks (for offline access)")

            Spacer(Modifier.height(20.dp))

            SectionTitle("How We Use It")

            BulletPoint("To personalize your experience")
            BulletPoint("To send updates and new release notifications (if opted in)")
            BulletPoint("To improve app features")

            Spacer(Modifier.height(20.dp))

            SectionTitle("Device Permissions")

            BulletPoint("Storage – to save thumbnail previews or app settings locally")
            BulletPoint("Notifications – to alert you about upcoming anime or app updates")

            Spacer(Modifier.height(20.dp))

            Text(
                text = "We do not sell or share your data with third parties. All data is securely stored and used solely for app functionality and improvement.",
                style = BODY_TEXT_STYLE
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun BulletPoint(text: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = text,
            style = BODY_TEXT_STYLE
        )
    }
}

private val BODY_TEXT_STYLE = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    androidx.compose.ui.text.TextStyle(
        color = Color(0xFFE0E0E0),
        fontSize = 13.sp,
        lineHeight = 18.sp
    )
} else {
    androidx.compose.ui.text.TextStyle(
        color = Color(0xFFE0E0E0),
        fontSize = 13.sp,
        lineHeight = 18.sp
    )
}


@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = Color.White,
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold
    )
    Spacer(Modifier.height(8.dp))
}

