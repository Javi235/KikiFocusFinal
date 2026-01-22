package com.example.kikifocus.ui.theme.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kikifocus.PomodoroViewModel
import com.example.kikifocus.ui.theme.PurplePrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PomodoroScreen(viewModel: PomodoroViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    val animatedProgress by animateFloatAsState(
        targetValue = viewModel.progress,
        animationSpec = androidx.compose.animation.core.tween(durationMillis = 1000),
        label = "ProgressAnimation"
    )

    val mainColor = if (viewModel.isFocusMode) PurplePrimary else Color(0xFFE91E63)
    val modeTitle = if (viewModel.isFocusMode) "Modo concentración activado 🐱" else "Hora de un snack 🍪"

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (viewModel.showRepeatOption) "¡Ciclo completado! 🎉" else modeTitle,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (viewModel.showRepeatOption) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.repeatPomodoro()
                    },
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary)
                ) {
                    Text("Empezar de nuevo 🔁", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.stopPomodoro()
                    },
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.Gray.copy(alpha = 0.5f))
                ) {
                    Text("Terminar por ahora 🛑", color = Color.Gray, fontSize = 16.sp)
                }
            }
        } else {
            if (!viewModel.isRunning) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                    // BOTÓN MENOS (-) CON DIFERENCIACIÓN DE TOQUE
                    Box(Modifier.size(48.dp).pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                val job = scope.launch {
                                    delay(300L) // Espera para confirmar que es un "long press"
                                    while (true) {
                                        viewModel.adjustTime(-60L)
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        delay(100L)
                                    }
                                }
                                try { awaitRelease() } finally { job.cancel() }
                            },
                            onTap = {
                                viewModel.adjustTime(-60L)
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                        )
                    }, contentAlignment = Alignment.Center) { Icon(Icons.Default.Remove, "Menos", tint = mainColor) }

                    Text("Ajustar minutos", fontSize = 14.sp, fontWeight = FontWeight.Medium)

                    // BOTÓN MÁS (+) CON DIFERENCIACIÓN DE TOQUE
                    Box(Modifier.size(48.dp).pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                val job = scope.launch {
                                    delay(300L)
                                    while (true) {
                                        viewModel.adjustTime(60L)
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        delay(100L)
                                    }
                                }
                                try { awaitRelease() } finally { job.cancel() }
                            },
                            onTap = {
                                viewModel.adjustTime(60L)
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                        )
                    }, contentAlignment = Alignment.Center) { Icon(Icons.Default.Add, "Más", tint = mainColor) }
                }
            } else { Spacer(modifier = Modifier.height(48.dp)) }

            Spacer(modifier = Modifier.height(10.dp))

            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(260.dp)) {
                CircularProgressIndicator(progress = { 1f }, modifier = Modifier.fillMaxSize(), color = Color.LightGray.copy(alpha = 0.2f), strokeWidth = 12.dp)
                CircularProgressIndicator(progress = { animatedProgress }, modifier = Modifier.fillMaxSize(), color = mainColor, strokeWidth = 12.dp, strokeCap = StrokeCap.Round)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(viewModel.formatTime(), fontSize = 64.sp, fontWeight = FontWeight.ExtraBold)
                    Text(if (viewModel.isRunning) "En progreso..." else "En pausa", fontSize = 16.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(32.dp), verticalAlignment = Alignment.CenterVertically) {
                FilledTonalIconButton(onClick = { viewModel.resetTimer() }, modifier = Modifier.size(56.dp)) { Icon(Icons.Default.Refresh, "Reiniciar") }

                Button(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.toggleTimer()
                    },
                    modifier = Modifier.size(84.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = mainColor),
                    elevation = ButtonDefaults.buttonElevation(8.dp)
                ) {
                    if (viewModel.isRunning) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(Modifier.width(8.dp).height(28.dp).background(Color.White, RoundedCornerShape(2.dp)))
                            Box(Modifier.width(8.dp).height(28.dp).background(Color.White, RoundedCornerShape(2.dp)))
                        }
                    } else { Icon(Icons.Default.PlayArrow, null, Modifier.size(44.dp), Color.White) }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    viewModel.switchMode()
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = mainColor),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, mainColor.copy(alpha = 0.6f))
            ) {
                Text(if (viewModel.isFocusMode) "Ir a Descanso ☕" else "Volver a Enfocarse 🧠")
            }
        }
    }
}