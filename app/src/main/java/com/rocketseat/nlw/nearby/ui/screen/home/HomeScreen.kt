package com.rocketseat.nlw.nearby.ui.screen.home

import android.Manifest
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.rocketseat.nlw.nearby.data.model.Market
import com.rocketseat.nlw.nearby.data.model.mock.mockUserLocation
import com.rocketseat.nlw.nearby.ui.component.Market.NearbyMarketCardList
import com.rocketseat.nlw.nearby.ui.component.category.NearbyCategoryFilterChipList
import com.rocketseat.nlw.nearby.ui.component.home.MapLibreMapView
import com.rocketseat.nlw.nearby.ui.theme.Gray100
import com.rocketseat.nlw.nearby.ui.theme.NearbyTheme

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onEvent: (HomeUiEvent) -> Unit,
    onNavigateToMarketDetails: (Market) -> Unit = {}
) {
    val locationPermissionsState = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        )
    )
    LaunchedEffect(Unit) {
        locationPermissionsState.launchMultiplePermissionRequest()
    }
    val bottomSheetState = rememberBottomSheetScaffoldState()
    val configuration = LocalConfiguration.current

    var selectedMarketIndex by remember { mutableStateOf<Int?>(null) }
    var shouldRecenterCamera by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.marketLocations) {
        if (uiState.marketLocations.isNotEmpty()) {
            shouldRecenterCamera = true
        }
    }

    LaunchedEffect(Unit) {
        onEvent(HomeUiEvent.onFetchCategories)
    }
    BottomSheetScaffold(
        scaffoldState = bottomSheetState,
        sheetContainerColor = Gray100,
        sheetPeekHeight = configuration.screenHeightDp.dp * 0.5f,
        sheetShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        sheetContent = {
            if (!uiState.markets.isNullOrEmpty()) {
                NearbyMarketCardList(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(configuration.screenHeightDp.dp * 0.5f),
                    markets = uiState.markets,
                    onMarketClick = { market ->
                        val marketIndex = uiState.markets.indexOf(market)
                        if (marketIndex >= 0) {
                            @Suppress("ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE")
                            selectedMarketIndex = marketIndex
                        }
                        onNavigateToMarketDetails(market)
                    }
                )
            }
        },
        content = { padding ->
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                MapLibreMapView(
                    modifier = Modifier.fillMaxSize(),
                    hasLocationPermission = locationPermissionsState.allPermissionsGranted,
                    initialTarget = mockUserLocation,
                    initialZoom = 18.0,
                    marketLocations = uiState.marketLocations,
                    markets = uiState.markets,
                    selectedMarketIndex = selectedMarketIndex,
                    shouldRecenterCamera = shouldRecenterCamera,
                    onCameraRecentered = { shouldRecenterCamera = false },
                    onMarkerClick = { markerIndex ->
                        uiState.markets.getOrNull(markerIndex)?.let { market ->
                            onNavigateToMarketDetails(market)
                        }
                    }
                )

                if (!uiState.categories.isNullOrEmpty()) {
                    NearbyCategoryFilterChipList(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                            .align(Alignment.TopStart),
                        categories = uiState.categories,
                        onSelectedCategoryChanged = { selectedCategory ->
                            onEvent(HomeUiEvent.onFetchMarketsByCategory(categoryId = selectedCategory.id))
                        }
                    )
                }
            }
        }
    )
}


@Preview
@Composable
private fun HomeScreenPreview() {
    NearbyTheme {
        HomeScreen(uiState = HomeUiState(), onEvent = {},)
    }
}
