package com.rocketseat.nlw.nearby.ui.component.home

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.rocketseat.nlw.nearby.R
import com.rocketseat.nlw.nearby.data.model.Market
import com.rocketseat.nlw.nearby.data.model.mock.mockUserLocation
import com.rocketseat.nlw.nearby.ui.util.findSouthwestPoint
import com.rocketseat.nlw.nearby.ui.util.findnortheastPoint
import kotlinx.coroutines.delay
import org.maplibre.android.MapLibre
import org.maplibre.android.annotations.IconFactory
import org.maplibre.android.annotations.MarkerOptions
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.geometry.LatLngBounds
import org.maplibre.android.location.LocationComponentActivationOptions
import org.maplibre.android.location.modes.CameraMode
import org.maplibre.android.location.modes.RenderMode
import org.maplibre.android.maps.MapLibreMap
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style
import kotlin.math.roundToInt

@Composable
fun MapLibreMapView(
    modifier: Modifier = Modifier,
    hasLocationPermission: Boolean = false,
    initialTarget: LatLng? = null,
    initialZoom: Double = 1.0,
    marketLocations: List<LatLng>? = null,
    markets: List<Market>? = null,
    selectedMarketIndex: Int? = null,
    shouldRecenterCamera: Boolean = false,
    onCameraRecentered: () -> Unit = {},
    onMarkerClick: (Int) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val density = LocalDensity.current

    var maplibreMapInstance by remember {
        mutableStateOf<MapLibreMap?>(
            null
        )
    }

    LaunchedEffect(selectedMarketIndex) {
        if (selectedMarketIndex != null && maplibreMapInstance != null && !marketLocations.isNullOrEmpty()) {
            marketLocations.getOrNull(selectedMarketIndex)?.let { location ->
                val cameraPosition = CameraPosition.Builder()
                    .target(location)
                    .zoom(25.5)
                    .build()

                val cameraUpdate = CameraUpdateFactory.newCameraPosition(cameraPosition)
                maplibreMapInstance?.animateCamera(cameraUpdate, 800)
            }
        }
    }

    LaunchedEffect(marketLocations, markets, maplibreMapInstance) {
        if (maplibreMapInstance != null && !marketLocations.isNullOrEmpty() && !markets.isNullOrEmpty()) {
            maplibreMapInstance?.clear()

            val pinDrawable = ContextCompat.getDrawable(context, R.drawable.img_pin)
            val pinBitmap = pinDrawable?.let { drawable ->
                val sizePx = with(density) { 36.dp.toPx().roundToInt() }
                Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888).apply {
                    val canvas = Canvas(this)
                    drawable.setBounds(0, 0, sizePx, sizePx)
                    drawable.draw(canvas)
                }
            }

            val iconFactory = IconFactory.getInstance(context)
            val customIcon = pinBitmap?.let { iconFactory.fromBitmap(it) }

            marketLocations.forEachIndexed { index, location ->
                val markerOptions = MarkerOptions()
                    .position(location)
                    .title(markets.getOrNull(index)?.name ?: "")

                if (customIcon != null) {
                    markerOptions.icon(customIcon)
                }

                maplibreMapInstance?.addMarker(markerOptions)
            }

            maplibreMapInstance?.setOnMarkerClickListener { marker ->
                false
            }

            maplibreMapInstance?.setOnInfoWindowClickListener { marker ->
                val markerIndex = marketLocations.indexOfFirst { loc ->
                    loc.latitude == marker.position.latitude &&
                    loc.longitude == marker.position.longitude
                }
                if (markerIndex >= 0) {
                    onMarkerClick(markerIndex)
                }
                true
            }
        }
    }

    LaunchedEffect(shouldRecenterCamera, marketLocations) {
        if (shouldRecenterCamera && maplibreMapInstance != null && !marketLocations.isNullOrEmpty()) {
            delay(300)

            val allMarks = marketLocations + mockUserLocation
            val southwestPoint = findSouthwestPoint(allMarks)
            val northeastPoint = findnortheastPoint(allMarks)

            val bounds = LatLngBounds.Builder()
                .include(southwestPoint)
                .include(northeastPoint)
                .build()

            val cameraUpdate = CameraUpdateFactory.newLatLngBounds(bounds, 80)
            maplibreMapInstance?.animateCamera(cameraUpdate, 600)

            onCameraRecentered()
        }
    }

    val mapView = remember(context) {
        MapLibre.getInstance(context)

        MapView(context).apply {
            onCreate(null)
            getMapAsync { maplibreMap ->
                maplibreMapInstance = maplibreMap

                maplibreMap.setStyle(
                    Style.Builder()
                        .fromJson(
                            """
                            {
                              "version": 8,
                              "sources": {
                                "osm-tiles": {
                                  "type": "raster",
                                  "tiles": [
                                    "https://a.tile.openstreetmap.org/{z}/{x}/{y}.png",
                                    "https://b.tile.openstreetmap.org/{z}/{x}/{y}.png",
                                    "https://c.tile.openstreetmap.org/{z}/{x}/{y}.png"
                                  ],
                                  "tileSize": 256,
                                  "attribution": "© OpenStreetMap contributors"
                                }
                              },
                              "layers": [
                                {
                                  "id": "osm-tiles-layer",
                                  "type": "raster",
                                  "source": "osm-tiles",
                                  "minzoom": 0,
                                  "maxzoom": 19
                                }
                              ]
                            }
                            """.trimIndent()
                        )
                ) { _ ->
                    val target = initialTarget ?: LatLng(0.0, 0.0)
                    maplibreMap.cameraPosition = CameraPosition.Builder()
                        .target(target)
                        .zoom(25.5)
                        .build()

                    maplibreMap.addOnMapClickListener { point ->
                        false
                    }

                    maplibreMap.addOnMapLongClickListener { point ->
                        val currentZoom = maplibreMap.cameraPosition.zoom
                        val newZoom = currentZoom + 1.0

                        val cameraPosition = CameraPosition.Builder()
                            .target(point)
                            .zoom(newZoom)
                            .build()

                        val cameraUpdate = CameraUpdateFactory.newCameraPosition(cameraPosition)
                        maplibreMap.animateCamera(cameraUpdate, 300)

                        true
                    }
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    LaunchedEffect(hasLocationPermission, maplibreMapInstance) {
        if (hasLocationPermission && maplibreMapInstance != null) {
            maplibreMapInstance?.getStyle { style ->
                val locationComponent = maplibreMapInstance!!.locationComponent
                locationComponent.activateLocationComponent(
                    LocationComponentActivationOptions.builder(context, style).build()
                )
                locationComponent.isLocationComponentEnabled = true
                locationComponent.cameraMode = CameraMode.TRACKING
                locationComponent.renderMode = RenderMode.COMPASS
            }
        }
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> mapView.onStart()
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                Lifecycle.Event.ON_STOP -> mapView.onStop()
                Lifecycle.Event.ON_DESTROY -> mapView.onDestroy()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDestroy()
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier
    )
}

