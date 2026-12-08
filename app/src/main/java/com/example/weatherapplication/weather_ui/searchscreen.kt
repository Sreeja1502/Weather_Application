package com.example.weatherapplication.weather_ui

//import androidx.compose.material.icons.filled.Mic

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun SearchScreen(navController: NavController) {

    var query by remember { mutableStateOf("") }

    val startVoiceRecognition = rememberVoiceRecognitionLauncher {
        query = it
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp)
        // .background(color = Color.Black)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically, //these two lines r for equipostion visually of these 3 ui components
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            //Search is a bottom navigation destination.generally don't need a back arrow on your four main tabs.
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "return",
                modifier = Modifier.size(40.dp)
                    .padding(4.dp)
                    .clickable{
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

       searchbar(onVoiceInput ={
           // Do something with the recognized speech
           // For example, update your query or trigger a search
           SpokenText -> println("$SpokenText")
       })
    }
}

@Composable
fun searchbar(onVoiceInput: (String)->Unit){

   var query by remember { mutableStateOf("") } //set ,get value import

    val startVoiceRecognition=rememberVoiceRecognitionLauncher{
        result->
        query =result
        onVoiceInput(result)
    }
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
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
                    startVoiceRecognition()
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


@Composable
fun rememberVoiceRecognitionLauncher(onResult: (String)->Unit):()->Unit {
    val launcher= rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) {
        result->
        if(result.resultCode == Activity.RESULT_OK){
            val spokenText = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
            spokenText?.let { onResult(it) }

        }
    }
return {
    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )
        putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...")
    }
    launcher.launch(intent)
}
}

@Preview(showBackground = true)
@Composable
fun searchscreenPreiview(){
    SearchScreen(rememberNavController())
}
