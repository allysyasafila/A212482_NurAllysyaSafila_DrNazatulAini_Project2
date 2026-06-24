package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ServiceScreen(
    navController: NavController,
    viewModel: BookingViewModel
) {
    val serviceList = listOf(
        Service("Dental Check-up", "Please brush teeth before appointment"),
        Service("Pregnancy Check-up", "Bring medical card and previous records"),
        Service("Eye Check-up", "Bring current glasses if available"),
        Service("General Health Check-up", "Bring identification card"),
        Service("Vaccination", "Bring vaccination booklet")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            "Choose Check-up Service",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Select your preferred medical service",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(serviceList) { service ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // UPDATE TRANSIENT APP MEMORY WITH SELECTED SERVICE NAME
                            viewModel.updateTransientService(service.title)
                            navController.navigate("booking")
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    )
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = service.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = service.preparation,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}