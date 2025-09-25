package me.kartikarora.adaptivelayoutsdemo.adaptive

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldRole
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldScope
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.kartikarora.adaptivelayoutsdemo.R
import me.kartikarora.adaptivelayoutsdemo.data.SampleData
import me.kartikarora.adaptivelayoutsdemo.details.HumidityDetails
import me.kartikarora.adaptivelayoutsdemo.details.TemperatureDetails
import me.kartikarora.adaptivelayoutsdemo.details.UvIndexDetails
import me.kartikarora.adaptivelayoutsdemo.details.WindDetails
import me.kartikarora.adaptivelayoutsdemo.home.PlacesList

@OptIn(ExperimentalMaterial3AdaptiveApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SecondaryPane(
    placeId: String?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val place = SampleData.places.find { it.id == placeId }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    if (place != null) {
        Scaffold(
            modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                LargeTopAppBar(
                    title = { Text(text = place?.name ?: "") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back)
                            )
                        }
                    },
                    scrollBehavior = scrollBehavior
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp),
                contentPadding = innerPadding
            ) {
                item { TemperatureDetails(place = place) }
                item { WindDetails(wind = place.wind) }
                item { UvIndexDetails(uvIndex = place.uvIndex) }
                item { HumidityDetails(humidity = place.humidity) }
            }
        }
    }
}