@file:Suppress("DEPRECATION")

package com.example.kikifocus.ui.theme.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.canhub.cropper.CropImageContract
import com.canhub.cropper.CropImageContractOptions
import com.canhub.cropper.CropImageOptions
import com.example.kikifocus.MainViewModel
import com.example.kikifocus.ui.theme.*
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.components.KikiBackground
import com.example.kikifocus.ui.theme.components.PastelStatCard

@Composable
fun MainScreen(viewModel: MainViewModel, onLogout: () -> Unit) {

    //ESTADOS
    var selectedTab by remember { mutableIntStateOf(0) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    val isDark = isSystemInDarkTheme()
    val imageCropLauncher = rememberLauncherForActivityResult(CropImageContract()) { result ->
        if (result.isSuccessful) {
            result.uriContent?.let { uri ->
                viewModel.userAvatar = uri
            }
        }
    }
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = if (isDark) Color(0xFF1E1B4B) else Color.White
            ) {
                val items = listOf(
                    "Inicio" to Icons.Default.Home,
                    "Pomodoro" to Icons.Default.Timer,
                    "Estudio" to Icons.Outlined.Book,
                    "Perfil" to Icons.Default.Person
                )
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(item.second, contentDescription = item.first) },
                        label = { Text(item.first) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PurplePrimary,
                            selectedTextColor = PurplePrimary,
                            indicatorColor = Pink400.copy(alpha = 0.2f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        KikiBackground {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    //TARJETA USUARIO
                    GlassCard(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            //Avatar
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, PurpleLightBorder, CircleShape)
                                    .clickable {
                                        //Recorte
                                        val options = CropImageContractOptions(
                                            uri = null,
                                            cropImageOptions = CropImageOptions(
                                                imageSourceIncludeGallery = true,
                                                imageSourceIncludeCamera = true,
                                                fixAspectRatio = true,
                                                aspectRatioX = 1,
                                                aspectRatioY = 1
                                            )
                                        )
                                        imageCropLauncher.launch(options)
                                    }
                            ) {
                                AsyncImage(
                                    model = viewModel.userAvatar,
                                    contentDescription = "Avatar",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))

                            //Textos
                            Column {
                                Text(
                                    text = "¡Hola, ${viewModel.userName}!",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PurplePrimary
                                )
                                Text("¿Estudiamos?", fontSize = 14.sp, color = TextGray)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    //CERRAR SESIÓN
                    IconButton(
                        onClick = { showLogoutDialog = true },
                        modifier = Modifier
                            .size(48.dp)
                            .border(1.dp, PurpleLightBorder, CircleShape)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.5f))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Cerrar sesión",
                            tint = PurplePrimary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))

                //ESTADÍSTICAS
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    PastelStatCard("🔥", "7 días", "Racha", OrangePastel, OrangeIcon, Modifier.weight(1f))
                    PastelStatCard("🎯", "5/8", "Objetivos", GreenPastel, GreenIcon, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    PastelStatCard("🧠", "125m", "Enfoque", BluePastel, BlueIcon, Modifier.weight(1f))
                    PastelStatCard("⭐", "1,250", "Puntos", PurplePastel, PurpleIcon, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
            //CONFIRMACIÓN
            if (showLogoutDialog) {
                AlertDialog(
                    onDismissRequest = { showLogoutDialog = false },
                    title = { Text(text = "¿Cerrar sesión?") },
                    text = { Text("¿Estás segura de que quieres salir de KikiFocus?") },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                showLogoutDialog = false
                                onLogout()
                            }
                        ) {
                            Text("Sí, salir")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showLogoutDialog = false }) {
                            Text("Cancelar")
                        }
                    }
                )
            }
        }
    }
}