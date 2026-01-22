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
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.kikifocus.utils.AppViewModel
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.PurplePrimary

data class Usuario(val nombre: String = "", val carrera: String = "", val avatarUrl: String = "")

@Composable
fun PerfilScreen(appViewModel: AppViewModel) {
    val isDark = appViewModel.isDarkTheme
    val surface = if (isDark) Color(0xFF1E1B4B).copy(alpha = 0.7f) else Color.White.copy(alpha = 0.7f)

    // Estados para el diálogo de edición
    var showEditDialog by remember { mutableStateOf(false) }
    var nombreEdit by remember { mutableStateOf("") }
    var carreraEdit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Configuración de Perfil",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = if(isDark) Color.White else Color.Black
        )

        Spacer(Modifier.height(30.dp))

        // Botón que activa el diálogo
        ProfileButton(
            label = "Editar Información Personal",
            icon = Icons.Default.AccountCircle,
            containerCol = surface,
            contentCol = if(isDark) Color.White else Color.Black
        ) {
            showEditDialog = true
        }
    }

    // DIÁLOGO EMERGENTE PARA EDITAR
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Actualizar Datos") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = nombreEdit,
                        onValueChange = { nombreEdit = it },
                        label = { Text("Nombre") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = carreraEdit,
                        onValueChange = { carreraEdit = it },
                        label = { Text("Carrera") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        appViewModel.showLoading {
                            appViewModel.actualizarPerfil(nombreEdit, carreraEdit)
                            showEditDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(PurplePrimary)
                ) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun ProfileButton(label: String, icon: ImageVector, containerCol: Color, contentCol: Color, onClick: () -> Unit) {
    GlassCard(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onClick() },
        containerColor = containerCol
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = contentCol)
            Text(label, color = contentCol, modifier = Modifier.padding(start = 16.dp))
        }
    }
}

fun getDrawableId(name: String, context: Context): Int {
    if (name.isEmpty()) return 0
    return context.resources.getIdentifier(name, "drawable", context.packageName)
}