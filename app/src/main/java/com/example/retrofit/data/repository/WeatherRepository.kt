package com.example.retrofit.data.repository

import com.example.retrofit.data.model.PlanetImage
import com.example.retrofit.data.remote.RetrofitInstance

class WeatherRepository {

    private val apiKey = "UL3HE4FZOhL0HX87k9x3pPsw4zt6REH4KTzzif1c"

    suspend fun getPlanetImages(count: Int = 10): List<PlanetImage> {
        return RetrofitInstance.api.getPlanetImages(apiKey, count)
    }
}