package com.rocketseat.nlw.nearby.ui.screen.home

import org.maplibre.android.geometry.LatLng
import com.rocketseat.nlw.nearby.data.model.Category
import com.rocketseat.nlw.nearby.data.model.Market


data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val markets: List<Market> = emptyList(),
    val marketLocations: List<LatLng> = emptyList()
)

