@file:Suppress("DEPRECATION")

package com.example.kikifocus.ui.theme.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.kikifocus.MainViewModel
import com.example.kikifocus.ui.theme.BlueIcon
import com.example.kikifocus.ui.theme.BluePastel
import com.example.kikifocus.ui.theme.GlassWhite
import com.example.kikifocus.ui.theme.GreenIcon
import com.example.kikifocus.ui.theme.GreenPastel
import com.example.kikifocus.ui.theme.OrangeIcon
import com.example.kikifocus.ui.theme.OrangePastel
import com.example.kikifocus.ui.theme.Pink400
import com.example.kikifocus.ui.theme.PurpleIcon
import com.example.kikifocus.ui.theme.PurpleLightBorder
import com.example.kikifocus.ui.theme.PurplePastel
import com.example.kikifocus.ui.theme.PurplePrimary
import com.example.kikifocus.ui.theme.TextGray
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.components.KikiBackground
import com.example.kikifocus.ui.theme.components.PastelStatCard
import com.example.kikifocus.utils.AppViewModel
import java.util.Calendar


val ColorBlack = Color(0xFF1F1F1F)

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    appViewModel: AppViewModel,
    onLogout: () -> Unit,
    onAvatarClick: () -> Unit
) {
    // Estado para saber qué pestaña está activa (0 = Inicio, 1 = Pomodoro)
    var selectedTab by remember { mutableIntStateOf(0) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    val isDark = appViewModel.isDarkTheme

    Scaffold(
        bottomBar = {
            KikiBottomNavigationBar(
                selectedTab = selectedTab,
                // AQUÍ ESTÁ LA MAGIA: Actualizamos la variable cuando tocan un ícono
                onTabSelected = { index -> selectedTab = index },
                isDarkTheme = isDark
            )
        }
    ) { padding ->
        // El fondo siempre está presente
        KikiBackground(isDarkTheme = isDark) {
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {

                // INTERRUPTOR DE PANTALLAS
                when (selectedTab) {
                    0 -> {
                        HomeContent(
                            viewModel = viewModel,
                            appViewModel = appViewModel,
                            isDark = isDark,
                            onAvatarClick = onAvatarClick,
                            onLogoutRequest = { showLogoutDialog = true }
                        )
                    }
                    1 -> {
                        PomodoroScreen()
                    }
                    2 -> {
                        // AQUÍ CONECTAMOS TU NUEVA PANTALLA
                        EstudioScreen(appViewModel = appViewModel)
                    }
                    3 -> {
                        // Placeholder para Perfil
                        PerfilScreen(appViewModel = appViewModel,viewModel = viewModel,onAvatarClick = onAvatarClick)


                    }
                }
            }

            // Diálogo de Logout (funciona en cualquier pestaña)
            if (showLogoutDialog) {
                LogoutDialog(
                    onDismiss = { showLogoutDialog = false },
                    onConfirm = {
                        showLogoutDialog = false
                        onLogout()
                    }
                )
            }
        }
    }
}

// --- HE MOVIDO TODO EL CONTENIDO DEL HOME AQUÍ PARA ORDENAR ---
@Composable
fun HomeContent(
    viewModel: MainViewModel,
    appViewModel: AppViewModel,
    isDark: Boolean,
    onAvatarClick: () -> Unit,
    onLogoutRequest: () -> Unit
) {
    // Configuración de colores
    val mainTextColor = if (isDark) Color.White else ColorBlack
    val glassCardColor = if (isDark) Color(0xFF1E1B4B).copy(alpha = 0.6f) else GlassWhite
    val fireBg = if (isDark) Color(0xFF431407) else OrangePastel
    val targetBg = if (isDark) Color(0xFF064E3B) else GreenPastel
    val brainBg = if (isDark) Color(0xFF172554) else BluePastel
    val starBg = if (isDark) Color(0xFF4C1D95) else PurplePastel
    val statTextColor = if (isDark) Color.White else Color.Black

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // El scroll solo aplica al Home
            .padding(24.dp)
    ) {
        // TÍTULO
        Column(modifier = Modifier.padding(bottom = 20.dp)) {
            Text("Kiki Focus", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = PurplePrimary)
            Text("Tu compañero de estudio", fontSize = 16.sp, color = if (isDark) Color.LightGray else TextGray)
        }

        // TARJETA DE PERFIL
        UserProfileCard(
            viewModel = viewModel,
            appViewModel = appViewModel,
            cardColor = glassCardColor,
            textColor = mainTextColor,
            onEditAvatarClick = onAvatarClick,
            onToggleThemeClick = { appViewModel.toggleTheme() },
            onLogoutClick = onLogoutRequest
        )

        Spacer(modifier = Modifier.height(28.dp))

        // PROGRESO SEMANAL
        Text("Progreso Semanal", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = mainTextColor, modifier = Modifier.padding(bottom = 16.dp))
        WeeklyProgressSection(isDarkTheme = isDark, cardColor = glassCardColor)

        Spacer(modifier = Modifier.height(28.dp))

        // ESTADÍSTICAS
        Text("Tus Estadísticas", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = mainTextColor, modifier = Modifier.padding(bottom = 16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            PastelStatCard("🔥", "7 días", "Racha", fireBg, OrangeIcon, Modifier.weight(1f), textColor = statTextColor)
            PastelStatCard("🎯", "5/8", "Objetivos", targetBg, GreenIcon, Modifier.weight(1f), textColor = statTextColor)
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            PastelStatCard("🧠", "125m", "Enfoque", brainBg, BlueIcon, Modifier.weight(1f), textColor = statTextColor)
            PastelStatCard("⭐", "1,250", "Puntos", starBg, PurpleIcon, Modifier.weight(1f), textColor = statTextColor)
        }

        Spacer(modifier = Modifier.height(80.dp)) // Espacio para que no lo tape la barra
    }
}

// --- FUNCIONES AUXILIARES (IGUAL QUE ANTES) ---

fun obtenerSaludo(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 6..11 -> "Buenos días"
        in 12..19 -> "Buenas tardes"
        else -> "Buenas noches"
    }
}

