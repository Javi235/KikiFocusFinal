@file:Suppress("DEPRECATION")
package com.example.kikifocus.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.kikifocus.MainViewModel
import com.example.kikifocus.utils.AppViewModel
import com.example.kikifocus.ui.theme.components.KikiBackground

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    appViewModel: AppViewModel,
    onLogout: () -> Unit,
    onAvatarClick: () -> Unit
) {
    // Estado para controlar qué pantalla mostrar
    var selectedTab by remember { mutableIntStateOf(0) }
    val isDark = appViewModel.isDarkTheme

    Scaffold(
        bottomBar = {
            // Barra de navegación inferior
            KikiBottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { index -> selectedTab = index },
                isDarkTheme = isDark
            )
        }
    ) { padding ->
        // Fondo dinámico según el tema
        KikiBackground(isDarkTheme = isDark) {
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {

                // Selector de contenido basado en la pestaña activa
                when (selectedTab) {
                    0 -> HomeContent(
                        viewModel = viewModel,
                        appViewModel = appViewModel,
                        isDark = isDark,
                        // Al tocar el avatar del Home, saltamos a la pestaña de Perfil
                        onAvatarClick = { selectedTab = 3 },
                        onLogoutRequest = { onLogout() }
                    )
                    1 -> PomodoroScreen()
                    2 -> EstudioScreen(appViewModel = appViewModel)
                    3 -> PerfilScreen(appViewModel = appViewModel)
                }
            }
        }
    }
}