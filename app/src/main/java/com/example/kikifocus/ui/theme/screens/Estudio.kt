package com.example.kikifocus.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kikifocus.utils.AppViewModel

@Composable
fun EstudioScreen(appViewModel: AppViewModel) {
    val isDark = appViewModel.isDarkTheme
    val surfaceColor = if (isDark) androidx.compose.ui.graphics.Color.DarkGray else androidx.compose.ui.graphics.Color.White

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Área de Estudio", color = if(isDark) androidx.compose.ui.graphics.Color.White else androidx.compose.ui.graphics.Color.Black)

        // CORRECCIÓN LÍNEA 152: Usar parámetros explícitos para evitar error de Modifier vs Color
        Surface(
            modifier = Modifier.size(120.dp),
            color = surfaceColor,
            shape = androidx.compose.foundation.shape.CircleShape
        ) {
            // Contenido
        }
    }
}
// NO PONGAS getDrawableId NI ProfileButton AQUÍ ABAJO, YA ESTÁN EN PERFIL.KT