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
    var isLoading by mutableStateOf(false)
        private set
    var isDarkTheme by mutableStateOf(false)
    fun showLoading(block: () -> Unit) {
        isLoading = true
        viewModelScope.launch {
            delay(1000)
            block()
        }
    }
    fun obtenerSaludo(): String {
        val calendario = Calendar.getInstance()
        val hora = calendario.get(Calendar.HOUR_OF_DAY)

        return when (hora) {
            in 6..11 -> "Buenos días ☀️"
            in 12..19 -> "Buenas tardes 🌅"
            else -> "Buenas noches 🌑"
        }
    }
    fun stopLoading() {
        isLoading = false
    }
    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
    }
}