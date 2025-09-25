package me.kartikarora.adaptivelayoutsdemo.app

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import me.kartikarora.adaptivelayoutsdemo.R
import me.kartikarora.adaptivelayoutsdemo.adaptive.FeedImplementation
import me.kartikarora.adaptivelayoutsdemo.adaptive.ListDetailImplementation
import me.kartikarora.adaptivelayoutsdemo.adaptive.SupportingPaneImplementation
import me.kartikarora.adaptivelayoutsdemo.details.DetailsScreen
import me.kartikarora.adaptivelayoutsdemo.home.HomeScreen
import me.kartikarora.adaptivelayoutsdemo.ui.theme.AdaptiveLayoutsDemoTheme

@Composable
fun WeatherApp() {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val items = listOf(
        Pair(Icons.Default.Home, R.string.list_detail),
        Pair(Icons.Default.Person, R.string.supporting_pane),
        Pair(Icons.Default.Favorite, R.string.feed)
    )

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            items.forEachIndexed { index, _ ->
                val icon = items[index].first
                val labelRes = items[index].second
                item(
                    selected = selectedIndex == index,
                    onClick = { selectedIndex = index },
                    icon = {
                        Icon(
                            imageVector = icon,
                            contentDescription = stringResource(labelRes)
                        )
                    },
                    label = { Text(stringResource(labelRes)) }
                )
            }
        }
    ) {
        when (selectedIndex) {
            0 -> ListDetailImplementation()
            1 -> SupportingPaneImplementation()
            2 -> FeedImplementation()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherAppPreview() {
    AdaptiveLayoutsDemoTheme {
        WeatherApp()
    }
}