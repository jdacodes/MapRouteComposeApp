package com.jdacodes.maproutecomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.android.gms.maps.model.LatLng
import com.jdacodes.maproutecomposeapp.presentation.screens.GoogleMapView
import com.jdacodes.maproutecomposeapp.ui.theme.MapRouteComposeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MapRouteComposeAppTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    RuntimePermissionScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
                // Define some static LatLng data
                val pickupLocation = LatLng(37.7749, -122.4194) // San Francisco City Hall
                val dropLocation = LatLng(37.8044, -122.2711)   // Oakland
                val routePolyline = listOf(
                    LatLng(37.7749, -122.4194),
                    LatLng(37.7852, -122.4191), // On Van Ness Ave
                    LatLng(37.7857, -122.4063), // Approaching Bay Bridge
                    LatLng(37.7925, -122.3916), // On Bay Bridge
                    LatLng(37.8055, -122.3356), // Bay Bridge Toll Plaza area
                    LatLng(37.8180, -122.2928), // West Grand Ave, Oakland
                    LatLng(37.8090, -122.2754), // Approaching destination in Oakland
                    LatLng(37.8044, -122.2711)
                )

                GoogleMapView(
                    pickupLocation = pickupLocation,
                    dropLocation = dropLocation,
                    routePolyline = routePolyline
                )

//                ComposeMapCustomizingMarker()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MapRouteComposeAppTheme {
        Greeting("Android")
    }
}