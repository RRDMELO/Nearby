package com.rocketseat.nlw.nearby.ui.route

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object Splash : Route

    @Serializable
    data object Welcome : Route

    @Serializable
    data object Home : Route

    @Serializable
    data object MarketDetails : Route

    @Serializable
    data object QRCodeScanner : Route
}
