package com.example.weatherapplication.weather_ui

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Main : Screen("main")

    object Home : Screen("home")

    object Search : Screen("search")

    object Saved : Screen("saved")

    object Settings : Screen("settings")

    object Forecast : Screen("forecast")
}