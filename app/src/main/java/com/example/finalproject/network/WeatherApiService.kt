package com.example.finalproject.network

import com.example.finalproject.model.GeocodingResponse
import com.example.finalproject.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApiService {
    @GET("v1/search")
    suspend fun searchCity(
        @Query("name") name: String,
        @Query("count") count: Int = 1,
        @Query("language") language: String = "en",
        @Query("format") format: String = "json"
    ): GeocodingResponse
}

interface WeatherApiService {
    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,precipitation,wind_speed_10m,weather_code",
        @Query("wind_speed_unit") windSpeedUnit: String = "kmh",
        @Query("forecast_days") forecastDays: Int = 1
    ): WeatherResponse
}
