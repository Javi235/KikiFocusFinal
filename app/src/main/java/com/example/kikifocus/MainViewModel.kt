package com.example.kikifocus

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kikifocus.utils.api.WeatherApi
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    var userName by mutableStateOf("Kiki Lover")
    var userAvatar by mutableStateOf<Any>(R.drawable.avatar_kiki)

    var temperatura by mutableStateOf("...")
    var iconoClimaUrl by mutableStateOf<String?>(null)

    init {
        loadUserData()
        obtenerClima("Viña del Mar")
    }
    private fun loadUserData() {
        val user = Firebase.auth.currentUser
        user?.let {
            userName = it.displayName ?: "Kiki Lover"
            if (it.photoUrl != null) {
                userAvatar = it.photoUrl!!
            }
        }
    }
    fun obtenerClima(ciudad: String) {
            viewModelScope.launch {
                try {
                    val retrofit = Retrofit.Builder()
                        .baseUrl("https://api.openweathermap.org/")
                        .addConverterFactory(GsonConverterFactory.create())
                        .build()
                    val api = retrofit.create(WeatherApi::class.java)
                    val response = api.getWeather(ciudad, "89ddb671cc7a1349dbd4a29234875f88")
                    temperatura = "${response.main.temp.toInt()}°C"
                    val iconCode = response.weather[0].icon
                    iconoClimaUrl = "https://openweathermap.org/img/wn/$iconCode@2x.png"

                } catch (e: Exception) {
                    println("Error obteniendo clima: ${e.message}")
                    temperatura = "Err"
                }
            }
    }
}