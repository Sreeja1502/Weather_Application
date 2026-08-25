package com.example.weatherapplication.data.WeatherViewodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapplication.data.WeatherRepository

class WeatherViewModelFactory (
    private val repository: WeatherRepository
):ViewModelProvider.Factory{

    override fun <T:ViewModel> create(
        modelClass: Class<T>
    ):T {
        if(modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WeatherViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown VIewModel CLass")
    }
}
//technically could

//val viewModel = WeatherViewModel(
//    WeatherRepository(
//        RetrofitInstance.api
//    )
//)