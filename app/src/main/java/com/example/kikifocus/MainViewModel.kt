package com.example.kikifocus

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var userName by mutableStateOf("")
    var userEmail by mutableStateOf("")
    var userAvatar by mutableStateOf("🐰")

    fun login(email: String) {
        userEmail = email
        userName = email.split("@")[0]
    }
}