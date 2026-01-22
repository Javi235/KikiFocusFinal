package com.example.kikifocus.ui.theme.screens

import android.content.Context
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.kikifocus.utils.AppViewModel
import com.example.kikifocus.ui.theme.components.GlassCard

@Composable
fun PerfilScreen(appViewModel: AppViewModel) {
    val isDark = appViewModel.isDarkTheme
    val surface = if (isDark) Color(0xFF1E1B4B).copy(alpha = 0.7f) else Color.White.copy(alpha = 0.7f)

    Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Perfil de Usuario", color = if(isDark) Color.White else Color.Black)
        Spacer(Modifier.height(20.dp))
        ProfileButton("Mi Cuenta", androidx.compose.material.icons.Icons.Default.AccountCircle, surface, if(isDark) Color.White else Color.Black) {
        }
    }
}

@Composable
fun ProfileButton(label: String, icon: ImageVector, containerCol: Color, contentCol: Color, onClick: () -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onClick() }, containerColor = containerCol) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = contentCol)
            Text(label, color = contentCol, modifier = Modifier.padding(start = 16.dp))
        }
    }
}

fun getDrawableId(name: String, context: Context): Int {
    if (name.isEmpty()) return 0
    return context.resources.getIdentifier(name, "drawable", context.packageName)
}