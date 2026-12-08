package com.example.weatherapplication.weather_ui

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModel
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModelFactory
import com.example.weatherapplication.data.api.RetrofitInstance


@Composable
fun MainScreen() {

    // Create the repository only once during this composition.
    // It continues using your existing Retrofit API instance.
    val repository = remember {
        WeatherRepository(RetrofitInstance.api)
    }

    // The factory is also remembered to avoid unnecessary recreation.
    val factory = remember(repository) {
        WeatherViewModelFactory(repository)
    }

    // Obtain the ViewModel using the existing repository and factory.
    val weatherViewModel: WeatherViewModel = viewModel(
        factory = factory
    )

    // Navigation controller manages all screens inside MainScreen.
    val bottomNavController = rememberNavController()


    Scaffold(

        // Transparent background allows the weather-dependent
        // background behind the Scaffold to remain visible.
        containerColor = Color.Transparent,

        // Persistent bottom navigation.
        bottomBar = {
            BottomNavigationBar(bottomNavController)
        }

    ) { innerPadding ->

        // Navigation graph connecting all existing screens.
        NavHost(

            navController = bottomNavController,

            startDestination = Screen.Home.route,

            modifier = Modifier.padding(innerPadding)

        ) {

            composable(Screen.Home.route) {

                Homescreen(
                    bottomNavController = bottomNavController,
                    weatherViewModel = weatherViewModel
                )
            }

            composable(Screen.Search.route) {
                SearchScreen(
                    navController = bottomNavController,
                    repository = repository
                )
            }

            composable(Screen.Saved.route) {

                SavedScreen(bottomNavController)
            }

            composable(Screen.Settings.route) {

                SettingScreen()
            }

            composable(Screen.Forecast.route) {
                ForecastScreen(
                    navController = bottomNavController,
                    weatherViewModel = weatherViewModel
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Mainpreview() {

    MainScreen()
}