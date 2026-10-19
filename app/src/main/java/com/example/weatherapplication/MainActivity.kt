package com.example.weatherapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.data.api.RetrofitInstance
import com.example.weatherapplication.ui.theme.WeatherApplicationTheme
import com.example.weatherapplication.weather_ui.MainScreen
import com.example.weatherapplication.weather_ui.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch




class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WeatherApplicationTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Splash.route,
                    modifier = Modifier.fillMaxSize()
                ) {

                    composable(Screen.Splash.route) {
                        SplashScreen(navController)
                    }

                    composable(Screen.Main.route) {
                        MainScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(2000)

        navController.navigate(Screen.Main.route) {
            popUpTo(Screen.Splash.route) {
                inclusive = true
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_splash),
            contentDescription = "Weather application logo"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashPreview() {
    WeatherApplicationTheme {
        SplashScreen(navController = rememberNavController())
    }
}


//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//
//        //We're testing whether our API → Retrofit → Kotlin pipeline works.
//        lifecycleScope.launch {
//
//            try {
//
//                val weather = RetrofitInstance.api.getweather(
//                    latitude = 23.83,
//                    longitude = 91.28,
//                    current = "temperature_2m,relative_humidity_2m,wind_speed_10m",
//                   hourly = "temperature_2m",
//                    daily = "temperature_2m_max,temperature_2m_min",
//                    timezone = "auto"
//                )
//
//                Log.d("WEATHER_TEST", "Temperature = ${weather.current.temperature_2m}")
//                Log.d("WEATHER_TEST", "Humidity = ${weather.current.relative_humidity_2m}")
//                Log.d("WEATHER_TEST", "Wind = ${weather.current.wind_speed_10m}")
//
//            } catch (e: Exception) {
//
//                Log.e("WEATHER_TEST", "API ERROR", e)
//
//            }
//        }
//
//


//        enableEdgeToEdge()
//        setContent {
//            WeatherApplicationTheme {
//                val navController = rememberNavController()
//
//                NavHost(
//                    navController = navController,
//                    startDestination =Screen.Splash.route        //"splashscreen"
//                ) {
//                    composable(Screen.Splash.route) { SplashScreen(navController) }
//                    composable(Screen.Main.route) { MainScreen() }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun SplashScreen(navController: NavController) {
//    Column(
//
//        modifier = Modifier.padding(16.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment=Alignment.CenterHorizontally
//    ) {
//        Box {
//            Image(
//                painter = painterResource(id = R.drawable.logo_splash),
//                contentDescription = null
//            )
//
//        }
//        LaunchedEffect(Unit) {
//            delay(2000)
//            navController.navigate(Screen.Main.route) {
//                popUpTo(Screen.Splash.route) {
//                    inclusive = true
//                } //removes the splash from the back stack so pressing back won’t return to it.
//            }
//
//        }
//    }
//}
//
//
//    @Preview(showBackground=true)
//    @Composable
//    fun Splashpreview(){
//        SplashScreen(navController= rememberNavController())
//    }