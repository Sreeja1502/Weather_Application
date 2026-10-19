package com.example.weatherapplication.data.WeatherViewodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.data.api.WeatherResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository
): ViewModel() {
    private val _weather = MutableStateFlow<WeatherResponse?>(null) //initially null,mutable
    //The ViewModel should control the state.This is our observable state.

    //the UI only gets:
    val weather: StateFlow<WeatherResponse?> = _weather//which is read-only.

//    fun getWeather(
//        latitude:Double,
//        longitude:Double)
//    {
//
//        viewModelScope.launch {
//            try{                                                //testing
//                val result = repository.getCurrentWeather(
//                    latitude=latitude,
//                    longitude=longitude
//                )
//                _weather.value=result       //updates the StateFlow
//            }
//            catch (e:Exception){
//               e.printStackTrace()
//            }
//        }
//    }
//}


    fun getWeather(
        latitude: Double,
        longitude: Double
    ) {
        viewModelScope.launch {
            try {
                println("WEATHER: Starting API request")

                val result = repository.getCurrentWeather(
                    latitude = latitude,
                    longitude = longitude
                )

                println("WEATHER: API request successful")
                println("WEATHER: Temperature = ${result.current.temperature_2m}")

                _weather.value = result

            } catch (e: Exception) {
                println("WEATHER ERROR: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}