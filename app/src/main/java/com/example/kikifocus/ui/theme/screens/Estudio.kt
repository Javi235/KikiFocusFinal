package com.example.kikifocus.ui.theme.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.ui.theme.PurplePrimary
import com.example.kikifocus.ui.theme.components.GlassCard
import com.example.kikifocus.utils.AppViewModel

// Modelos de datos
data class Flashcard(val id: Long, val q: String, val a: String)
data class Nota(val id: Long, val titulo: String, val contenido: String, val color: Color, var checked: Boolean = false)
data class Tarea(val id: Long, val titulo: String, var done: Boolean = false)

@Composable
fun EstudioScreen(appViewModel: AppViewModel) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val isDark = appViewModel.isDarkTheme
    val scrollState = rememberScrollState()

    // Listas de estado
    val flashcards = remember { mutableStateListOf<Flashcard>() }
    val notas = remember { mutableStateListOf<Nota>() }
    val tareas = remember { mutableStateListOf<Tarea>() }

    val mainText = if (isDark) Color.White else Color(0xFF1F1F1F)
    val surface = if (isDark) Color(0xFF1E1B4B).copy(alpha = 0.9f) else Color.White.copy(alpha = 0.9f)
    val inputBg = if (isDark) Color.White.copy(alpha = 0.1f) else Color(0xFFF3F4F6).copy(alpha = 0.8f)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp)) {
        // CABECERA
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("🌙 Kiki Focus", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = mainText)
                Text("Tu compañero de estudio 💕", fontSize = 14.sp, color = mainText.copy(alpha = 0.6f))
            }
            IconButton(onClick = { appViewModel.toggleTheme() }, modifier = Modifier.background(surface, CircleShape).size(40.dp)) {
                Icon(if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode, null, tint = if (isDark) Color.Yellow else PurplePrimary)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // SELECTOR DE PESTAÑAS (Resuelve Imagen 6)
        Surface(modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(24.dp), color = surface) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SubTabItem("Flashcards", Icons.Default.Book, selectedTab == 0, isDark, Modifier.weight(1f)) { selectedTab = 0 }
                SubTabItem("Notas", Icons.Outlined.Description, selectedTab == 1, isDark, Modifier.weight(1f)) { selectedTab = 1 }
                SubTabItem("Tareas", Icons.Outlined.TaskAlt, selectedTab == 2, isDark, Modifier.weight(1f)) { selectedTab = 2 }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        when (selectedTab) {
            0 -> { // FLASHCARDS (Resuelve Imagen 2)
                var q by remember { mutableStateOf("") }
                var a by remember { mutableStateOf("") }
                FormularioEstudio("✨ Nueva flashcard", mainText, surface, "Agregar", onAdd = {
                    if (q.isNotBlank() && a.isNotBlank()) {
                        flashcards.add(0, Flashcard(System.currentTimeMillis(), q, a))
                        q = ""; a = ""
                    }
                }) {
                    EstudioTextField(q, "Pregunta", inputBg, mainText) { q = it }
                    Spacer(modifier = Modifier.height(12.dp))
                    EstudioTextField(a, "Respuesta", inputBg, mainText, true) { a = it }
                }
                flashcards.forEach { card ->
                    FlashcardItem(card, surface, mainText) { flashcards.remove(card) }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
            1 -> { // NOTAS (Resuelve Pantalla Notas)
                var t by remember { mutableStateOf("") }
                var c by remember { mutableStateOf("") }
                var colN by remember { mutableStateOf(PurplePrimary) }
                FormularioEstudio("📝 Nueva nota", mainText, surface, "Guardar", onAdd = {
                    if (t.isNotBlank() && c.isNotBlank()) {
                        notas.add(0, Nota(System.currentTimeMillis(), t, c, colN))
                        t = ""; c = ""
                    }
                }) {
                    EstudioTextField(t, "Título", inputBg, mainText) { t = it }
                    Spacer(modifier = Modifier.height(8.dp))
                    EstudioTextField(c, "Contenido", inputBg, mainText, true) { c = it }
                    Row(modifier = Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(PurplePrimary, Color(0xFFFF69B4), Color(0xFF1F1F1F)).forEach { col ->
                            Box(Modifier.size(24.dp).background(col, CircleShape).border(if(colN == col) 2.dp else 0.dp, mainText, CircleShape).clickable { colN = col })
                        }
                    }
                }
                notas.forEach { nota ->
                    NotaItem(nota, mainText) { notas.remove(nota) }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
            2 -> { // TAREAS (Resuelve Pantalla Tareas)
                var nt by remember { mutableStateOf("") }
                FormularioEstudio("📝 Nueva tarea", mainText, surface, "Añadir", onAdd = {
                    if (nt.isNotBlank()) {
                        tareas.add(0, Tarea(System.currentTimeMillis(), nt))
                        nt = ""
                    }
                }) { EstudioTextField(nt, "Escribe una tarea...", inputBg, mainText) { nt = it } }
                tareas.forEach { tarea ->
                    TareaItem(tarea, surface, mainText) { tareas.remove(tarea) }
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(100.dp))
    }
}

// --- COMPONENTES INTERNOS ---

@Composable
fun SubTabItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, isSelected: Boolean, isDark: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val contentCol = if (isSelected) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
    Box(
        modifier = modifier.fillMaxHeight().padding(4.dp)
            .then(if (isSelected) Modifier.background(Brush.horizontalGradient(listOf(Color(0xFFFF69B4), Color(0xFFA855F7))), RoundedCornerShape(20.dp)) else Modifier)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, modifier = Modifier.size(16.dp), tint = contentCol)
            Spacer(modifier = Modifier.width(6.dp))
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = contentCol)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstudioTextField(value: String, placeholder: String, bgColor: Color, textColor: Color, isLarge: Boolean = false, onValueChange: (String) -> Unit) {
    TextField(
        value = value, onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = textColor.copy(alpha = 0.5f)) },
        modifier = Modifier.fillMaxWidth().height(if (isLarge) 100.dp else 56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = bgColor, unfocusedContainerColor = bgColor,
            focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = textColor, unfocusedTextColor = textColor
        )
    )
}

@Composable
fun FormularioEstudio(titulo: String, txtCol: Color, surfCol: Color, btnTxt: String, onAdd: () -> Unit, content: @Composable () -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth(), containerColor = surfCol) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = txtCol)
            Spacer(modifier = Modifier.height(16.dp))
            content()
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onAdd, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent), contentPadding = PaddingValues()) {
                Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Color(0xFFFF69B4), Color(0xFFA855F7))), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                    Text(btnTxt, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun NotaItem(nota: Nota, txtCol: Color, onDelete: () -> Unit) {
    var checked by remember { mutableStateOf(nota.checked) }
    GlassCard(modifier = Modifier.fillMaxWidth().alpha(if(checked) 0.5f else 1f), containerColor = nota.color.copy(alpha = 0.2f)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it }, colors = CheckboxDefaults.colors(PurplePrimary))
            Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                Text(nota.titulo, fontWeight = FontWeight.Bold, color = txtCol, style = if(checked) LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough) else LocalTextStyle.current)
                Text(nota.contenido, color = txtCol.copy(alpha = 0.7f), fontSize = 14.sp)
            }
            Icon(Icons.Default.Delete, null, tint = Color.Red.copy(0.6f), modifier = Modifier.clickable { onDelete() })
        }
    }
}

@Composable
fun TareaItem(tarea: Tarea, surf: Color, txtCol: Color, onDelete: () -> Unit) {
    var checked by remember { mutableStateOf(tarea.done) }
    GlassCard(modifier = Modifier.fillMaxWidth().alpha(if(checked) 0.5f else 1f), containerColor = surf) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it }, colors = CheckboxDefaults.colors(PurplePrimary))
            Text(tarea.titulo, color = txtCol, modifier = Modifier.weight(1f).padding(start = 8.dp), style = if(checked) LocalTextStyle.current.copy(textDecoration = TextDecoration.LineThrough) else LocalTextStyle.current)
            Icon(Icons.Default.Delete, null, tint = Color.Red.copy(0.6f), modifier = Modifier.clickable { onDelete() })
        }
    }
}

@Composable
fun FlashcardItem(card: Flashcard, surf: Color, txtCol: Color, onDelete: () -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth(), containerColor = surf) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("FLASHCARD", color = PurplePrimary, fontWeight = FontWeight.Bold, fontSize = 10.sp); Icon(Icons.Default.Delete, null, tint = Color.Red.copy(0.6f), modifier = Modifier.clickable { onDelete() })
            }
            Text(card.q, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = txtCol)
        }
    }
}