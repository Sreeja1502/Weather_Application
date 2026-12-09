package com.example.weatherapplication.data

import com.example.weatherapplication.data.api.GeocodingResponse
import com.example.weatherapplication.data.api.WeatherResponse
import com.example.weatherapplication.data.api.weatherapiservice

class WeatherRepository(
    private val api:weatherapiservice  //Repository needs a WeatherApiService to do its job
){
    //Give me the current weather for these coordinates.
    suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): WeatherResponse {

        return api.getweather(
            latitude = latitude,
            longitude = longitude,
            current = "temperature_2m,relative_humidity_2m,wind_speed_10m",
            hourly = "temperature_2m",
            daily = "temperature_2m_max,temperature_2m_min",
            timezone = "auto"
        )
    }


    // New function: Search city by name
    suspend fun searchCities(
        cityName: String
    ): GeocodingResponse {

        return api.searchCity(
            cityName = cityName
        )
    }
}