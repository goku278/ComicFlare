package com.ominfo.comicflare.view.util

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun IconCircularProgress(
    modifier: Modifier = Modifier,
    iconRes: Int,
    progressColor: Color = Color(0XFFFF3C4B),
    strokeWidth: Dp = 4.dp,
    size: Dp = 64.dp
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator(
            color = progressColor,
            strokeWidth = strokeWidth,
            modifier = Modifier.fillMaxSize()
        )

        Image(
            painter = painterResource(id = iconRes),
            contentDescription = "App Icon",
            modifier = Modifier
                .size(size * 0.45f)
                .clip(CircleShape)
        )
    }
}
