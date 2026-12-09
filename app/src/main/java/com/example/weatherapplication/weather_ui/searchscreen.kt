package com.example.weatherapplication.weather_ui

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController

import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.data.api.CityResult

import kotlinx.coroutines.launch


@Composable
fun SearchScreen(
    navController: NavController,
    repository: WeatherRepository
) {

    var query by remember { mutableStateOf("") }

    var cities by remember { mutableStateOf<List<CityResult>>(emptyList()) }

    var message by remember { mutableStateOf("") }

    var selectedWeather by remember { mutableStateOf<String?>(null) }

    var loading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    // Voice recognition updates the same query used by the search bar
    val startVoiceRecognition = rememberVoiceRecognitionLauncher {
        query = it
    }

    WeatherBackground(  //Your HomeScreen might have actual weather data, so it can pass values,
        temperature = null,//But SearchScreen doesn't need weather information just to display a gradient background.
        humidity = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
            // .background(color = Color.Black)

        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),

                verticalAlignment = Alignment.CenterVertically, //these two lines r for equipostion visually of these 3 ui components
                horizontalArrangement = Arrangement.SpaceBetween

            ) {

                //Search is a bottom navigation destination.generally don't need a back arrow on your four main tabs.
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "return",
                    modifier = Modifier
                        .size(40.dp)
                        .padding(4.dp)
                        .clickable {
                            navController.popBackStack()
                        }
                )

                Text(
                    "Search",
                    style = TextStyle(
                        fontSize = 25.sp,              // change size
                        fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                        fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
                    ),

                    modifier = Modifier.weight(1f)    //better then size ,takes up required space efficiently in this way.but not good for visuls sometimes
                        .padding(1.dp),

                    textAlign = TextAlign.Center
                )

                //  Divider(modifier = Modifier.width(292.dp))

                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "settings",
                    modifier = Modifier
                        .size(40.dp)
                        .padding(4.dp)
                )

            }


            Spacer(modifier = Modifier.height(20.dp))


            // Search bar with voice recognition
            Searchbar(
                query = query,
                onQueryChange = { query = it },
                onVoiceInput = { query = it },
                onVoiceClick = startVoiceRecognition
            )


            Spacer(modifier = Modifier.height(8.dp))


            // Search button: fetches matching cities using the repository
            Button(
                onClick = {

                    scope.launch {

                        loading = true
                        message = ""
                        selectedWeather = null
                        cities = emptyList()

                        try {

                            cities = repository.searchCities(query)
                                .results.orEmpty()

                            if (cities.isEmpty()) {
                                message = "No cities found"
                            }

                        } catch (e: Exception) {

                            message = "Something went wrong. Try again."

                        }

                        loading = false
                    }
                },

                enabled = query.isNotBlank() && !loading,

                modifier = Modifier.fillMaxWidth()

            ) {
                Text("Search")
            }


            Spacer(modifier = Modifier.height(8.dp))


            // Displays loading indicator while searching for cities
            if (loading) {
                CircularProgressIndicator()
            }


            // Displays error messages or search results information
            Text(message)


            // Displays the list of cities returned by the API
            LazyColumn {

                items(cities) { city ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .clickable {
                                // Fetches current weather when a city is selected
                                scope.launch {
                                    try {
                                        val weather =
                                            repository.getCurrentWeather(
                                                city.latitude,
                                                city.longitude
                                            )

                                        selectedWeather =
                                            "${city.name}: ${weather.current.temperature_2m} °C"

                                        message = ""

                                    } catch (e: Exception) {
                                        message = "Unable to load weather"

                                    }
                                }
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.35f) //- copy(alpha = 0.35f) → Makes the white background 35% opaque.
                                                                            // - The background behind the card becomes partially visible.
                        )

                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = city.name,
                                fontWeight = FontWeight.Bold
                            )

                            Text(city.country ?: "")

                        }
                    }
                }
            }


            // Displays the selected city's current temperature
            selectedWeather?.let {

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = it,
                    style = MaterialTheme.typography.titleLarge
                )
            }

        }
    }
}

// Search bar with voice input and text input
@Composable
fun Searchbar(
    query: String,
    onQueryChange: (String) -> Unit,
    onVoiceInput: (String) -> Unit,
    onVoiceClick: () -> Unit
) {

    OutlinedTextField(

        value = query,

        onValueChange = { onQueryChange(it) },

        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),

        label = { Text("Search here") },

        leadingIcon = {

            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search"
            )
        },

        shape = RoundedCornerShape(20.dp),

        singleLine = true,

        trailingIcon = {

            IconButton(
                onClick = {
                    // start recording or handle action
                    onVoiceClick()
                }
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Default.ExitToApp,
                    contentDescription = "Microphone"
                )
            }
        }
    )
}


// Launches Android's built-in voice recognition
@Composable
fun rememberVoiceRecognitionLauncher(
    onResult: (String) -> Unit
): () -> Unit {

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()

    ) { result ->

        if (result.resultCode == Activity.RESULT_OK) {

            val spokenText = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()

            spokenText?.let {
                onResult(it)
            }

        }
    }

    return {

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak now..."
            )
        }

        launcher.launch(intent)
    }
}