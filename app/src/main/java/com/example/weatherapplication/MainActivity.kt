package com.example.weatherapplication

import android.graphics.Paint.Align
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.ui.theme.WeatherApplicationTheme
import com.example.weatherapplication.weather_ui.Homescreen
import com.example.weatherapplication.weather_ui.MainScreen
import com.example.weatherapplication.weather_ui.Screen
import com.example.weatherapplication.weather_ui.SearchScreen
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherApplicationTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination =Screen.Splash.route        //"splashscreen"
                ) {
                    composable(Screen.Splash.route) { SplashScreen(navController) }
                    composable(Screen.Main.route) { MainScreen() }
                }
            }
        }
    }
}

@Composable
fun SplashScreen(navController: NavController) {
    Column(

        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment=Alignment.CenterHorizontally
    ) {
        Box {
            Image(
                painter = painterResource(id = R.drawable.logo_splash),
                contentDescription = null
            )

        }
        LaunchedEffect(Unit) {
            delay(2000)
            navController.navigate(Screen.Main.route) {
                popUpTo(Screen.Splash.route) {
                    inclusive = true
                } //removes the splash from the back stack so pressing back won’t return to it.
            }

        }
    }
}


    @Preview(showBackground=true)
    @Composable
    fun splashpreview(){
        SplashScreen(navController= rememberNavController())
    }