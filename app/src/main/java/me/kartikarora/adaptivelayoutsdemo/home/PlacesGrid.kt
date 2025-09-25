package me.kartikarora.adaptivelayoutsdemo.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults.verticalArrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.kartikarora.adaptivelayoutsdemo.data.Place
import me.kartikarora.adaptivelayoutsdemo.data.SampleData.places
import me.kartikarora.adaptivelayoutsdemo.ui.theme.AdaptiveLayoutsDemoTheme

@Composable
fun PlacesGrid(
    places: List<Place>,
    onPlaceClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyVerticalGrid(
        modifier = modifier.padding(horizontal = 16.dp),
        contentPadding = contentPadding,
        columns = GridCells.Adaptive(minSize = 112.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(places) { place ->
            PlaceGridItem(place = place, onPlaceClick = { onPlaceClick(place.id) })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlacesGridPreview() {
    AdaptiveLayoutsDemoTheme {
        PlacesGrid(places = places, onPlaceClick = {})
    }
}