package com.example.weatherapplication.weather_ui

import android.graphics.Paint
import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapplication.ui.theme.Typography

data class BottomNavitems(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun Homescreen (){

    Column (
        modifier = Modifier.fillMaxSize().padding(5.dp)
           // .background(color = Color.Black)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(5.dp),
            verticalAlignment=Alignment.CenterVertically, //these two lines r for equipostion visually of these 3 ui components
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = Icons.Outlined.ArrowBack,
                contentDescription = "return",
                modifier = Modifier.size(40.dp)
                    .padding(4.dp)
            )

            Text("City",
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

        Spacer(modifier = Modifier.height(190.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),

            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.width(320.dp)
                    .padding(3.dp)
                    .height(160.dp),
                shape = RoundedCornerShape(23.dp),
                elevation = CardDefaults.cardElevation(13.dp),
                colors = CardDefaults.cardColors(contentColor = Color.Transparent)
            ) {

            }
        }
        val itemslist = listOf(
            BottomNavitems(
                selectedIcon = Icons.Outlined.Home,
                unselectedIcon=Icons.Filled.Home
            ),
        BottomNavitems(
            selectedIcon = Icons.Outlined.Search,
            unselectedIcon=Icons.Filled.Search
        ),
        BottomNavitems(
            selectedIcon = Icons.Outlined.Settings,
            unselectedIcon=Icons.Filled.Settings
        ),
            BottomNavitems(
                selectedIcon = Icons.Outlined.AccountCircle,
                unselectedIcon=Icons.Filled.AccountCircle
            ),
        )
        var selecteditemindex by rememberSaveable{
            mutableStateOf(0)
        }

        Spacer(modifier=Modifier.height(20.dp))

        Surface (
            modifier=Modifier.fillMaxWidth(),
            color=MaterialTheme.colorScheme.background
        ){
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        itemslist.forEachIndexed { index, bottomNavitems ->
                            NavigationBarItem(
                                selected = selecteditemindex == index,  //???????????????????????????????
                                onClick = {
                                    selecteditemindex = index
                                },
                                icon = {
                                    Icon(
                                        imageVector =
                                            if (selecteditemindex == index)
                                                bottomNavitems.selectedIcon
                                            else bottomNavitems.unselectedIcon,
                                        contentDescription = null
                                    )
                                }
                            )
                        }

                    }
                }

            ){
                innerPadding->
                Column (modifier = Modifier.padding(innerPadding)) {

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
                                .padding(1.dp),

                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))

                    timeList()


                }
            }
        }
    }

}


data class cardItem(
    val city:String,
    val update:String
    )

@Composable
fun CityList(){
val CardList=listOf(
    cardItem("a","sdvfs"),
    cardItem("awd","vsfs"),
    cardItem("afwa","ffss"),
    cardItem("dcwa","fjtgs"),
    cardItem("noa","fsdcs")
)
LazyRow (
    modifier = Modifier.height(98.dp).padding(1.dp),
    contentPadding = PaddingValues(14.dp),
    horizontalArrangement = Arrangement.spacedBy(6.dp)
) {
    items(CardList){
        item->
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


data class timecardItem(
    val time :Int,
    val temp:Int
)

@Composable
fun timeList(){
    val CardListt=listOf(
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34),
        timecardItem(32,34)
       
    )
    LazyRow (
        modifier = Modifier.height(200.dp).padding(2.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(CardListt){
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
        Homescreen()
    }