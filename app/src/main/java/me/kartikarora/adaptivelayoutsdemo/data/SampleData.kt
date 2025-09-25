package me.kartikarora.adaptivelayoutsdemo.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WbSunny

object SampleData {
    val places = listOf(
        Place(
            id = "new-york",
            name = "New York",
            currentTemp = "16°C",
            lowTemp = "12°C",
            highTemp = "20°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(12, 20),
            wind = Wind(speed = 10, hourlySpeed = generateHourlyData(5, 15)),
            uvIndex = UvIndex(current = 3, range = 0..11),
            humidity = 60
        ),
        Place(
            id = "london",
            name = "London",
            currentTemp = "12°C",
            lowTemp = "8°C",
            highTemp = "15°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(8, 15),
            wind = Wind(speed = 12, hourlySpeed = generateHourlyData(8, 18)),
            uvIndex = UvIndex(current = 2, range = 0..11),
            humidity = 70
        ),
        Place(
            id = "tokyo",
            name = "Tokyo",
            currentTemp = "22°C",
            lowTemp = "18°C",
            highTemp = "25°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(18, 25),
            wind = Wind(speed = 8, hourlySpeed = generateHourlyData(5, 12)),
            uvIndex = UvIndex(current = 7, range = 0..11),
            humidity = 65
        ),
        Place(
            id = "sydney",
            name = "Sydney",
            currentTemp = "25°C",
            lowTemp = "20°C",
            highTemp = "28°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(20, 28),
            wind = Wind(speed = 15, hourlySpeed = generateHourlyData(10, 20)),
            uvIndex = UvIndex(current = 9, range = 0..11),
            humidity = 55
        ),
        Place(
            id = "paris",
            name = "Paris",
            currentTemp = "18°C",
            lowTemp = "14°C",
            highTemp = "22°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(14, 22),
            wind = Wind(speed = 9, hourlySpeed = generateHourlyData(6, 14)),
            uvIndex = UvIndex(current = 4, range = 0..11),
            humidity = 68
        ),
        Place(
            id = "beijing",
            name = "Beijing",
            currentTemp = "20°C",
            lowTemp = "15°C",
            highTemp = "25°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(15, 25),
            wind = Wind(speed = 7, hourlySpeed = generateHourlyData(4, 10)),
            uvIndex = UvIndex(current = 6, range = 0..11),
            humidity = 50
        ),
        Place(
            id = "cairo",
            name = "Cairo",
            currentTemp = "28°C",
            lowTemp = "22°C",
            highTemp = "32°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(22, 32),
            wind = Wind(speed = 6, hourlySpeed = generateHourlyData(3, 9)),
            uvIndex = UvIndex(current = 10, range = 0..11),
            humidity = 40
        ),
        Place(
            id = "rio-de-janeiro",
            name = "Rio de Janeiro",
            currentTemp = "30°C",
            lowTemp = "25°C",
            highTemp = "35°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(25, 35),
            wind = Wind(speed = 11, hourlySpeed = generateHourlyData(7, 16)),
            uvIndex = UvIndex(current = 11, range = 0..11),
            humidity = 75
        ),
        Place(
            id = "dubai",
            name = "Dubai",
            currentTemp = "35°C",
            lowTemp = "30°C",
            highTemp = "40°C",
            icon = Icons.Default.Thermostat,
            hourlyTemp = generateHourlyData(30, 40),
            wind = Wind(speed = 13, hourlySpeed = generateHourlyData(9, 19)),
            uvIndex = UvIndex(current = 11, range = 0..11),
            humidity = 30
        ),
        Place(
            id = "moscow",
            name = "Moscow",
            currentTemp = "10°C",
            lowTemp = "5°C",
            highTemp = "15°C",
            icon = Icons.Default.AcUnit,
            hourlyTemp = generateHourlyData(5, 15),
            wind = Wind(speed = 14, hourlySpeed = generateHourlyData(10, 20)),
            uvIndex = UvIndex(current = 1, range = 0..11),
            humidity = 80
        ),
        Place(
            id = "rome",
            name = "Rome",
            currentTemp = "22°C",
            lowTemp = "18°C",
            highTemp = "28°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(18, 28),
            wind = Wind(speed = 7, hourlySpeed = generateHourlyData(4, 11)),
            uvIndex = UvIndex(current = 8, range = 0..11),
            humidity = 60
        ),
        Place(
            id = "istanbul",
            name = "Istanbul",
            currentTemp = "24°C",
            lowTemp = "20°C",
            highTemp = "28°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(20, 28),
            wind = Wind(speed = 10, hourlySpeed = generateHourlyData(7, 15)),
            uvIndex = UvIndex(current = 7, range = 0..11),
            humidity = 65
        ),
        Place(
            id = "mumbai",
            name = "Mumbai",
            currentTemp = "32°C",
            lowTemp = "28°C",
            highTemp = "35°C",
            icon = Icons.Default.Thermostat,
            hourlyTemp = generateHourlyData(28, 35),
            wind = Wind(speed = 11, hourlySpeed = generateHourlyData(8, 16)),
            uvIndex = UvIndex(current = 10, range = 0..11),
            humidity = 85
        ),
        Place(
            id = "buenos-aires",
            name = "Buenos Aires",
            currentTemp = "28°C",
            lowTemp = "22°C",
            highTemp = "32°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(22, 32),
            wind = Wind(speed = 13, hourlySpeed = generateHourlyData(9, 18)),
            uvIndex = UvIndex(current = 9, range = 0..11),
            humidity = 70
        ),
        Place(
            id = "shanghai",
            name = "Shanghai",
            currentTemp = "26°C",
            lowTemp = "22°C",
            highTemp = "30°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(22, 30),
            wind = Wind(speed = 9, hourlySpeed = generateHourlyData(6, 13)),
            uvIndex = UvIndex(current = 8, range = 0..11),
            humidity = 75
        ),
        Place(
            id = "mexico-city",
            name = "Mexico City",
            currentTemp = "24°C",
            lowTemp = "18°C",
            highTemp = "28°C",
            icon = Icons.Default.WbSunny,
            hourlyTemp = generateHourlyData(18, 28),
            wind = Wind(speed = 5, hourlySpeed = generateHourlyData(2, 8)),
            uvIndex = UvIndex(current = 11, range = 0..11),
            humidity = 50
        ),
        Place(
            id = "seoul",
            name = "Seoul",
            currentTemp = "20°C",
            lowTemp = "15°C",
            highTemp = "25°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(15, 25),
            wind = Wind(speed = 8, hourlySpeed = generateHourlyData(5, 12)),
            uvIndex = UvIndex(current = 7, range = 0..11),
            humidity = 70
        ),
        Place(
            id = "lagos",
            name = "Lagos",
            currentTemp = "30°C",
            lowTemp = "25°C",
            highTemp = "32°C",
            icon = Icons.Default.Thermostat,
            hourlyTemp = generateHourlyData(25, 32),
            wind = Wind(speed = 10, hourlySpeed = generateHourlyData(7, 15)),
            uvIndex = UvIndex(current = 11, range = 0..11),
            humidity = 80
        ),
        Place(
            id = "chicago",
            name = "Chicago",
            currentTemp = "15°C",
            lowTemp = "10°C",
            highTemp = "20°C",
            icon = Icons.Default.Cloud,
            hourlyTemp = generateHourlyData(10, 20),
            wind = Wind(speed = 14, hourlySpeed = generateHourlyData(10, 20)),
            uvIndex = UvIndex(current = 4, range = 0..11),
            humidity = 65
        ),
        Place(
            id = "toronto",
            name = "Toronto",
            currentTemp = "14°C",
            lowTemp = "10°C",
            highTemp = "18°C",
            icon = Icons.Default.AcUnit,
            hourlyTemp = generateHourlyData(10, 18),
            wind = Wind(speed = 13, hourlySpeed = generateHourlyData(9, 18)),
            uvIndex = UvIndex(current = 3, range = 0..11),
            humidity = 70
        )
    )

    private fun generateHourlyData(min: Int, max: Int): List<Pair<String, Int>> {
        val data = mutableListOf<Pair<String, Int>>()
        val hours = listOf(
            "12am", "1am", "2am", "3am", "4am", "5am", "6am", "7am", "8am", "9am", "10am", "11am",
            "12pm", "1pm", "2pm", "3pm", "4pm", "5pm", "6pm", "7pm", "8pm", "9pm", "10pm", "11pm"
        )
        for (hour in hours) {
            data.add(hour to (min..max).random())
        }
        return data
    }
}