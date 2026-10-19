package com.example.weatherapplication.data.api

data class WeatherResponse(
    val latitude:Double,
    val longitude:Double,
    val current:CurrentWeather,
    val hourly :HourlyWeather,
    val daily:DailyWeather
)

data class CurrentWeather(
    val temperature_2m :Double,
    val relative_humidity_2m :Int,
    val wind_speed_10m :Double,
)
data class HourlyWeather(
    val time: List<String>,
    val temperature_2m: List<Double>
)
data class DailyWeather(
    val time: List<String>,
    val temperature_2m_max:List<Double>,
    val temperature_2m_min: List<Double>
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