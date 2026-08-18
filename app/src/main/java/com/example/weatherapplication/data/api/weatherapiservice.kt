package com.example.weatherapplication.data.api

import retrofit2.http.GET
import retrofit2.http.Query



//WeatherApiService will be the contract between your app and the weather API.
interface weatherapiservice{

    @GET("v1/forecast")
    suspend fun getweather(

        @Query("latitude") latitude:Double,
        @Query("longitude") longitude:Double,
        @Query("Current") current:String,
//        @Query("daily") daily:String,
//        @Query("hourly") hourly:String,
//         @Query("weekly") weekly:String,
       // @Query("timezone") timezone:String
    ):WeatherResponse
}