package com.example.weatherapplication.data.api

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import retrofit2.http.GET
import retrofit2.http.Query



//WeatherApiService will be the contract between your app and the weather API.
interface weatherapiservice {

    @GET("v1/forecast")
    suspend fun getweather(

        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String,
        @Query("daily") daily: String,
        @Query("hourly") hourly: String,
        // @Query("weekly") weekly:String,
        @Query("timezone") timezone: String = "auto"
    ): WeatherResponse




// New city geocoding API
@GET("https://geocoding-api.open-meteo.com/v1/search")
suspend fun searchCity(

    @Query("name") cityName: String,
    @Query("count") count: Int = 5,
    @Query("language") language: String = "en",
    @Query("format") format: String = "json"

): GeocodingResponse
}

//https://api.open-meteo.com/v1/forecast
//?latitude=23.83
//&longitude=91.28
//&current=temperature_2m,relative_humidity_2m,wind_speed_10m
//&hourly=temperature_2m
//&daily=temperature_2m_max,temperature_2m_min
//&timezone=auto