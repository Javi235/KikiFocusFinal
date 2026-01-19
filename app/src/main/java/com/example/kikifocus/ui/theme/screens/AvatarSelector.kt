package com.example.kikifocus.ui.theme.screens
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.R
import com.example.kikifocus.ui.theme.*
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.components.KikiBackground
import com.example.kikifocus.ui.theme.components.KikiGradientButton

//OPCIONES

@Composable
fun AvatarOptionsScreen(
    onOptionSelected: (String) -> Unit
) {
    val context = LocalContext.current

    KikiBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Text(
                    "Tu identidad ✨",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurplePrimary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Text(
                    "Elige cómo quieres que te vean",
                    color = TextGray,
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Lista de opciones
                AvatarOptionItem("Usar Cámara", Icons.Default.AddAPhoto) {
                    // Aquí iría la lógica de cámara real. Por ahora un aviso.
                    Toast.makeText(context, "Próximamente: Cámara", Toast.LENGTH_SHORT).show()
                }

                AvatarOptionItem("Elegir de Galería", Icons.Default.Collections) {
                    Toast.makeText(context, "Próximamente: Galería", Toast.LENGTH_SHORT).show()
                }

                // Esta opción lleva a la galería de tus dibujos
                AvatarOptionItem("Elegir Avatar Kiki", Icons.Default.Face) {
                    onOptionSelected("gallery")
                }

                AvatarOptionItem("Crear Avatar", Icons.Default.Brush) {
                    Toast.makeText(context, "Próximamente: Editor", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

// Componente pequeño para cada botón de opción
@Composable
fun AvatarOptionItem(text: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Pink100, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = PurplePrimary)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(text, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.Black)
        }
    }
}

// 2. PANTALLA DE GALERÍA (Tus Dibujos)

@Composable
fun AvatarGalleryScreen(onAvatarSelected: (Int) -> Unit) {
    // IMPORTANTE: Aquí pones los IDs de tus dibujos que pegaste en 'drawable'
    // Ejemplo: R.drawable.tu_nombre_de_archivo
    val myAvatars = listOf(
        R.drawable.kiki_avatar_1,
        R.drawable.kiki_avatar_2,
        R.drawable.kiki_avatar_3,
        // Agrega todos los que quieras aquí...
        // Si no tienes imágenes aún, usa iconos de prueba de Android:
        R.drawable.ic_launcher_foreground
    )

    var selected by remember { mutableStateOf<Int?>(null) }

    KikiBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Text(
                    "Colección Kiki 🎨",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurplePrimary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Grid de Imágenes
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    val rows = myAvatars.chunked(3) // 3 por fila
                    rows.forEach { rowAvatars ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            rowAvatars.forEach { avatarResId ->
                                val isSelected = selected == avatarResId
                                Box(
                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(CircleShape)
                                        .border(
                                            width = if (isSelected) 3.dp else 0.dp,
                                            color = if (isSelected) PurplePrimary else Color.Transparent,
                                            shape = CircleShape
                                        )
                                        .clickable { selected = avatarResId },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(id = avatarResId),
                                        contentDescription = "Avatar",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                KikiGradientButton(
                    text = "¡Listo, me encanta! ✨",
                    onClick = { selected?.let { onAvatarSelected(it) } }
                )
            }
        }
    }
}