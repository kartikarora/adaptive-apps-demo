package me.kartikarora.adaptivelayoutsdemo.data

import androidx.compose.ui.graphics.vector.ImageVector

data class Place(
    val id: String,
    val name: String,
    val currentTemp: String,
    val lowTemp: String,
    val highTemp: String,
    val icon: ImageVector,
    val hourlyTemp: List<Pair<String, Int>>,
    val wind: Wind,
    val uvIndex: UvIndex,
    val humidity: Int
)