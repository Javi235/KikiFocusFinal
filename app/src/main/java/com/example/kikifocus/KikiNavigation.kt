package com.example.kikifocus

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kikifocus.ui.theme.screens.*
import com.example.kikifocus.utils.AppViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.auth.ktx.userProfileChangeRequest
import com.google.firebase.ktx.Firebase

@Composable
fun KikiApp(appViewModel: AppViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val mainViewModel: MainViewModel = viewModel()

    // Verificamos sesión con Firebase KTX
    val auth = Firebase.auth
    val startDestination = if (auth.currentUser != null) "home" else "login"

    NavHost(navController = navController, startDestination = startDestination) {

        // --- PANTALLA DE LOGIN ---
        composable("login") {
            LoginScreen(
                onLogin = { email, password ->
                    appViewModel.showLoading {
                        auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                appViewModel.stopLoading()
                                if (task.isSuccessful) {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                    }
                },
                onRegisterClick = { navController.navigate("register") },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }

        // --- PANTALLA DE REGISTRO ---
        composable("register") {
            RegisterScreen(
                onRegister = { name, email, password ->
                    appViewModel.showLoading {
                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnSuccessListener { result ->
                                val profileUpdates = userProfileChangeRequest { displayName = name }
                                result.user?.updateProfile(profileUpdates)
                                    ?.addOnCompleteListener {
                                        appViewModel.stopLoading()
                                        navController.navigate("home") {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    }
                            }
                            .addOnFailureListener { e ->
                                appViewModel.stopLoading()
                                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                            }
                    }
                },
                onBackToLogin = { navController.popBackStack() },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }

        // --- PANTALLA PRINCIPAL (Contenedor de Pestañas) ---
        composable("home") {
            MainScreen(
                viewModel = mainViewModel,
                appViewModel = appViewModel,
                onLogout = {
                    auth.signOut()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onAvatarClick = {
                    // Mantenemos el parámetro para que compile con MainScreen.
                    // La navegación al perfil ahora ocurre internamente en MainScreen.
                }
            )
        }

        // --- OPCIONES DE AVATAR (EXTERNAS) ---
        composable("avatar_options") {
            AvatarOptionsScreen(
                onOptionSelected = { option ->
                    if (option == "gallery") navController.navigate("avatar_gallery")
                },
                onUserImageSelected = { image ->
                    mainViewModel.userAvatar = image
                    navController.popBackStack()
                },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }

        composable("avatar_gallery") {
            AvatarGalleryScreen(
                onAvatarSelected = { resId ->
                    mainViewModel.userAvatar = resId
                    // Regresamos a la pantalla anterior
                    navController.popBackStack()
                    navController.popBackStack()
                },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }
    }
}