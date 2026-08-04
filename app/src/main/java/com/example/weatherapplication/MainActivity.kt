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
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           val navController = rememberNavController()

            NavHost(
                navController=navController,
                startDestination ="splashscreen"
            ) {
                composable("splashscreen") { SplashScreen(navController) }
                composable("mainscreen") { mainScreen() }
            }
        }
    }
}

@Composable
fun SplashScreen(navController: NavController) {
    Column(

        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        //horizontalAlignment=Alignment.Center
    ) {
        Box {
            Image(
                painter = painterResource(id = R.drawable.logo_splash),
                contentDescription = null
            )

        }
        LaunchedEffect(Unit) {
            delay(2000)
            navController.navigate("mainscreen") {
                popUpTo("splashscreen") {
                    inclusive = true
                } //removes the splash from the back stack so pressing back won’t return to it.
            }

        }
    }
}

@Composable
fun mainScreen(){

    Text("Welcome to Main Screen!", style = MaterialTheme.typography.headlineLarge)

}

    @Preview(showBackground=true)
    @Composable
    fun splashpreview(){
        SplashScreen(navController= rememberNavController())
    }
    @Preview(showBackground=true)
    @Composable
    fun smainpreview(){
        mainScreen()
    }