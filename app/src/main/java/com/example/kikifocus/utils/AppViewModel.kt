package com.example.kikifocus.utils

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AppViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set
    fun showLoading(block: () -> Unit) {
        isLoading = true
        viewModelScope.launch {
            delay(3000)
            block()

        }
    }
    fun stopLoading() {
        isLoading = false
    }
}

