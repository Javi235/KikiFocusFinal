package com.example.kikifocus

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kikifocus.ui.theme.screens.AvatarGalleryScreen
import com.example.kikifocus.ui.theme.screens.AvatarOptionsScreen
import com.example.kikifocus.ui.theme.screens.LoginScreen
import com.example.kikifocus.ui.theme.screens.MainScreen
import com.example.kikifocus.ui.theme.screens.PomodoroScreen
import com.example.kikifocus.ui.theme.screens.RegisterScreen
import com.example.kikifocus.utils.AppViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest

@Composable
fun KikiApp(appViewModel: AppViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val mainViewModel: MainViewModel = viewModel()
    val startDestination = if (Firebase.auth.currentUser != null) "home" else "login"

    NavHost(navController = navController, startDestination = startDestination) {

        composable("login") {
            LoginScreen(
                onLogin = { email, password ->
                    appViewModel.showLoading {
                        val auth = Firebase.auth
                        auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                appViewModel.stopLoading()
                                if (task.isSuccessful) {
                                    val firebaseUser = Firebase.auth.currentUser
                                    val name = firebaseUser?.displayName ?: ""
                                    appViewModel.updateUserName(name)

                                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                                } else {
                                    Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                    }
                },
                onRegisterClick = { navController.navigate("register") },
                isDarkTheme = appViewModel.isDarkTheme // <--- ¡AQUÍ LO PASAMOS!
            )
        }

        composable("register") {
            RegisterScreen (
                onRegister = { name, email, password ->
                    appViewModel.showLoading {
                        val auth = Firebase.auth
                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnSuccessListener { result ->
                                val profileUpdates = userProfileChangeRequest { displayName = name }
                                result.user?.updateProfile(profileUpdates)
                                    ?.addOnCompleteListener {
                                        appViewModel.stopLoading()
                                        appViewModel.updateUserName(name)
                                        navController.navigate("home") { popUpTo("login") { inclusive = true } }
                                    }
                            }
                            .addOnFailureListener { e ->
                                appViewModel.stopLoading()
                                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                            }
                    }
                },
                onBackToLogin = { navController.popBackStack() },
                isDarkTheme = appViewModel.isDarkTheme //
            )
        }

        composable("home") {
            MainScreen(
                viewModel = mainViewModel,
                appViewModel = appViewModel,
                onLogout = {
                    Firebase.auth.signOut()
                    navController.navigate("login") { popUpTo("home") { inclusive = true } }
                },
                onAvatarClick = { navController.navigate("avatar_options") }
            )
        }
        composable("pomodoro") {
            PomodoroScreen()
        }

        composable("avatar_options") {
            AvatarOptionsScreen(
                onOptionSelected = { option -> if (option == "gallery") navController.navigate("avatar_gallery") },
                onUserImageSelected = { image -> mainViewModel.userAvatar = image; navController.popBackStack() },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }

        composable("avatar_gallery") {
            AvatarGalleryScreen(
                onAvatarSelected = { resId -> mainViewModel.userAvatar = resId; navController.popBackStack(); navController.popBackStack() },
                isDarkTheme = appViewModel.isDarkTheme
            )
        }
    }
}
