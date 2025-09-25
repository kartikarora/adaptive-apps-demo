package me.kartikarora.adaptivelayoutsdemo.data

data class Wind(
    val speed: Int,
    val hourlySpeed: List<Pair<String, Int>>
)