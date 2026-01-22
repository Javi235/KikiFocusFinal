package com.example.kikifocus.ui.theme.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import com.example.kikifocus.ui.theme.PurplePrimary
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.ui.theme.components.KikiBackground
import com.example.kikifocus.ui.theme.components.KikiGradientButton

// OPCIONES
@Composable
fun AvatarOptionsScreen(
    onOptionSelected: (String) -> Unit,
    onUserImageSelected: (Any) -> Unit,
    isDarkTheme: Boolean // <--- RECIBIMOS EL TEMA
) {
    val context = LocalContext.current
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            onUserImageSelected(it)
            Toast.makeText(context, "¡Imagen seleccionada! ✨", Toast.LENGTH_SHORT).show()
        }
    }
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        bitmap?.let { onUserImageSelected(it) }
    }

    // PASAMOS EL TEMA AL FONDO
    KikiBackground(isDarkTheme = isDarkTheme) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Text("Tu identidad ✨", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = PurplePrimary)
                Spacer(modifier = Modifier.height(24.dp))

                AvatarOptionItem("Usar Cámara", Icons.Default.AddAPhoto) { cameraLauncher.launch() }
                AvatarOptionItem("Galería", Icons.Default.Collections) { galleryLauncher.launch("image/*") }
                AvatarOptionItem("Avatar Kiki", Icons.Default.Face) { onOptionSelected("gallery") }
            }
        }
    }
}

// GALERÍA
@Composable
fun AvatarGalleryScreen(
    onAvatarSelected: (Int) -> Unit,
    isDarkTheme: Boolean // <--- RECIBIMOS EL TEMA
) {
    val myAvatars = listOf(R.drawable.avatar_dahyun, R.drawable.avatar_kiki, R.drawable.avatar_pelusa, R.drawable.ic_launcher_foreground)
    var selected by remember { mutableStateOf<Int?>(null) }

    // PASAMOS EL TEMA AL FONDO
    KikiBackground(isDarkTheme = isDarkTheme) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                Text("Colección Kiki 🎨", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = PurplePrimary)
                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    myAvatars.take(3).forEach { resId ->
                        Box(
                            modifier = Modifier.size(70.dp).clip(CircleShape).clickable { selected = resId }
                                .border(if(selected==resId) 3.dp else 0.dp, PurplePrimary, CircleShape)
                        ) {
                            Image(painterResource(resId), null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                KikiGradientButton(text = "¡Listo!", onClick = { selected?.let { onAvatarSelected(it) } })
            }
        }
    }
}

@Composable
fun AvatarOptionItem(text: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(Color.White.copy(0.6f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = PurplePrimary)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text)
        }
    }
}