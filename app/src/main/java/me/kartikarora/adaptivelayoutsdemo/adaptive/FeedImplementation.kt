package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.NavigableSupportingPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import me.kartikarora.adaptivelayoutsdemo.details.DetailsScreen
import me.kartikarora.adaptivelayoutsdemo.home.HomeScreen

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun FeedImplementation() {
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