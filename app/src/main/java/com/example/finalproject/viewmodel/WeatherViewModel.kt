package com.example.finalproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproject.model.WeatherUiState
import com.example.finalproject.network.RetrofitInstance
import com.example.finalproject.util.RunningScoreCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun fetchWeather(cityName: String) {
        if (cityName.isBlank()) return

        viewModelScope.launch {
            _uiState.value = WeatherUiState(isLoading = true)

            try {
                val geoResponse = RetrofitInstance.geocodingApi.searchCity(cityName)
                val location = geoResponse.results?.firstOrNull()

                if (location == null) {
                    _uiState.value = WeatherUiState(error = "City not found. Please try another name.")
                    return@launch
                }

                val weatherResponse = RetrofitInstance.weatherApi.getWeather(
                    latitude = location.latitude,
                    longitude = location.longitude
                )
                val current = weatherResponse.current

                if (current == null) {
                    _uiState.value = WeatherUiState(error = "Weather data not available.")
                    return@launch
                }

                val score = RunningScoreCalculator.calculate(
                    temperature = current.temperature_2m,
                    precipitation = current.precipitation,
                    windSpeed = current.wind_speed_10m
                )

                _uiState.value = WeatherUiState(
                    isLoading = false,
                    cityName = "${location.name}, ${location.country ?: ""}",
                    temperature = current.temperature_2m,
                    precipitation = current.precipitation,
                    windSpeed = current.wind_speed_10m,
                    runningScore = score,
                    hasData = true
                )

            } catch (e: Exception) {
                _uiState.value = WeatherUiState(error = "Network error. Check your connection.")
            }
        }
    }
}
