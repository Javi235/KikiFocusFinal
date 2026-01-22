package com.example.kikifocus.utils

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar

class AppViewModel : ViewModel() {
    // Estado de carga global para la app
    var isLoading by mutableStateOf(false)
        private set

    // Estado del tema (Claro/Oscuro)
    var isDarkTheme by mutableStateOf(false)

    // Referencia dinámica al perfil en Firestore
    private val db = Firebase.firestore
    private val userDocRef = db.collection("usuarios").document("perfil_usuario_actual")

    /**
     * Guarda el nombre del recurso del avatar (ej: "avatar_kiki") en Firestore.
     */
    fun guardarNuevoAvatar(nuevoNombre: String) {
        userDocRef.update("avatarUrl", nuevoNombre)
            .addOnFailureListener {
                // Si el documento no existe, se crea con el campo inicial
                val nuevoUsuario = mapOf("avatarUrl" to nuevoNombre)
                userDocRef.set(nuevoUsuario)
            }
    }

    /**
     * Actualiza la información personal del usuario.
     */
    fun actualizarPerfil(nombre: String, carrera: String) {
        val datos = mapOf(
            "nombre" to nombre,
            "carrera" to carrera
        )
        userDocRef.update(datos)
            .addOnFailureListener {
                // Usa merge para no sobrescribir otros campos existentes (como el avatar)
                userDocRef.set(datos, com.google.firebase.firestore.SetOptions.merge())
            }
    }

    /**
     * Lógica para mostrar el indicador de carga durante procesos asíncronos.
     */
    fun showLoading(block: () -> Unit) {
        isLoading = true
        viewModelScope.launch {
            try {
                delay(1000) // Tiempo de espera visual
                block()
            } finally {
                isLoading = false // Se apaga siempre, incluso si hay error
            }
        }
    }

    /**
     * Genera un saludo dinámico según la hora del sistema.
     */
    fun obtenerSaludo(): String {
        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hora) {
            in 6..11 -> "Buenos días ☀️"
            in 12..19 -> "Buenas tardes 🌅"
            else -> "Buenas noches 🌑"
        }
    }

    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
    }

    fun stopLoading() {
        isLoading = false
    }
}