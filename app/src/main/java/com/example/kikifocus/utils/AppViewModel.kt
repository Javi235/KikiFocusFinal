package com.example.kikifocus.utils

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar

class AppViewModel : ViewModel() {

    var userName by mutableStateOf("")
        private set

    fun updateUserName(name: String) {
        userName = name
    }

    var isDarkTheme by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun showLoading(block: () -> Unit) {
        isLoading = true
        block()
    }

    fun stopLoading() {
        isLoading = false
    }

    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
    }


    // --- SALUDO ---
    fun obtenerSaludo(): String {
        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hora) {
            in 6..11 -> "Buenos días ☀️"
            in 12..19 -> "Buenas tardes 🌅"
            else -> "Buenas noches 🌑"
        }
    }
}
