package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.data.WeatherRepository
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModel
import com.example.weatherapplication.data.WeatherViewodel.WeatherViewModelFactory
import com.example.weatherapplication.data.api.RetrofitInstance
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale



@Composable
fun ForecastScreen(navController: NavController,
                   weatherViewModel: WeatherViewModel
) {
    val weather by weatherViewModel.weather.collectAsState()

    WeatherBackground(
        temperature = weather?.current?.temperature_2m,
        humidity = weather?.current?.relative_humidity_2m
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
            // .background(color = Color.Black)

        ) {
            //Top Bar
            Row(
              //  modifier = Modifier.fillMaxWidth(),
                // .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically  //these two lines r for equipostion visually of these 3 ui components
                // horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Go Back",
                        tint = Color.White
                        //modifier = Modifier.size(40.dp).padding(4.dp)
                    )
                }
//            Icon(
//                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                contentDescription = "return",
//                modifier = Modifier.size(40.dp)
//                    .padding(4.dp)
//                    .clickable{
//                        navController.popBackStack()
//                    }
//            )

                Text(
                    "7-Days Forecast",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
//                    style = TextStyle(
//                        fontSize = 30.sp,              // change size
//                        fontWeight = FontWeight.Bold,  // bold, light, medium etc.
//                        fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
//                    ),
//                    modifier = Modifier
//                        .//size(40.dp)   .
//                        weight(1f)    //better then size ,takes up required space efficiently in this way.but not good for visuls sometimes
//                        .padding(1.dp),
//                    textAlign = TextAlign.Center
                )
                //  Divider(modifier = Modifier.width(292.dp))
            }

            Spacer(modifier = Modifier.height(20.dp))

                if (weather == null) {

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        //Text(text = "Loading forecast...", color = Color.White, fontSize = 18.sp)
                        CircularProgressIndicator(color = Color.White)
                    }

                } else {

                    val dailyWeather = weather!!.daily

                    Text(
                        text = "Daily temperature",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(dailyWeather.time.indices.toList()) { index ->

                            val date = dailyWeather.time[index]

                            val formattedDate = try {
                                LocalDate.parse(date).format(
                                    DateTimeFormatter.ofPattern(
                                        "EEE, dd MMM",
                                        Locale.getDefault()
                                    )
                                )
                            } catch (e: Exception) {
                                date
                            }

                            ForecastCard(
                                date = formattedDate,
                                maxTemperature = dailyWeather.temperature_2m_max[index],
                                minTemperature = dailyWeather.temperature_2m_min[index]
                            )
                        }
                    }
                }
            }
        }
    }


    @Composable
    fun ForecastCard(
    date: String,
    maxTemperature: Double,
    minTemperature: Double
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.28f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = date,
                //fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.SemiBold

            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "↑ ${maxTemperature}°",
                    //fontSize = 16.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold

                )

                Text(
                    text = "↓ ${minTemperature}°",
                   // fontSize = 16.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ForecastscreenPreview() {

    val repository = WeatherRepository(RetrofitInstance.api)

    val factory = WeatherViewModelFactory(repository)

    val weatherViewModel: WeatherViewModel = viewModel(
        factory = factory
    )

    ForecastScreen(
        navController = rememberNavController(),
        weatherViewModel = weatherViewModel
    )
}