package com.example.kikifocus
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kikifocus.ui.theme.screens.AvatarSelectorScreen
import com.example.kikifocus.ui.theme.screens.LoginScreen
import com.example.kikifocus.ui.theme.screens.MainScreen
import com.example.kikifocus.ui.theme.screens.RegisterScreen

@Composable
fun KikiApp() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {

        //LOGIN
        composable("login") {
            LoginScreen(
                onLogin = { email ->
                    viewModel.login(email)
                    navController.navigate("main") { popUpTo("login") { inclusive = true } }
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        //REGISTRO
        composable("register") {
            RegisterScreen(
                onRegister = { name ->
                    viewModel.userName = name
                    navController.navigate("avatar")
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        //AVATAR
        composable("avatar") {
            AvatarSelectorScreen(
                onAvatarSelected = { avatar ->
                    viewModel.userAvatar = avatar
                    navController.navigate("main") { popUpTo("register") { inclusive = true } }
                }
            )
        }

        //MAIN
        composable("main") {
            MainScreen(
                viewModel = viewModel,
                onLogout = {
                    navController.navigate("login") { popUpTo("main") { inclusive = true } }
                }
            )
        }
    }
}