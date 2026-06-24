package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController, viewModel: BookingViewModel) {
    // creates the SearchScreen UI
    // navController = handles navigation
    // viewModel = stores shared booking data
    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    var showResults by remember { mutableStateOf(false) }

    // State for controlling visibility of modern pickers
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    val allClinics = listOf(
        Booking("21/05/2026", "09:00", "Klinik Kesihatan Padang Besar "),
        Booking("21/05/2026", "09:00", "Klinik Kesihatan Arau  "),
        Booking("22/04/2026", "14:00", "Klinik Kesihatan Arau"),
        Booking("23/04/2026", "10:30", "Klinik Kesihatan Anak Bukit ")
    )

    val filteredResults = allClinics.filter {
        it.date == selectedDate && it.time == selectedTime
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Find Your Clinic", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        Text("Select preferred slot below", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

        Spacer(Modifier.height(24.dp))

        // --- SELECTION CARD ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // Aesthetic Date Selector
                SelectorTile(
                    label = "Appointment Date",
                    value = if (selectedDate.isEmpty()) "Pick a date" else selectedDate,
                    icon = Icons.Default.DateRange
                ) { showDatePicker = true }

                Spacer(Modifier.height(12.dp))

                // Aesthetic Time Selector
                SelectorTile(
                    label = "Preferred Time",
                    value = if (selectedTime.isEmpty()) "Set time" else selectedTime,
                    icon = Icons.Default.Timer
                ) { showTimePicker = true }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = { if(selectedDate.isNotBlank() && selectedTime.isNotBlank()) showResults = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    enabled = selectedDate.isNotEmpty() && selectedTime.isNotEmpty()
                ) {
                    Icon(Icons.Default.Search, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Search Available Clinics", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        // --- RESULTS SECTION ---
        AnimatedVisibility(visible = showResults, enter = fadeIn() + slideInVertically()) {
            if (filteredResults.isEmpty()) {
                Text("No clinics found for this slot.", color = MaterialTheme.colorScheme.error)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(filteredResults) { item ->
                        // UPDATED COMPONENT WITH TRANSIENT EXECUTIONS
                        ClinicResultCard(item) {
                            // Stage selection down into transient state flow holder
                            viewModel.setTransientBooking(item.date, item.time, item.clinic, "")
                            navController.navigate("service")
                        }
                    }
                }
            }
        }
    }

    // --- MATERIAL 3 DATE PICKER MODAL ---
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val date = datePickerState.selectedDateMillis?.let {
                        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                    } ?: ""
                    selectedDate = date
                    showDatePicker = false
                    showResults = false
                }) { Text("Confirm") }
            }
        ) { DatePicker(state = datePickerState) }
    }

    // --- MATERIAL 3 TIME PICKER MODAL ---
    if (showTimePicker) {
        val timePickerState = rememberTimePickerState(is24Hour = true)
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedTime = String.format("%02d:%02d", timePickerState.hour, timePickerState.minute)
                    showTimePicker = false
                    showResults = false
                }) { Text("Confirm") }
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Select Time", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(bottom = 10.dp))
                    TimePicker(state = timePickerState)
                }
            }
        )
    }
}

@Composable
fun SelectorTile(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ClinicResultCard(item: Booking, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text(item.clinic, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                Text("${item.date} • ${item.time}", style = MaterialTheme.typography.bodySmall)
            }
            Text("Book Now", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}