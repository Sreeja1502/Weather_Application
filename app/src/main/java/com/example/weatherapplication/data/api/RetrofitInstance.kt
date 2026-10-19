package com.example.weatherapplication.data.api

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory


object RetrofitInstance{

    private const val BASE_URL="https://api.open-meteo.com/"

    private val moshi = Moshi.Builder()  //we explicitly create a moshi instance
        .addLast(KotlinJsonAdapterFactory())
        .build()

    val api:weatherapiservice by lazy{
        Retrofit.Builder()     //creates the Retrofit configuration.
            .baseUrl(BASE_URL)   //All my API requests start from here.
            .addConverterFactory(MoshiConverterFactory.create(moshi) //"When the server gives me JSON, convert it into Kotlin objects."
            )
            .build()
            .create(weatherapiservice::class.java) //turns your interface:weatherapiservice into an actual object that can make HTTP requests.
    }
}