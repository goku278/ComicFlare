package com.ominfo.comicflare.view.profile_language

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ominfo.comicflare.R
import com.ominfo.comicflare.model.FaqItem
import com.ominfo.comicflare.viewmodel.ComicsFaqViewModel
import com.ominfo.comicflare.viewmodel.ComicsViewModelFactory
import com.ominfo.comicflare.viewmodel.SearchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//@Preview
fun HelpCenter(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
            .navigationBarsPadding()
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {

        val comicsFaqViewModel: ComicsFaqViewModel = viewModel(
            factory = ComicsViewModelFactory()
        )

        var searchText by remember { mutableStateOf("Hun") }

        val comicsFaq by comicsFaqViewModel.comicsFaq.collectAsState()

        val loading by comicsFaqViewModel.loading.collectAsState()

        TopAppBar(
            windowInsets = WindowInsets(0, 0, 0, 0), // keeps it visually higher like Row
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        tint = Color.White,
                        contentDescription = "Comic Icon",
                        modifier = Modifier.size(35.dp).clickable(
                            onClick = onBackClick
                        )
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Help Center",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular)),
                        color = Color(0xFFF2F2F2)
                    )
                }
            },
            actions = {

            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black
            )
        )

        Spacer(Modifier.height(35.dp))

        var box1Touched by remember { mutableStateOf(false) }

        var box2Touched by remember { mutableStateOf(false) }

        val box1Color by animateColorAsState(
            targetValue = if (box1Touched) Color.Red else Color.Gray
        )

        val box2Color by animateColorAsState(
            targetValue = if (box2Touched) Color.Red else Color.Gray
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ---------- FAQ ----------
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    modifier = Modifier.clickable(
                        onClick = {
                            box1Touched = true
                            box2Touched = false
                        }
                    ),
                    text = "FAQ",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular)),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth() // 👈 visible width
                        .height(2.dp)
                        .background(
                            if (box1Touched) Color.Red else Color.Gray
                        )
                        .clickable {
                            box1Touched = true
                            box2Touched = false
                        }
                )
            }

            // ---------- Contact Us ----------
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    modifier = Modifier.clickable(
                        onClick = {
                            box2Touched = true
                            box1Touched = false
                        }
                    ),
                    text = "Contact Us",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular)),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(
                            if (box2Touched) Color.Red else Color.Gray
                        )
                        .clickable {
                            box2Touched = true
                            box1Touched = false
                        }
                )
            }
        }



        if (box1Touched) {
//            call FAQ Api
            LaunchedEffect (Unit) {
                comicsFaqViewModel.fetchComicsFaq()
            }

            if (!comicsFaq.isNullOrEmpty()) {
                Spacer(Modifier.height(25.dp))
                // Display the FAQ contents
                DisplayFaqContent(comicsFaq)
            }
        }
        else if (box2Touched) {
            // Display contact us...
            DisplayContactUs()
        }
    }
}

@Composable
fun DisplayContactUs() {
    Spacer(Modifier.height(25.dp))
    showData("Customer Service", R.drawable.customer_icon)
    Spacer(Modifier.height(25.dp))
    showData("Whatapp", R.drawable.whatsapp_icon)
    Spacer(Modifier.height(25.dp))
    showData("Website", R.drawable.website_icon)
    Spacer(Modifier.height(25.dp))
    showData("Facebook", R.drawable.facebook_icon)
    Spacer(Modifier.height(25.dp))
    showData("Instagram", R.drawable.instagram_icon)
    Spacer(Modifier.height(25.dp))
}

@Composable
fun showData(customerService : String, customerIcon : Int) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            modifier = Modifier.size(25.dp),
            painter = painterResource(id = customerIcon),
            contentScale = ContentScale.Crop,
            contentDescription = "Customer Icon"
        )

        Text(
            text = "$customerService",
            style = TextStyle(
                color = Color(0XFFFFFFFF),
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            )
        )


    }
}

@Composable
fun DisplayFaqContent(
    faqItems: List<FaqItem>
) {
    Column(
        modifier = Modifier.fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        faqItems.forEach { faq ->
            FaqCard(faq)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun FaqCard(
    faq: FaqItem
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Gray,
                shape = RoundedCornerShape(15.dp)
            )
            .clip(RoundedCornerShape(15.dp))
            .clickable { expanded = !expanded }
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question.orEmpty(),
                    color = Color.White,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (expanded)
                        Icons.Default.KeyboardArrowUp
                    else
                        Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.White
                )
            }

            if (expanded) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = faq.answer.orEmpty(),
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
            }
        }
    }
}
