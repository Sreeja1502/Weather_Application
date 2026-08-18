package com.example.weatherapplication.data.api

data class WeatherResponse(
    val latitude:Double,
    val longitude:Double,
    val current:CurrentWeather
)

data class CurrentWeather(
    val temperature_2m :Double,
    val relative_humidity_2m :Int,
    val wind_speed_10m :Double,
    val dailyy :String,
    val hourlyy:String,
    val weeklyy:String
)


//Now Retrofit can take JSON like:
//{
//    "latitude": 23.83,
//    "longitude": 91.28,
//    "current": {
//    "temperature_2m": 28.4,
//    "relative_humidity_2m": 75,
//    "wind_speed_10m": 12.5
//}
//}