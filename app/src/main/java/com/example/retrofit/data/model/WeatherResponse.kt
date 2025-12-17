package com.example.retrofit.data.model

data class WeatherResponse(
    val name: String,
    val main: Main,
    val weather: List<Weather>
)