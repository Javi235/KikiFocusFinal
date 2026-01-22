package com.example.kikifocus

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kikifocus.ui.theme.screens.LoginScreen
import com.example.kikifocus.ui.theme.screens.MainScreen
import com.example.kikifocus.ui.theme.screens.RegisterScreen
import com.example.kikifocus.utils.AppViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest

@Composable
fun KikiApp(appViewModel: AppViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLogin = { email, password ->
                    appViewModel.showLoading {
                        val auth = Firebase.auth
                        auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                appViewModel.stopLoading()
                                if (task.isSuccessful) {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    val exception = task.exception
                                    val errorMessage = when {
                                        exception?.message?.contains("user-not-found") == true ||
                                                exception?.message?.contains("INVALID_LOGIN_CREDENTIALS") == true -> "El correo no está registrado o credenciales inválidas."

                                        exception is com.google.firebase.auth.FirebaseAuthInvalidUserException -> "El correo no existe."
                                        exception is com.google.firebase.auth.FirebaseAuthInvalidCredentialsException -> "Contraseña incorrecta."
                                        else -> "Error: ${exception?.localizedMessage}"
                                    }
                                    Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                                }
                            }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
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
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }
        composable("home") {
            val mainViewModel: MainViewModel = viewModel()
            MainScreen(
                viewModel = mainViewModel,
                onLogout = {
                    Firebase.auth.signOut()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}