package com.example.kikifocus.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.ui.theme.PurplePrimary
import com.example.kikifocus.ui.theme.TextGray
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.components.KikiBackground
import com.example.kikifocus.ui.theme.components.KikiGradientButton
import com.example.kikifocus.ui.theme.components.KikiInput

@Composable
fun RegisterScreen(onRegister: (String, String, String) -> Unit, onBackToLogin: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

    //Errores
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passError by remember { mutableStateOf<String?>(null) }
    var confirmError by remember { mutableStateOf<String?>(null) }

    fun validateAndRegister() {
        nameError = null; emailError = null; passError = null; confirmError = null
        var isValid = true

        if (name.isBlank()) { nameError = "Por favor, ingrese un nombre"; isValid = false }
        if (email.isBlank()) { emailError = "El correo no puede estar vació"; isValid = false }
        if (password.isBlank()) { passError = "Escriba su contraseña"; isValid = false }
        if (isValid && password != confirmPass) { confirmError = "Las contraseñas no coinciden"; isValid = false }
        if (isValid) onRegister(name, email, password)
    }

    KikiBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = TextGray, modifier = Modifier.clickable { onBackToLogin() })
                }
                Text("Crea tu cuenta ✨", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = PurplePrimary)

                KikiInput(value = name, onValueChange = { name = it; nameError = null }, label = "Nombre", isError = nameError != null, errorMessage = nameError)
                KikiInput(value = email, onValueChange = { email = it; emailError = null }, label = "Correo", isError = emailError != null, errorMessage = emailError)
                KikiInput(value = password, onValueChange = { password = it; passError = null }, label = "Contraseña", visualTransformation = PasswordVisualTransformation(), isError = passError != null, errorMessage = passError)
                KikiInput(value = confirmPass, onValueChange = { confirmPass = it; confirmError = null }, label = "Confirmar Contraseña", visualTransformation = PasswordVisualTransformation(), isError = confirmError != null, errorMessage = confirmError)

                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("¿Ya tienes cuenta? ")
                    Text(
                        text = "Iniciar Sesión",
                        color = PurplePrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onBackToLogin() }
                    )
                }
                KikiGradientButton(text = "Crear Cuenta", onClick = { validateAndRegister() })
            }
        }
    }
}