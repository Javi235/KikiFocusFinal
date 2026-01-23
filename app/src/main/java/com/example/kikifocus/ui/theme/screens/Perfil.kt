package com.example.kikifocus.ui.theme.screens

import android.content.Context
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.kikifocus.utils.AppViewModel
import com.example.kikifocus.ui.theme.components.GlassCard
import coil.compose.AsyncImage
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.layout.ContentScale
import com.example.kikifocus.MainViewModel


@Composable
fun PerfilScreen(
    appViewModel: AppViewModel,
    viewModel: MainViewModel,
    onAvatarClick: () -> Unit
)
 {
    val isDark = appViewModel.isDarkTheme
    val textColor = if (isDark) Color.White else Color.Black
    val surface = if (isDark)
        Color(0xFF1E1B4B).copy(alpha = 0.7f)
    else
        Color.White.copy(alpha = 0.8f)

    var editName by remember { mutableStateOf(false) }
    var tempName by remember { mutableStateOf(appViewModel.userName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Perfil",
            style = MaterialTheme.typography.headlineMedium,
            color = textColor
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = if (appViewModel.userName.isNotBlank())
                appViewModel.userName
            else
                "Usuario",
            style = MaterialTheme.typography.titleLarge
        )


        //  Avatar (MainScreen style)
        GlassCard(
            modifier = Modifier
                .size(120.dp)
                .clickable { onAvatarClick() },
            containerColor = surface
        ) {
            AsyncImage(
                model = viewModel.userAvatar,
                contentDescription = "Avatar de usuario",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
            )

        }

        Spacer(Modifier.height(16.dp))

        // Nombre editable
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = surface
        ) {
            Column(Modifier.padding(16.dp)) {

                Text(
                    text = "Nombre de usuario",
                    color = textColor,
                    style = MaterialTheme.typography.labelMedium
                )

                Spacer(Modifier.height(8.dp))

                if (editName) {
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = {
                            appViewModel.updateUserName(tempName)
                            editName = false
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Guardar")
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = appViewModel.userName,
                            color = textColor,
                            style = MaterialTheme.typography.titleMedium
                        )

                        TextButton(onClick = { editName = true }) {
                            Text("Editar")
                        }
                    }
                }
            }
        }
    }
}
