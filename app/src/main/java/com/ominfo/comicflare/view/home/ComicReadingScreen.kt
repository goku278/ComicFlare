package com.ominfo.comicflare.view.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Brightness6
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComicReaderScreen(
    navController: NavHostController
) {

    /*---------------------------------------------
    List of comic page image URLs
    ----------------------------------------------*/
    val comicPages = remember {
        listOf(
            "https://static.dc.com/2025-12/SM_SPDRMN_Cv1_00111_R1.jpg",
            "https://static.dc.com/2025-12/SM_SPDRMN_Cv1_00111_R1.jpg",
            "https://static.dc.com/2025-12/SM_SPDRMN_Cv1_00111_R1.jpg",
            "https://static.dc.com/2025-12/SM_SPDRMN_Cv1_00111_R1.jpg"
            // Assume total = 240
        )
    }

    val listState = rememberLazyListState()

    /*---------------------------------------------
    Calculate current page from scroll
    derivedStateOf avoids recomputation
    ----------------------------------------------*/
    val currentPage by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex + 1
        }
    }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            ComicReaderTopBar(
                title = "Chainsaw Man",
                onBackClick = { navController.popBackStack() }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Black)
        ) {

            /*---------------------------------------------
            SCROLLABLE COMIC PAGES
            ----------------------------------------------*/
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                itemsIndexed(comicPages) { _, imageUrl ->

                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "Comic Page",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .border(width = 1.dp,
                                color = Color.Transparent,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clip(shape = RoundedCornerShape(16.dp))
                    )
                }
            }

            /*---------------------------------------------
            PAGE INDICATOR BOTTOM SHEET
            ----------------------------------------------*/
            PageIndicatorBottomSheet(
                currentPage = currentPage,
                totalPages = 240,
                modifier = Modifier.align(Alignment.BottomCenter)
            )

            /*---------------------------------------------
            FLOATING ACTION BUTTONS
            ----------------------------------------------*/
            ReaderFloatingButtons(
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }
    }
}

@Composable
fun PageIndicatorBottomSheet(
    currentPage: Int,
    totalPages: Int,
    modifier: Modifier = Modifier
) {

    /*---------------------------------------------
    WHY Surface?
    - Elevation
    - Rounded shape
    - Bottom-sheet look
    ----------------------------------------------*/
    Surface(
        modifier = modifier
            .padding(bottom = 16.dp),
        color = Color.Black.copy(alpha = 0.85f),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 4.dp
    ) {
        Text(
            text = "Page ${currentPage.toString().padStart(2, '0')} of $totalPages",
            color = Color.White,
            fontSize = 12.sp,
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
        )
    }
}

@Composable
fun ReaderFloatingButtons(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        ReaderActionButton(
            icon = Icons.Default.Brightness6,
            description = "Brightness"
        )

        ReaderActionButton(
            icon = Icons.Default.Refresh,
            description = "Rotate"
        )
    }
}

@Composable
fun ReaderActionButton(
    icon: ImageVector,
    description: String
) {
    Surface(
        shape = CircleShape,
        color = Color.White,
        modifier = Modifier.size(42.dp)
    ) {
        IconButton(onClick = { }) {
            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = Color.Black
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComicReaderTopBar(
    title: String,
    onBackClick: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Settings, null, tint = Color.White)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.Share, null, tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Black
        )
    )
}

