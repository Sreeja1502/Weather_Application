package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun MainScreen(){

    val bottomNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(bottomNavController)
          //  NavigationBar(bottomNavController)
        }
    ) {  innerPadding ->

        NavHost(
            navController = bottomNavController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                Homescreen(bottomNavController)
            }

            composable(Screen.Search.route) {
                SearchScreen(bottomNavController)
            }

            composable(Screen.Saved.route) {
                SavedScreen(bottomNavController)
            }

            composable(Screen.Settings.route) {
                SettingScreen()
            }

            composable(Screen.Forecast.route) {
                ForecastScreen(bottomNavController)
            }
        }

    }

}


@Preview(showBackground=true)
@Composable
fun mainpreview(){
    MainScreen()
}