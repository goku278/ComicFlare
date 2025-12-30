package com.ominfo.comicflare.view.home

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.ominfo.comicflare.R
import com.ominfo.comicflare.view.profile_language.ProfileAndLanguageActivity
import com.ominfo.comicflare.view.routing.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    rootNavController: NavHostController
) {
    /* ---------------- Bottom Sheet State ---------------- */
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    var showLogoutSheet by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        /* ================= MAIN CONTENT ================= */
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .navigationBarsPadding()
                .statusBarsPadding()
        ) {

            val view = LocalView.current

            SideEffect {
                val window = (view.context as Activity).window
                window.statusBarColor = android.graphics.Color.BLACK

                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = false // ❗ false = WHITE icons
                }
            }

            /* ================= TOP APP BAR ================= */
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
                        color = Color(0xFFF2F2F2),
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.inter_regular))
                    )
                },
                navigationIcon = {
                    Image(
                        modifier = Modifier.size(35.dp),
                        painter = painterResource(id = R.drawable.icon),
                        contentScale = ContentScale.Crop,
                        contentDescription = "Comic Flare Anime Icon"
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                )
            )

            /* ================= CONTENT ================= */
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 25.dp)
            ) {

                ProfileHeader()

                Spacer(Modifier.height(25.dp))

                Divider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.Gray)
                )

                Spacer(Modifier.height(25.dp))

                var paymentMethodIcon = painterResource(id = R.drawable.payment_method)
                val rightIcon: ImageVector = Icons.Default.KeyboardArrowRight
                val context = LocalContext.current

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {

                    CreateRowData2(
                        icon = paymentMethodIcon,
                        text = "Payment Method",
                        rightIcon = rightIcon,
                        rootNavController = rootNavController
                    )

                    Spacer(Modifier.height(25.dp))
                    Divider(Modifier.fillMaxWidth().border(1.dp, Color.Gray))
                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.edit_profile)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Edit Profile",
                        rightIcon = rightIcon
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.EditProfile.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.security)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Security",
                        rightIcon = rightIcon
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.Security.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.notification)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Notification",
                        rightIcon = rightIcon,
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.Notification.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.languages)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Languages",
                        rightIcon = rightIcon
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.Language.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.privacy_policy)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Privacy Policy",
                        rightIcon = rightIcon,
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.PrivacyScreen.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.help_icon)
                    CreateRowData(
                        icon = paymentMethodIcon,
                        text = "Help Center",
                        rightIcon = rightIcon,
                    ) {
                        val intent = Intent(context, ProfileAndLanguageActivity::class.java)
                        intent.putExtra("start_route", Screen.HelpCenter.route)
                        context.startActivity(intent)
                    }

                    Spacer(Modifier.height(25.dp))

                    paymentMethodIcon = painterResource(id = R.drawable.logout)
                    CreateRowData2(
                        icon = paymentMethodIcon,
                        text = "Logout",
                        rightIcon = rightIcon,
                        rootNavController = rootNavController
                    ) {
                        showLogoutSheet = true
                    }
                }
            }
        }

        /* ================= LOGOUT BOTTOM SHEET ================= */
        if (showLogoutSheet) {
            ModalBottomSheet(
                onDismissRequest = { showLogoutSheet = false },
                sheetState = sheetState,
                containerColor = Color(0xFF0E0E0E),
                dragHandle = null
            ) {
                LogoutBottomSheet(
                    onCancel = { showLogoutSheet = false },
                    onLogout = {
                        showLogoutSheet = false
                        // TODO: Logout logic
                    }
                )
            }
        }
    }
}

@Composable
fun ProfileHeader() {

    var showDialog by remember { mutableStateOf(false) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var cameraBitmap by remember { mutableStateOf<Bitmap?>(null) }

    /* ---------------- Gallery Launcher ---------------- */
    val galleryLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->
            imageUri = uri
            cameraBitmap = null
        }

    /* ---------------- Camera Launcher ---------------- */
    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicturePreview()
        ) { bitmap ->
            cameraBitmap = bitmap
            imageUri = null
        }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        /* ================= PROFILE IMAGE WRAPPER ================= */
        Box(
            modifier = Modifier
                .size(130.dp), // slightly bigger to allow overflow
            contentAlignment = Alignment.Center
        ) {

            /* ---------- CIRCULAR IMAGE ---------- */
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(1.dp, Color.Red, CircleShape)
                    .clickable { showDialog = true }
            ) {

                when {
                    imageUri != null -> {
                        AsyncImage(
                            model = imageUri,
                            contentDescription = "Profile Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    cameraBitmap != null -> {
                        Image(
                            bitmap = cameraBitmap!!.asImageBitmap(),
                            contentDescription = "Profile Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    else -> {
                        Image(
                            painter = painterResource(id = R.drawable.user),
                            contentDescription = "User Icon",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            /* ---------- EDIT ICON (NOT CLIPPED) ---------- */
            Image(
                painter = painterResource(id = R.drawable.filter_icon),
                contentDescription = "Edit Icon",
                modifier = Modifier
                    .size(36.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = (-4).dp, y = (-4).dp) // optional fine tuning
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        /* ================= USER INFO ================= */
        Column {
            Text(
                text = "Biswadeep Chakraborty",
                color = Color(0xFFF2F2F2),
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "chakrabortybiswadeep085@gmail.com",
                color = Color(0xFFF2F2F2),
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(R.font.inter_regular))
            )
        }
    }

    /* ================= PHOTO PICKER DIALOG ================= */
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(
                    text = "Select Photo",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "Upload photo from gallery",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showDialog = false
                                galleryLauncher.launch("image/*")
                            }
                            .padding(vertical = 12.dp)
                    )

                    Text(
                        text = "Capture photo",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showDialog = false
                                try {
                                    cameraLauncher.launch()
                                } catch (e : Exception) {}
                            }
                            .padding(vertical = 12.dp)
                    )
                }
            },
            confirmButton = {},
            dismissButton = {}
        )
    }
}

@Composable
fun CreateRowData(
    icon: Painter,
    text: String,
    rightIcon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier.size(25.dp),
                painter = icon,
                contentDescription = null
            )

            Spacer(Modifier.width(12.dp))

            Text(text = text, color = Color.White)
        }

        Icon(
            imageVector = rightIcon,
            tint = Color.White,
            contentDescription = null,
            modifier = Modifier.size(25.dp)
        )
    }
}

@Composable
fun CreateRowData2(
    icon: Painter,
    text: String,
    rightIcon: ImageVector,
    rootNavController: NavHostController,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                if (text == "Languages") {
                    rootNavController.navigate("language")
                } else if (text == "Security") {
                    rootNavController.navigate("security")
                }
            }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(25.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = text,
                style = TextStyle(
                    color = Color(0XFFF2F2F2),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.inter_regular))
                )
            )
        }

        Icon(
            imageVector = rightIcon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(25.dp)
        )
    }
}

@Composable
fun LogoutBottomSheet(
    onCancel: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Logout",
            color = Color.Red,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Are You Sure You Want to Logout?",
            color = Color.White,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = onCancel,
                shape = RoundedCornerShape(50)
            ) {
                Text("Cancel", color = Color.White)
            }

            Button(
                modifier = Modifier.weight(1f),
                onClick = onLogout,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF3C4B)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text("Logout", color = Color.White)
            }
        }
    }
}
