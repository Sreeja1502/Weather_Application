package com.example.weatherapplication.data

import com.example.weatherapplication.data.api.WeatherResponse
import com.example.weatherapplication.data.api.weatherapiservice

class WeatherRepository(
    private val api:weatherapiservice  //Repository needs a WeatherApiService to do its job
){
    suspend fun getCurrentWeather(  //Give me the current weather for these coordinates.
        latitude:Double,
        longitude:Double
    ):WeatherResponse{
        return api.getweather(
            latitude = latitude,
            longitude = longitude,
            current = "temperature_2m, relative_humidity_2m , wind_speed_10m,dailyy ,hourlyy,weeklyy"

        )
    }
}