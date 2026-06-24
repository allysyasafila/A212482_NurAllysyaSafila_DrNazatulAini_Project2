package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.google.android.gms.location.LocationServices

@Composable
fun NearbyClinicScreen(
    navController: NavController
) {

    val context = LocalContext.current

    var latitude by remember {
        mutableStateOf("Not Available")
    }

    var longitude by remember {
        mutableStateOf("Not Available")
    }

    val fusedLocationClient =
        remember {
            LocationServices.getFusedLocationProviderClient(context)
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location ->

                        if (location != null) {

                            latitude =
                                location.latitude.toString()

                            longitude =
                                location.longitude.toString()
                        }
                    }
            }
        }

    LaunchedEffect(Unit) {

        when {

            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {

                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location ->

                        if (location != null) {

                            latitude =
                                location.latitude.toString()

                            longitude =
                                location.longitude.toString()
                        }
                    }
            }

            else -> {

                permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Nearby Clinics",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    "Current Location",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Latitude : $latitude")

                Text("Longitude : $longitude")

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Nearest Clinic",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Klinik Kesihatan Kajang")
            }
        }
    }
}
