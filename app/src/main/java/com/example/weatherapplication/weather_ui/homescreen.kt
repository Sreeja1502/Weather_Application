package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun Homescreen (bottomNavController: NavController,
                weatherViewModel: WeatherViewModel){

    LaunchedEffect(Unit) {
        weatherViewModel.getWeather(
            latitude = 23.83,
            longitude = 91.28
        )
    }
    val weather by weatherViewModel.weather.collectAsState() //collectAsState() converts that Flow into Compose-observable state.

    Column (
        modifier = Modifier.fillMaxSize().padding(5.dp)
           // .background(color = Color.Black)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(5.dp),
            verticalAlignment=Alignment.CenterVertically, //these two lines r for equal position visually of these 3 ui components
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
//            Icon(
//                imageVector = Icons.Outlined.ArrowBack,
//                contentDescription = "return",
//                modifier = Modifier.size(40.dp)
//                    .padding(4.dp)
//            )

            Text("City",
                style = TextStyle(
                fontSize = 30.sp,              // change size
                fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
            ),
                modifier = Modifier.//size(40.dp)   .
                weight(1f)    //better then size ,takes up required space efficiently in this way.but not good for visuals sometimes
                    .padding(1.dp),
                textAlign= TextAlign.Center
            )
          //  Divider(modifier = Modifier.width(292.dp))
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "settings",
                modifier = Modifier.size(40.dp)
                    .padding(4.dp)
            )
        }

        Spacer(modifier = Modifier.height(190.dp))

        Box(
            modifier = Modifier.size(380.dp,160.dp) ,

            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.width(380.dp)
                    .height(160.dp)
                    .padding(1.dp),
                shape = RoundedCornerShape(23.dp),
                elevation = CardDefaults.cardElevation(3.dp),
                colors = CardDefaults.cardColors(
                    containerColor=Color.Transparent,
                    contentColor = Color.Black)
            ) {
               Box(
                    modifier = Modifier.fillMaxSize().padding(3.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Text(
                        text = if (weather != null) {
                            "${weather!!.current.temperature_2m}°C"
                        } else {
                            "Loading..."
                        },
                        color=Color.Black,
                        fontSize = 25.sp,
                       modifier = Modifier.padding(2.dp)//size(39.dp)
//                            .background(color = Color.White)


                    )
                }
            }
        }

                Column (modifier = Modifier.padding(3.dp)) {

                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Other Cities",
                            style = TextStyle(
                                fontSize = 15.sp,              // change size
                                fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                                fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
                            ),
                            modifier = Modifier.weight(3f)//better then size ,takes up required space efficiently in this way
                            .padding(1.dp),
                        )
                        Icon(
                            imageVector =Icons.Default.Add,
                            contentDescription="Add",
                            modifier = Modifier.padding(3.dp)
                                .size(37.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))

                    CityList()

                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween   // ✅ pushes them apart
                    ) {
                        Text(
                            text = "Today",
                            style = TextStyle(
                                fontSize = 15.sp,              // change size
                                fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                                fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
                            ),
                            modifier = Modifier.weight(3f)
                                .padding(1.dp),
                        )

                        Text("7-day ForeCasts",
                            style = TextStyle(
                                fontSize = 15.sp,              // change size
                                fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                                fontFamily = FontFamily.Serif , // SansSerif, Monospace, or custom
                                textDecoration = TextDecoration.Underline
                            ),
                            modifier = Modifier//.weight(3f)
                                .padding(1.dp)
                                .clickable{
                                    bottomNavController.navigate(Screen.Forecast.route){
                                        launchSingleTop=true
                                    }
                                }

                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))

                    TimeList()


                }
        }
}


data class CardItem(
    val city:String,
    val update:String
    )

@Composable
fun CityList(){
val cardList=listOf(
    CardItem("a","sites"),
    CardItem("awd","Isis"),
    CardItem("after","fess"),
    CardItem("dicom","sites"),
    CardItem("noa","sdks")
)
LazyRow (
    modifier = Modifier.height(98.dp).padding(1.dp),
    contentPadding = PaddingValues(14.dp),
    horizontalArrangement = Arrangement.spacedBy(6.dp)
) {
    items(cardList){
        item->
        //Glass
        Card(
            modifier = Modifier.width(125.dp).height(95.dp),
            shape = RoundedCornerShape(23.dp)
        ){
            Column(
                modifier = Modifier.padding(8.dp)
            ){
                Text(item.city)
                Text(item.update)
            }
        }
    }
}
}

//@Composable
//fun GlassCard(modifier: Modifier=Modifier, shape: RoundedCornerShape, content: () -> Unit) {
//
//}


data class TimecardItem(
    val time :Int,
    val temp:Int
)

@Composable
fun TimeList(){
    val cardList=listOf(
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34),
        TimecardItem(32,34)
       
    )
    LazyRow (
        modifier = Modifier.height(200.dp).padding(2.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(cardList){
                item->
            Card(
                modifier = Modifier.width(71.dp).height(180.dp),
                shape = RoundedCornerShape(23.dp)
            ){
                Column(
                    modifier = Modifier.padding(8.dp)
                ){
                    Text("${item.time} AM")
                    Text("${item.temp} C")

                }
            }
        }
    }
}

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