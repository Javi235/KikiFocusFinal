package com.example.kikifocus.ui.theme.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.ui.theme.*

// 1. FONDO
@Composable
fun KikiBackground(
    isDarkTheme: Boolean,
    content: @Composable BoxScope.() -> Unit
) {
    val brush = if (isDarkTheme) KikiDarkGradientBrush else KikiBackgroundGradient
    Box(modifier = Modifier.fillMaxSize().background(brush), content = content)
}

// 2. TARJETA CRISTAL FLEXIBLE
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    containerColor: Color = GlassWhite, // <--- Color por defecto
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.shadow(10.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}

// 3. INPUT
@Composable
fun KikiInput(
    value: String, onValueChange: (String) -> Unit, label: String,
    modifier: Modifier = Modifier, isError: Boolean = false, errorMessage: String? = null,
    visualTransformation: androidx.compose.ui.text.input.VisualTransformation = androidx.compose.ui.text.input.VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(label, fontSize = 14.sp, color = if (isError) Color.Red else Color.DarkGray, modifier = Modifier.padding(bottom = 4.dp, start = 4.dp))
        OutlinedTextField(
            value = value, onValueChange = onValueChange,
            shape = RoundedCornerShape(12.dp),
            visualTransformation = visualTransformation,
            isError = isError,
            trailingIcon = trailingIcon,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(0.5f),
                unfocusedContainerColor = Color.White.copy(0.5f),
                focusedBorderColor = PurplePrimary,
                unfocusedBorderColor = PurpleLightBorder,
                errorBorderColor = Color.Red,
                errorContainerColor = Color(0xFFFEF2F2),
                cursorColor = PurplePrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (isError && errorMessage != null) {
            Text(errorMessage, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp, top = 2.dp))
        }
    }
}

// 4. BOTÓN
@Composable
fun KikiGradientButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick, modifier = modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(modifier = Modifier.fillMaxSize().background(KikiButtonGradient), contentAlignment = Alignment.Center) {
            Text(text, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// 5. TARJETA ESTADÍSTICAS FLEXIBLE
@Composable
fun PastelStatCard(
    emoji: String,
    value: String,
    label: String,
    backgroundColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    textColor: Color = Color.Black // <--- Color de texto flexible
) {
    Card(
        modifier = modifier.shadow(2.dp, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Box(modifier = Modifier.size(36.dp).background(iconColor.copy(0.2f), CircleShape), contentAlignment = Alignment.Center) {
                Text(emoji, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Column {
                Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = textColor)
                Text(label, fontSize = 12.sp, color = textColor.copy(alpha = 0.7f))
            }
        }
    }
}