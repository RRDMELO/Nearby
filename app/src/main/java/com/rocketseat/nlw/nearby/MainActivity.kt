package com.rocketseat.nlw.nearby

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.rocketseat.nlw.nearby.data.model.Market
import com.rocketseat.nlw.nearby.ui.screen.home.HomeScreen
import com.rocketseat.nlw.nearby.ui.screen.home.HomeViewModel
import com.rocketseat.nlw.nearby.ui.screen.market_details.MarketDetailsScreen
import com.rocketseat.nlw.nearby.ui.screen.market_details.MarketDetailsViewModel
import com.rocketseat.nlw.nearby.ui.route.Route
import com.rocketseat.nlw.nearby.ui.screen.market_details.MarketDetailsUiEvent
import com.rocketseat.nlw.nearby.ui.screen.qrcode_scanner.QRCodeScannerScreen
import com.rocketseat.nlw.nearby.ui.screen.splash.SplashScreen
import com.rocketseat.nlw.nearby.ui.screen.welcome.WelcomeScreen
import com.rocketseat.nlw.nearby.ui.theme.NearbyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NearbyTheme {
                val navController = rememberNavController()

                val homeViewModel by viewModels<HomeViewModel>()
                val homeUiState by homeViewModel.uiState.collectAsStateWithLifecycle()

                val marketDetailsViewModel by viewModels<MarketDetailsViewModel>()
                val marketDetailsUiState by marketDetailsViewModel.uiState.collectAsStateWithLifecycle()


                NavHost(
                    navController = navController,
                    startDestination = Route.Splash
                ) {
                    composable<Route.Splash> {
                        SplashScreen(
                            onNavigateToWelcome = {
                                navController.navigate(Route.Welcome)
                            }
                        )
                    }
                    composable<Route.Welcome> {
                        WelcomeScreen(
                            onNavigateToHome = {
                                navController.navigate(Route.Home)
                            }
                        )
                    }


                    composable<Route.Home> {
                        HomeScreen(
                            uiState = homeUiState,
                            onEvent = homeViewModel::onEvent,
                            onNavigateToMarketDetails = { selectedMarket ->
                                navController.navigate(selectedMarket)
                            },
                        )
                    }
//                    composable<Route.MarketDetails> {
//                        MarketDetailsScreen(market = mockMarkets.first())
                    composable<Market> {
                        val selectedMarket = it.toRoute<Market>()
                        MarketDetailsScreen(
                            market = selectedMarket,
                            uiState = marketDetailsUiState,
                            onEvent = marketDetailsViewModel::onEvent,
                            onNavigateBack = {
                                navController.popBackStack()
                            },
                            onNavigateToQRCodeScanner = {
                                navController.navigate(Route.QRCodeScanner)
                            }
                        )
                    }
                    composable<Route.QRCodeScanner> {
                        QRCodeScannerScreen(onCompletedScan = { qrCodeContent ->
                            if (qrCodeContent.isNotEmpty()) {
                                marketDetailsViewModel.onEvent(
                                    MarketDetailsUiEvent.onFetchCoupons(
                                        qrCodeContent = qrCodeContent
                                    )
                                )
                            }
                            navController.popBackStack()
                        }
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    NearbyTheme {}
}
