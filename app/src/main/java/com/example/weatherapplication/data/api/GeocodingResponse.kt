package com.example.weatherapplication.data.api

data class GeocodingResponse(
    val results: List<CityResult>? = null
)

data class CityResult(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String? = null,
    val admin1: String? = null
)