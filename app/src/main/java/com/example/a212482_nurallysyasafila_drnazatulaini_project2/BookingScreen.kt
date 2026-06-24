package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BookingScreen(navController: NavController, viewModel: BookingViewModel) {

    val bookingData = viewModel.transientBooking.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Confirm Appointment",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    "Booking Details",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Text("Clinic Name: ${bookingData?.clinic ?: "N/A"}", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Date: ${bookingData?.date ?: "N/A"}", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Time: ${bookingData?.time ?: "N/A"}", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Service: ${bookingData?.service ?: "N/A"}", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                // SAVES DATA TO ROOM PERSISTENTLY
                viewModel.saveBooking()
                navController.navigate("summary")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Book Appointment", fontSize = 18.sp)
        }
    }
}