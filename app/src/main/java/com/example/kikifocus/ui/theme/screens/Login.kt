package com.example.kikifocus.ui.theme.screens

import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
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
fun LoginScreen(onLogin: (String) -> Unit, onRegisterClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    fun validateAndLogin() {
        emailError = !Patterns.EMAIL_ADDRESS.matcher(email).matches()
        passwordError = password.length < 6
        if (!emailError && !passwordError) onLogin(email)
    }

    KikiBackground {

        Text("✨", fontSize = 45.sp, modifier = Modifier.align(Alignment.TopStart).padding(top = 60.dp, start = 30.dp).alpha(0.6f))
        Text("🌙", fontSize = 35.sp, modifier = Modifier.align(Alignment.BottomEnd).padding(bottom = 120.dp, end = 30.dp).alpha(0.6f))

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Kiki Focus", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = PurplePrimary)
                    Text("Tu espacio seguro de estudio ✨", color = TextGray, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))

                KikiInput(value = email, onValueChange = { email = it; emailError = false }, label = "Correo electrónico")
                KikiInput(value = password, onValueChange = { password = it; passwordError = false }, label = "Contraseña", visualTransformation = PasswordVisualTransformation())

                Spacer(modifier = Modifier.height(16.dp))
                KikiGradientButton(text = "Ingresar", onClick = { validateAndLogin() })

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("¿No tienes cuenta? ", fontSize = 14.sp, color = TextGray)
                    Text("Regístrate aquí", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PurplePrimary, modifier = Modifier.clickable { onRegisterClick() })
                }
            }
        }
    }
}