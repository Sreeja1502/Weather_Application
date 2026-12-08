package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable
fun ForecastScreen(navController: NavController) {
    Column (
        modifier = Modifier.fillMaxSize().padding(5.dp)
        // .background(color = Color.Black)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(5.dp),
            verticalAlignment= Alignment.CenterVertically, //these two lines r for equipostion visually of these 3 ui components
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Return",
                    modifier = Modifier.size(40.dp).padding(4.dp)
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

            Text("7 Days",
                style = TextStyle(
                    fontSize = 30.sp,              // change size
                    fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                    fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
                ),
                modifier = Modifier.//size(40.dp)   .
                weight(1f)    //better then size ,takes up required space efficiently in this way.but not good for visuls sometimes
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

        Spacer(modifier = Modifier.height(50.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),

            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.width(360.dp)
                    .padding(3.dp)
                    .height(200.dp),
                shape = RoundedCornerShape(23.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(contentColor = Color.Transparent)
            ) {

            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun ForecastscreenPreview(){
    ForecastScreen(rememberNavController())
}