@Composable
fun UserProfileCard(
    viewModel: MainViewModel,
    appViewModel: AppViewModel,
    cardColor: Color,
    textColor: Color,
    onEditAvatarClick: () -> Unit,
    onToggleThemeClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val saludo = obtenerSaludo()

    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        GlassCard(modifier = Modifier.weight(1f), containerColor = cardColor) {
            Row(verticalAlignment = Alignment.CenterVertically) {

                // AVATAR
                Box(
                    contentAlignment = Alignment.BottomEnd,
                    modifier = Modifier
                        .size(68.dp)
                        .clickable { onEditAvatarClick() }
                ) {
                    AsyncImage(
                        model = viewModel.userAvatar,
                        contentDescription = "Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(60.dp)
                            .align(Alignment.Center)
                            .clip(CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                    )

                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(Color.White, CircleShape)
                            .border(1.dp, PurpleLightBorder, CircleShape)
                            .padding(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Editar",
                            tint = PurplePrimary,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // TEXTOS
                Column {
                    Text("$saludo, ${viewModel.userName}! 👋", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = textColor)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (viewModel.iconoClimaUrl != null) {
                            AsyncImage(model = viewModel.iconoClimaUrl, contentDescription = "Clima", modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = if (viewModel.temperatura == "...") "Cargando..." else "${viewModel.temperatura} en Viña",
                            fontSize = 13.sp, color = if(appViewModel.isDarkTheme) Color.LightGray else TextGray
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.width(12.dp))

        // BOTONES LATERALES
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            IconButton(
                onClick = onToggleThemeClick,
                modifier = Modifier.size(44.dp).background(cardColor, CircleShape).border(1.dp, PurpleLightBorder.copy(alpha=0.5f), CircleShape)
            ) {
                Icon(if (appViewModel.isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode, null, tint = if(appViewModel.isDarkTheme) Color.Yellow else PurplePrimary)
            }
            IconButton(
                onClick = onLogoutClick,
                modifier = Modifier.size(44.dp).background(cardColor, CircleShape).border(1.dp, PurpleLightBorder.copy(alpha=0.5f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, null, tint = Color.Red.copy(0.7f))
            }
        }
    }
}

@Composable
fun WeeklyProgressSection(isDarkTheme: Boolean, cardColor: Color) {
    val textColor = if (isDarkTheme) Color.White else TextGray
    val daysOfWeek = listOf("L", "M", "M", "J", "V", "S", "D")
    val dayStatus = listOf(1, 1, 1, 2, 0, 0, 0)

    GlassCard(modifier = Modifier.fillMaxWidth(), containerColor = cardColor) {
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            daysOfWeek.forEachIndexed { index, day ->
                val status = dayStatus[index]
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(day, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = textColor, modifier = Modifier.padding(bottom = 8.dp))
                    Box(
                        modifier = Modifier
                            .size(36.dp).clip(CircleShape)
                            .background(if(status == 1) PurplePrimary else if (isDarkTheme) Color.White.copy(0.1f) else Color.LightGray.copy(0.2f))
                            .border(if (status == 2) 2.dp else 0.dp, if (status == 2) PurplePrimary else Color.Transparent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        if (status == 1) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun KikiBottomNavigationBar(selectedTab: Int, onTabSelected: (Int) -> Unit, isDarkTheme: Boolean) {
    NavigationBar(containerColor = if (isDarkTheme) Color(0xFF1E1B4B) else Color.White, tonalElevation = 8.dp) {
        // En la posición 1 está el Pomodoro
        val items = listOf("Inicio" to Icons.Default.Home, "Pomodoro" to Icons.Default.Timer, "Estudio" to Icons.Outlined.Book, "Perfil" to Icons.Default.Person)
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = { Icon(item.second, null) },
                label = { Text(item.first) },
                selected = selectedTab == index,
                onClick = { onTabSelected(index) }, // Llama a la función para cambiar el estado
                colors = NavigationBarItemDefaults.colors(selectedIconColor = PurplePrimary, selectedTextColor = PurplePrimary, indicatorColor = Pink400.copy(0.2f))
            )
        }
    }
}

@Composable
fun LogoutDialog(onDismiss: () -> Unit, onConfirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("¿Cerrar sesión?", fontWeight = FontWeight.Bold) },
        confirmButton = { Button(onClick = onConfirm, colors = ButtonDefaults.buttonColors(PurplePrimary)) { Text("Sí, salir") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar", color = TextGray) } },
        containerColor = MaterialTheme.colorScheme.surface
    )
}