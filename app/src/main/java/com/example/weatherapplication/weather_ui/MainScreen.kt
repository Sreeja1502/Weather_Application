package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModel
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModelFactory
import com.example.weatherapplication.data.api.RetrofitInstance
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(){

    //depedency chain - 3 lines ->now weatherViewModel
    //is available inside MainScreen.
    val repository =WeatherRepository(RetrofitInstance.api)
    val factory = WeatherViewModelFactory(repository)
    val weatherviewmodel :WeatherViewModel = viewModel(factory=factory)


//     LaunchedEffect(Unit) {
//         weatherviewmodel.getWeather(
//             latitude = 23.83,
//             longitude = 91.28
//         )
//     }

    val bottomNavController = rememberNavController()

    Scaffold(
//        bottomBar = {
//            Text(
//                text = "BOTTOM BAR TEST",
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.Red)
//                    .padding(20.dp),
//                color = Color.White
//            )
     //   }
        bottomBar = {
            BottomNavigationBar(bottomNavController)
            Text(
                text = "BOTTOM BAR TEST",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Red)
                    .padding(20.dp),
                color = Color.White
            )
            //NavigationBar(bottomNavController)
        }
    ) {  innerPadding ->
//Navigation Graph
        NavHost(
            navController = bottomNavController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                Homescreen(bottomNavController=bottomNavController,
                    weatherViewModel = weatherviewmodel)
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
fun Mainpreview(){
    MainScreen()
}