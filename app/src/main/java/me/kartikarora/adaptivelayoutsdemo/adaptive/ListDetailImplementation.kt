package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun ListDetailImplementation() {
    NavigableListDetailPaneScaffold(
        navigator = rememberListDetailPaneScaffoldNavigator(),
        listPane = {

        },
        detailPane = {

        }
    )
}