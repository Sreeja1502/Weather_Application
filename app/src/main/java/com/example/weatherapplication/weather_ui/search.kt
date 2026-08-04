package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowBack
//import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(5.dp)
        // .background(color = Color.Black)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically, //these two lines r for equipostion visually of these 3 ui components
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = Icons.Outlined.ArrowBack,
                contentDescription = "return",
                modifier = Modifier.size(40.dp)
                    .padding(4.dp)
            )

            Text(
                "Search",
                style = TextStyle(
                    fontSize = 25.sp,              // change size
                    fontWeight = FontWeight.Bold,  // bold, light, medium etc.
                    fontFamily = FontFamily.Serif  // SansSerif, Monospace, or custom
                ),
                modifier = Modifier.//size(40.dp)   .
                weight(1f)    //better then size ,takes up required space efficiently in this way.but not good for visuls sometimes
                    .padding(1.dp),
                textAlign = TextAlign.Center
            )
            //  Divider(modifier = Modifier.width(292.dp))
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "settings",
                modifier = Modifier.size(40.dp)
                    .padding(4.dp)
            )
        }

        Spacer(modifier=Modifier.height(20.dp))

       searchbar()
    }
}

@Composable
fun searchbar(){

   var query by remember { mutableStateOf("") } //set ,get value import

    OutlinedTextField(
        value = query,
        onValueChange = {query=it},
        modifier=Modifier.fillMaxWidth().padding(4.dp),
        label={Text("Search here")},
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search"
            )
        },

        shape = RoundedCornerShape(20.dp),
        singleLine=true,
        trailingIconButton ={
           IconButton (
               onClick = {
                   //start recording
               }->Unit
           )
        {
            Icon(
                imageVector = Icons.Default.Mic,
                contentDescription = "Microphone"
            )
        }
    )

}
}

@Preview(showBackground = true)
@Composable
fun searchscreenPreiview(){
    SearchScreen()
}
