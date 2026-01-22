package com.example.kikifocus.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

//COLORES PRINCIPALES
val Pink400 = Color(0xFFF472B6)
val PurplePrimary = Color(0xFFC084FC)
//val PurpleDark = Color(0xFFA855F7)
val PurpleLightBorder = Color(0xFFE9D5FF)
val TextGray = Color(0xFF6B7280)
val GlassWhite = Color(0xCCFFFFFF)

//DEGRADADOS
val KikiBackgroundGradient = Brush.linearGradient(
    colors = listOf(Color(0xFFFCE7F3), Color(0xFFF3E8FF), Color(0xFFE0F2FE))
)
val KikiDarkGradientBrush = Brush.verticalGradient(
    colors = listOf(Color(0xFF4A0E4E), Color(0xFF2E1065), Color(0xFF1E1B4B))
)
val KikiButtonGradient = Brush.horizontalGradient(
    colors = listOf(Pink400, PurplePrimary)
)

//DARK MODE
val DarkNavBackground = Color(0xFF151520)

//TARJETAS PASTEL
val OrangePastel = Color(0xFFFFF7ED); val OrangeIcon = Color(0xFFFB923C)
val GreenPastel = Color(0xFFF0FDF4); val GreenIcon = Color(0xFF4ADE80)
val BluePastel = Color(0xFFEFF6FF); val BlueIcon = Color(0xFF60A5FA)
val PurplePastel = Color(0xFFFAF5FF); val PurpleIcon = Color(0xFFA855F7)