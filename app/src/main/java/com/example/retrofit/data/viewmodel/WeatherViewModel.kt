package com.example.retrofit.data.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.data.model.PlanetImage
import com.example.retrofit.data.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repo: WeatherRepository = WeatherRepository()
) : ViewModel() {

    var planetImages by mutableStateOf<List<PlanetImage>>(emptyList())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        loadPlanetImages()
    }

    fun loadPlanetImages(count: Int = 10) {
        viewModelScope.launch {
            try {
                isLoading = true
                errorMessage = null
                planetImages = repo.getPlanetImages(count)
            } catch (e: Exception) {
                planetImages = emptyList()
                errorMessage = e.localizedMessage ?: "Error al obtener las imágenes"
            } finally {
                isLoading = false
            }
        }
    }
}