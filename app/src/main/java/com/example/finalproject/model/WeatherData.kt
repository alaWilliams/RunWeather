package com.example.finalproject.model

data class GeocodingResponse(
    val results: List<GeoLocation>?
)

data class GeoLocation(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?
)

data class WeatherResponse(
    val current: CurrentWeather?
)

data class CurrentWeather(
    val temperature_2m: Double,
    val precipitation: Double,
    val wind_speed_10m: Double,
    val weather_code: Int
)

data class WeatherUiState(
    val isLoading: Boolean = false,
    val cityName: String = "",
    val temperature: Double = 0.0,
    val precipitation: Double = 0.0,
    val windSpeed: Double = 0.0,
    val runningScore: Int = 0,
    val error: String? = null,
    val hasData: Boolean = false
)
