package com.example.retrofit.data.remote

import com.example.retrofit.data.model.PlanetImage
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("planetary/apod")
    suspend fun getPlanetImages(
        @Query("api_key") apiKey: String,
        @Query("count") count: Int = 10
    ): List<PlanetImage>
}