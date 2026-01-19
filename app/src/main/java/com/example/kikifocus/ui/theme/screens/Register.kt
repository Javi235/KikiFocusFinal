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
import androidx.compose.material.icons.filled.ArrowBack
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
fun RegisterScreen(onRegister: (String) -> Unit, onBackToLogin: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

    KikiBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = TextGray, modifier = Modifier.clickable { onBackToLogin() })
                }
                Text("Crea tu cuenta ✨", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = PurplePrimary)

                KikiInput(value = name, onValueChange = { name = it }, label = "Nombre")
                KikiInput(value = email, onValueChange = { email = it }, label = "Correo")
                KikiInput(value = password, onValueChange = { password = it }, label = "Contraseña", visualTransformation = PasswordVisualTransformation())
                KikiInput(value = confirmPass, onValueChange = { confirmPass = it }, label = "Confirmar", visualTransformation = PasswordVisualTransformation())

                Spacer(modifier = Modifier.height(16.dp))
                KikiGradientButton(text = "Crear Cuenta", onClick = { onRegister(name) })
            }
        }
    }
}