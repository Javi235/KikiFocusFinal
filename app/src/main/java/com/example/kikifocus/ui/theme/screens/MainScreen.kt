package com.example.kikifocus.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.MainViewModel
import com.example.kikifocus.ui.theme.BlueIcon
import com.example.kikifocus.ui.theme.BluePastel
import com.example.kikifocus.ui.theme.DarkNavBackground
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

@Composable
fun MainScreen(viewModel: MainViewModel, onLogout: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val isDark = isSystemInDarkTheme()

    Scaffold(

        bottomBar = {
            NavigationBar(
                containerColor = if (isDark) DarkNavBackground else Color.White,
                tonalElevation = 8.dp
            ) {
                val items = listOf("Inicio" to Icons.Default.Home, "Pomodoro" to Icons.Default.Timer, "Estudio" to Icons.Outlined.Book, "Perfil" to Icons.Default.Person)
                items.forEachIndexed { index, item ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        icon = { Icon(item.second, contentDescription = item.first) },
                        label = { Text(item.first) },
                        selected = isSelected,
                        onClick = { selectedTab = index },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = if(isDark) Color.White else PurplePrimary,
                            indicatorColor = if (isSelected) Pink400 else Color.Transparent,
                            unselectedIconColor = if(isDark) Color.Gray else TextGray,
                            unselectedTextColor = if(isDark) Color.Gray else TextGray
                        )
                    )
                }
            }
        }
    ) { paddingValues ->

        KikiBackground {
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                //BARRA SUPERIOR
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    //Saludo
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .border(2.dp, PurpleLightBorder, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(viewModel.userAvatar, fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("¡Hola, ${viewModel.userName}!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                                Text("¿List@ para brillar hoy?", fontSize = 14.sp, color = PurplePrimary)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                //ESTADÍSTICAS
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        PastelStatCard("🔥", "7 días", "Racha actual", OrangePastel, OrangeIcon, Modifier.weight(1f))
                        PastelStatCard("🎯", "5/8", "Objetivos", GreenPastel, GreenIcon, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        PastelStatCard("🧠", "125 m", "Enfoque hoy", BluePastel, BlueIcon, Modifier.weight(1f))
                        PastelStatCard("⭐", "1,250", "Puntos", PurplePastel, PurpleIcon, Modifier.weight(1f))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                DashboardSectionCard(title = "Progreso Semanal") {
                    Box(modifier = Modifier.fillMaxWidth().height(150.dp).background(Color(0xFFF3F4F6), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                        Text("Gráfico de Progreso", color = TextGray)
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardSectionCard(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.padding(bottom = 16.dp))
            content()
        }
    }
}