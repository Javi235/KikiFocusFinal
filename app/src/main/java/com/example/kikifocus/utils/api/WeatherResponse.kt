package com.example.kikifocus.utils.api

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val main: MainData,
    val weather: List<WeatherData>,
    val name: String
)
data class MainData(
    val temp: Double
)
data class WeatherData(
    val description: String,
    val icon: String
)