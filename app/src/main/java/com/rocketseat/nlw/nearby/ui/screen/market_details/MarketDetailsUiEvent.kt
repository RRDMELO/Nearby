package com.rocketseat.nlw.nearby.ui.screen.market_details

sealed class MarketDetailsUiEvent{
    data class onFetchRules(val marketId: String) : MarketDetailsUiEvent()
    data class onFetchCoupons(val qrCodeContent: String) : MarketDetailsUiEvent()
    data object onResetCoupon : MarketDetailsUiEvent()
}