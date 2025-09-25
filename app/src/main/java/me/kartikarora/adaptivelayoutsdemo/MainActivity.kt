package me.kartikarora.adaptivelayoutsdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import me.kartikarora.adaptivelayoutsdemo.details.DetailsScreen
import me.kartikarora.adaptivelayoutsdemo.home.HomeScreen
import me.kartikarora.adaptivelayoutsdemo.ui.theme.AdaptiveLayoutsDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdaptiveLayoutsDemoTheme {
                WeatherApp()
            }
        }
    }
}

@Composable
fun WeatherApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onPlaceClick = { placeId ->
                navController.navigate("details/$placeId")
            })
        }
        composable(
            route = "details/{placeId}",
            arguments = listOf(navArgument("placeId") { type = NavType.StringType })
        ) {
            DetailsScreen(
                placeId = it.arguments?.getString("placeId"),
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}