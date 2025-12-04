package com.rocketseat.nlw.nearby.ui.screen.home

sealed class HomeUiEvent {
    data object onFetchCategories : HomeUiEvent()
    data object onFetchMarkets : HomeUiEvent()
    data class onFetchMarketsByCategory(val categoryId: String) : HomeUiEvent()

}