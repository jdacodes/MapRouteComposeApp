package com.jdacodes.maproutecomposeapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberUpdatedMarkerState
import com.jdacodes.maproutecomposeapp.R

// The Marker composable displays a pin on the map at the given position.
// We pass a MarkerState object, which holds the position of the marker.
// In this case, 'position' is a LatLng object (latitude & longitude).
@Composable
fun MarkersScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
// The Marker composable displays a pin on the map at the given position.
// We pass a MarkerState object, which holds the position of the marker.
// In this case, 'position' is a LatLng object (latitude & longitude).
        Marker(
            state = rememberUpdatedMarkerState(position = LatLng(12.984566, 80.264089))
        )

        // The Marker composable displays a pin on the map at the given position.
// We pass a MarkerState object, which holds the position of the marker.
// In this case, 'position' is a LatLng object (latitude & longitude).
        Marker(
            state = rememberUpdatedMarkerState(position = LatLng(12.984566, 80.264089)),
            title = "Pickup Location",
            snippet = "User selected this point"
        )

        // Create a custom icon for the marker using a drawable resource.
// 'remember' ensures that the bitmap is only generated once during recomposition.

        val context = LocalContext.current
        val markerIcon = remember {
            BitmapDescriptorFactory.fromBitmap(
                ContextCompat.getDrawable(context, R.drawable.ic_pickup_marker)!!.toBitmap()
            )
        }

// The Marker composable displays a pin on the map at the given position.
// We pass a MarkerState object, which holds the position of the marker.
// In this case, 'position' is a LatLng object (latitude & longitude).
        Marker(
            state = rememberUpdatedMarkerState(position = LatLng(12.984566, 80.264089)),
            title = "Pickup Location",
            snippet = "User selected this point",
            icon = markerIcon
        )
    }
}
