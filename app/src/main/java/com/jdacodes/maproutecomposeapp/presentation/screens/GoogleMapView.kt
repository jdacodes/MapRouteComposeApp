package com.jdacodes.maproutecomposeapp.presentation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberUpdatedMarkerState
import com.jdacodes.maproutecomposeapp.R
import com.jdacodes.maproutecomposeapp.presentation.components.SimulateCarMovement
import com.jdacodes.maproutecomposeapp.presentation.utils.MapUtils

/**
 * A Composable function that displays a Google Map with a pickup and drop location,
 * along with a polyline route connecting these locations.
 *
 * The map is initially centered between the pickup and drop locations with an animated camera movement.
 * Markers are added at both the pickup and drop locations, and the polyline route is drawn between them.
 * Each segment of the polyline is color-interpolated from bright yellow (pickup end) to black (drop end).
 *
 * This composable also includes the functionality to simulate the movement of a car along the route.
 * The car is represented by a custom icon, and its position updates in real-time based on the polyline's path.
 *
 * @param pickupLocation The geographical location (LatLng) of the pickup point.
 * @param dropLocation The geographical location (LatLng) of the drop point.
 * @param routePolyline A list of LatLng coordinates representing the route between the pickup and drop locations.
 */
@Composable
fun GoogleMapView(
    pickupLocation: LatLng,
    dropLocation: LatLng,
    routePolyline: List<LatLng>
) {
    val context = LocalContext.current

    // Camera position state to manage map's camera (center, zoom, bearing, tilt)
    val cameraPositionState = rememberCameraPositionState()

    // Launch effect to animate the camera position whenever pickup or drop location changes
    LaunchedEffect(pickupLocation, dropLocation) {
        val bounds = LatLngBounds.builder()
            .include(pickupLocation)
            .include(dropLocation)
            .build()

        cameraPositionState.animate(
            update = CameraUpdateFactory.newLatLngBounds(bounds, 15),
            durationMs = 1000
        )
    }


    // Google Map composable with various configurations
    GoogleMap(
        modifier = Modifier.fillMaxSize(),  // Map fills the entire available screen space
        cameraPositionState = cameraPositionState,  // Holds current camera position state
        properties = MapProperties(
            mapStyleOptions = MapStyleOptions
                .loadRawResourceStyle(context, R.raw.map_style) //json map
        ),  // Define map properties like traffic, satellite view, etc.
        uiSettings = MapUiSettings(),  // Map UI settings for gestures and controls
//        googleMapOptionsFactory = {
//            GoogleMapOptions()
//                .mapId(context.getString(R.string.google_map_style_id))
//        }, //cloud map style
    ) {
        // Create and display the pickup marker with custom icon
        val pickupIcon = remember {
            BitmapDescriptorFactory.fromBitmap(
                ContextCompat.getDrawable(context, R.drawable.ic_pickup_marker)!!.toBitmap()
            )
        }
        val pickLocationState = rememberUpdatedMarkerState(position = pickupLocation)
        Marker(
            state = pickLocationState,
            icon = pickupIcon,
            anchor = Offset(0.5f, 0.5f),
            title = "Home"
        )

        // Create and display the drop marker with custom icon
        val dropIcon = remember {
            BitmapDescriptorFactory.fromBitmap(
                ContextCompat.getDrawable(context, R.drawable.ic_drop_marker)!!.toBitmap()
            )
        }
        val dropLocationState = rememberUpdatedMarkerState(position = dropLocation)
        Marker(
            state = dropLocationState,
            icon = dropIcon,
            anchor = Offset(0.5f, 0.5f),
            title = "Work"
        )

        // Draw the route polyline with color interpolation between the pickup and drop points
        for (i in 0 until routePolyline.lastIndex) {
            val fraction = i.toFloat() / routePolyline.lastIndex

            val color = MapUtils.lerpColor(
                startColor = Color(0xFFFAC901).toArgb(),  // Bright Yellow (pickup end)
                endColor = Color.Black.toArgb(),          // Black (drop end)
                fraction = fraction  // Fraction used to interpolate color
            )

            Polyline(
                points = listOf(
                    routePolyline[i],
                    routePolyline[i + 1]
                ),  // Draw segment between two points
                color = Color(color),  // Color interpolated between pickup and drop
                width = 10f  // Line thickness
            )
        }

        // Simulate car movement along the polyline
        val carIcon = remember {
            BitmapDescriptorFactory.fromBitmap(
                ContextCompat.getDrawable(context, R.drawable.ic_marker_auto)!!.toBitmap()
            )
        }

        // Function to simulate car movement
        SimulateCarMovement(
            routePolyline = routePolyline,
            carIcon = carIcon
        )
    }
}