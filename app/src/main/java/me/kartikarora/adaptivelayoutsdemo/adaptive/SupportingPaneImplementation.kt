package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.NavigableSupportingPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.material3.adaptive.navigation.rememberSupportingPaneScaffoldNavigator
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun SupportingPaneImplementation() {
    NavigableSupportingPaneScaffold(
        navigator = rememberSupportingPaneScaffoldNavigator(),
        mainPane = {

        },
        supportingPane = {

        }
    )
}