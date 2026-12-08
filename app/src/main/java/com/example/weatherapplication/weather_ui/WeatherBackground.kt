package com.example.weatherapplication.weather_ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun WeatherBackground(
    temperature: Double?,
    humidity: Int?,
    content: @Composable () -> Unit
) {

    // Select a gradient based on the current weather values.
    val gradientColors = when {
        temperature == null -> listOf(
            Color(0xFFB8C9E8),
            Color(0xFFD9DDF2),
            Color(0xFFE8DDF0)
        )

        temperature >= 32 -> listOf(
            Color(0xFFFFB36B),
            Color(0xFFFFD0A1),
            Color(0xFFFFE5C7)
        )

        temperature >= 25 && humidity != null && humidity >= 70 -> listOf(
            Color(0xFF76B7C5),
            Color(0xFFA8D5D5),
            Color(0xFFD4E9E2)
        )

        temperature >= 25 -> listOf(
            Color(0xFF82BCEB),
            Color(0xFFAED5F2),
            Color(0xFFDCEBFA)
        )

        else -> listOf(
            Color(0xFF829BCB),
            Color(0xFFB4C4E2),
            Color(0xFFE0E5F2)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = gradientColors
                )
            )
    ) {
        content()
    }
}