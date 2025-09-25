package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.kartikarora.adaptivelayoutsdemo.R
import me.kartikarora.adaptivelayoutsdemo.data.SampleData
import me.kartikarora.adaptivelayoutsdemo.home.PlacesList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrimaryPane(
    onPlaceClick: (String) -> Unit, modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            MediumTopAppBar(title = { Text(stringResource(R.string.app_name)) })
        }
    ) { innerPadding ->
        PlacesList(
            places = SampleData.places,
            onPlaceClick = onPlaceClick,
            contentPadding = innerPadding
        )
    }
}