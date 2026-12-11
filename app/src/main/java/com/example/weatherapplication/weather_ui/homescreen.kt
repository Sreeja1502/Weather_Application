package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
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


@Composable
fun Homescreen(
    bottomNavController: NavController,
    weatherViewModel: WeatherViewModel
) {

    LaunchedEffect(Unit) {
        weatherViewModel.getWeather(
            latitude = 23.83,
            longitude = 91.28
        )
    }

    val weather by weatherViewModel.weather.collectAsState()

    WeatherBackground(
        temperature = weather?.current?.temperature_2m,
        humidity = weather?.current?.relative_humidity_2m
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "City",
                    style = TextStyle(
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(1.dp),
                    textAlign = TextAlign.Center,
                    color = Color.White
                )

                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Settings",
                    modifier = Modifier
                        .size(40.dp)
                        .padding(4.dp),
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.height(190.dp))

            // Main weather card
            Box(
                modifier = Modifier.size(380.dp, 160.dp),
                contentAlignment = Alignment.Center
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                       // .padding(1.dp),
                    shape = RoundedCornerShape(23.dp),
                    elevation = CardDefaults.cardElevation(1.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.22f),
                        contentColor = Color.White
                    )
                ) {

//                    Box(
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .padding(3.dp),
//                        contentAlignment = Alignment.TopStart
 //                  ) {

                        Column(
                            modifier = Modifier.fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.Center
                        ) {

                            Text(
                                text = if (weather != null) {
                                    "${weather!!.current.temperature_2m}°C"
                                } else {
                                    "Loading..."
                                },
                                //Modifier.padding(3.dp),
                                color = Color.White,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            if (weather != null) {

                                Text(
                                    text = "Humidity: ${weather!!.current.relative_humidity_2m}%",
                                    color = Color.White,
                                    fontSize = 16.sp
                                )

                                Text(
                                    text = "Wind: ${weather!!.current.wind_speed_10m} km/h",
                                    color = Color.White,
                                    fontSize = 16.sp
                                )
                            }
                        }
                   // }
                }
            }

            // Other Cities
            Column(
                modifier = Modifier.padding(3.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Other Cities",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        modifier = Modifier
                            .weight(3f)
                            .padding(1.dp),
                        color = Color.White
                    )

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add City",
                        modifier = Modifier
                            .padding(3.dp)
                            .size(37.dp)
                            .clickable {
                              bottomNavController.navigate(Screen.Search.route){
                                  launchSingleTop=true //prevents pushing a duplicate copy of a destination if it is already at the top of the back stack.
                              }
                            },
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                CityList()

                // Forecast navigation
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Today",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        ),
                        modifier = Modifier
                            .weight(3f)
                            .padding(1.dp),
                        color = Color.White
                    )

                    Text(
                        text = "7-day Forecasts",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif,
                            textDecoration = TextDecoration.Underline
                        ),
                        modifier = Modifier
                            .padding(1.dp)
                            .clickable {
                                bottomNavController.navigate(Screen.Forecast.route) {
                                    launchSingleTop = true
                                }
                            },
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                TimeList(
                    times = weather?.hourly?.time.orEmpty(),
                    temperatures = weather?.hourly?.temperature_2m.orEmpty()
                )

            }
        }
    }
}


@Composable
fun TimeList(times: List<String>,
             temperatures: List<Double>
) {

//    val cardList = listOf(
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34),
//        TimecardItem(32, 34)
//    )

    LazyRow(
        modifier = Modifier
            .height(178.dp)
            .padding(2.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {

        items(times.indices.take(8).toList()) { item ->

            Card(
                modifier = Modifier
                    .width(71.dp)
                    .fillMaxHeight(),
                    //.height(180.dp),
                shape = RoundedCornerShape(23.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.25f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(
                        text = times[item].substringAfter("T"),
                        color = Color.White
                    )
//                    Text("${item.time} AM", color = Color.White)
//                    Text("${item.temp} C", color = Color.White)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "${temperatures[item]}°C",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


// Other city card data
//data class CardItem(
//    val city: String,
//    val update: String
//)

@Composable
fun CityList() {

//    val cardList = listOf(
//        CardItem("a", "sites"),
//        CardItem("awd", "Isis"),
//        CardItem("after", "fess"),
//        CardItem("dicom", "sites"),
//        CardItem("noa", "sdks")
//    )
    val cities = listOf(
        "Agartala",
        "Kolkata",
        "Delhi",
        "Mumbai"
    )

    LazyRow(
        modifier = Modifier
            .height(95.dp)
            .padding(10.dp),
       // contentPadding = PaddingValues(14.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(cities) { city ->

            Card(
                modifier = Modifier
                    .width(115.dp)
                    .height(90.dp),
                shape = RoundedCornerShape(23.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.25f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    Text(
                        text=city,
                        color = Color.White,
                        fontWeight = FontWeight.Bold)

                    Text(
                        text="View weather",
                        color=Color.White)
                  //  Text(item.update, color = Color.White)
                }
            }
        }
    }
}


// Hourly weather card data
//data class TimecardItem(
//    val time: Int,
//    val temp: Int
//)


@Preview(showBackground = true)
@Composable
fun HomescreenPreview() {

    val repository = WeatherRepository(RetrofitInstance.api)

    val factory = WeatherViewModelFactory(repository)

    val weatherViewModel: WeatherViewModel = viewModel(
        factory = factory
    )

    Homescreen(
        rememberNavController(),
        weatherViewModel = weatherViewModel
    )
}