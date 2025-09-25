package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.SupportingPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.NavigableSupportingPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.material3.adaptive.navigation.rememberSupportingPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import me.kartikarora.adaptivelayoutsdemo.details.DetailsScreen
import me.kartikarora.adaptivelayoutsdemo.home.HomeScreen

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun SupportingPaneImplementation() {
    val navigator = rememberSupportingPaneScaffoldNavigator()
    val scope = rememberCoroutineScope()
    NavigableSupportingPaneScaffold(
        navigator = navigator,
        mainPane = {
            PrimaryPane(onPlaceClick = { placeId ->
                scope.launch {
                    navigator.navigateTo(SupportingPaneScaffoldRole.Supporting, placeId)
                }
            })
        },
        supportingPane = {
            val placeId = navigator.currentDestination?.contentKey as String?
            AnimatedPane {
                SecondaryPane(
                    placeId = placeId,
                    onBackClick = {
                        scope.launch {
                            navigator.navigateBack()
                        }
                    }
                )
            }
        }
    )
}