package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController

@Composable
fun SettingScreen() {

    var isCelsius by remember { mutableStateOf(true) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    val textColor = Color(0xFF26364A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Settings",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Customize your weather experience",
            fontSize = 14.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "PREFERENCES",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        SettingCard {

            SettingRow(
                icon = Icons.Default.Thermostat,
                title = "Temperature Unit",
                subtitle = if (isCelsius) "Celsius (°C)" else "Fahrenheit (°F)"
            ) {
                Switch(
                    checked = isCelsius,
                    onCheckedChange = { isCelsius = it }
                )
            }

            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))

            SettingRow(
                icon = Icons.Default.Notifications,
                title = "Notifications",
                subtitle = "Weather alerts and updates"
            ) {
                Switch(
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it }
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "ABOUT",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        SettingCard {

            SettingRow(
                icon = Icons.Default.Cloud,
                title = "Weather ++",
                subtitle = "Your personal weather companion"
            )

            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))

            SettingRow(
                icon = Icons.Default.Info,
                title = "App Version",
                subtitle = "Version 1.0"
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Made with ♥",
            modifier = Modifier.fillMaxWidth(),
            color = Color.Gray,
            fontSize = 13.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
private fun SettingCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.65f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 15.dp),
            content = content
        )
    }
}

@Composable
private fun SettingRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    action: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 17.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF547DA8),
            modifier = Modifier.size(25.dp)
        )

        Spacer(modifier = Modifier.width(15.dp))

        Column(modifier = Modifier.weight(1f)) {

            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF26364A),
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                color = Color.Gray,
                fontSize = 12.sp
            )
        }

        action()
    }
}

@Preview(showBackground = true)
@Composable
fun settingscreenPreiview(){
    SettingScreen()
}
