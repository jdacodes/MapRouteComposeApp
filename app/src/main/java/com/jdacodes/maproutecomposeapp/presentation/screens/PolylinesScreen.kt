package com.jdacodes.maproutecomposeapp.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.Dash
import com.google.android.gms.maps.model.Gap
import com.google.android.gms.maps.model.JointType
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.Polyline
import com.jdacodes.maproutecomposeapp.presentation.utils.MapUtils.lerpColor

@Composable
fun PolylinesScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val routePolyline = listOf(
            LatLng(12.984566, 80.264089),
            LatLng(12.949640, 80.237957)
        )

        /**
         * A Polyline is a series of connected line segments on a map.
         * It's commonly used to represent routes, paths, or boundaries between multiple geographic locations.
         */
        Polyline(
            points = routePolyline
        )

        /**
         * A Polyline is a series of connected line segments on a map.
         * It's commonly used to represent routes, paths, or boundaries between multiple geographic locations.
         */
        Polyline(
            points = routePolyline,
            color = Color.Blue,   // Gradient segment color
            width = 10f, // Line thickness
            jointType = JointType.ROUND,  // Rounds the corners between path segments,
            pattern = listOf(
                Dash(15f),
                Gap(15f)
            )
        )

        // Loop through the list of LatLng points that make up the full route.
// Each pair of points will become a short polyline segment.
        for (i in 0 until routePolyline.lastIndex) {

            // Calculate the "position" of this segment relative to the entire route.
            // Example: if we have 5 segments, this will go from 0.0 to 1.0 across the loop.
            val fraction = i.toFloat() / routePolyline.lastIndex

            // Linearly interpolate a color between the start and end colors
            // based on the position (`fraction`) of the current segment.
            // This gives the effect of a smooth gradient along the route.
            val color = lerpColor(
                startColor = Color(0xFFFAC901).toArgb(), // Bright Yellow at the pickup point
                endColor = Color.Black.toArgb(),         // Black at the drop-off point
                fraction = fraction                      // How far along the gradient we are
            )

            // Draw a short segment (Polyline) between two points in the route.
            // This is how we simulate a gradient, since Compose Maps doesn't support
            // true gradient polylines. Each segment has a slightly different color.
            Polyline(
                points = listOf(routePolyline[i], routePolyline[i + 1]), // Single segment
                color = Color(color),   // The interpolated color for this segment
                width = 10f             // Thickness of the line segment
            )
        }
    }
}