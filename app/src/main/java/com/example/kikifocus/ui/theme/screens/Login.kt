package com.example.kikifocus.ui.theme.screens

import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.ui.theme.PurplePrimary
import com.example.kikifocus.ui.theme.TextGray
import com.example.kikifocus.ui.theme.components.*

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    onRegisterClick: () -> Unit,
    isDarkTheme: Boolean // <--- 1. NUEVO PARAMETRO
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    fun validateAndLogin() {
        emailError = null; passwordError = null
        var isValid = true
        if (email.isBlank()) { emailError = "Campo obligatorio"; isValid = false }
        else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { emailError = "Correo no válido"; isValid = false }
        if (password.isBlank()) { passwordError = "Campo obligatorio"; isValid = false }
        if (isValid) onLogin(email, password)
    }

    // 2. PASAMOS EL TEMA AL FONDO
    KikiBackground(isDarkTheme = isDarkTheme) {
        Text("✨", fontSize = 50.sp, modifier = Modifier.align(Alignment.TopStart).padding(top = 50.dp, start = 30.dp).alpha(0.8f))
        Text("🌙", fontSize = 40.sp, modifier = Modifier.align(Alignment.BottomEnd).padding(bottom = 40.dp, end = 30.dp).alpha(0.8f))

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {

                Text("Kiki Focus", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = PurplePrimary)
                Text("Tu espacio seguro de concentración ✨", color = TextGray, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(32.dp))

                KikiInput(
                    value = email,
                    onValueChange = { email = it; emailError = null },
                    label = "Correo electrónico",
                    isError = emailError != null,
                    errorMessage = emailError
                )
                Spacer(modifier = Modifier.height(16.dp))

                KikiInput(
                    value = password,
                    onValueChange = { password = it; passwordError = null },
                    label = "Contraseña",
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    isError = passwordError != null,
                    errorMessage = passwordError,
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                contentDescription = "Toggle Pass",
                                tint = TextGray
                            )
                        }
                    }
                )
                Spacer(modifier = Modifier.height(32.dp))

                KikiGradientButton(text = "Ingresar", onClick = { validateAndLogin() })
                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("¿No tienes cuenta? ", fontSize = 14.sp, color = TextGray)
                    Text("Regístrate aquí", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PurplePrimary, modifier = Modifier.clickable { onRegisterClick() })
                }
            }
        }
    }
}