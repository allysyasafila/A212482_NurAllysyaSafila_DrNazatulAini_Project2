package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.a212482_nurallysyasafila_drnazatulaini_project2.ui.theme.AppTheme

// data class : create special class to store data
data class Appointment(val time: String, val clinics: List<String>)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            AppTheme {

                val navController = rememberNavController()
                // creates a navigation controller
                // used to move between screens
                val viewModel: BookingViewModel = viewModel()
                // creates or gets the BookingViewModel
                // stores booking data
                // shares between screen
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { Lab3BottomNavigationBar() }

                ) { innerPadding ->

                    NavHost(  //controls navigation between screen
                        navController = navController,
                        startDestination = "home", // first screen shows when open the app
                        modifier = Modifier.padding(innerPadding)

                    ) {

                        composable("home") { // home : route name
                            HomeScreen(navController, viewModel) // screen to display
                        }

                        composable("search") { // composable is to navigate connection between screens
                            SearchScreen(navController, viewModel)
                        }

                        composable("service") {
                            ServiceScreen(navController, viewModel)
                        }

                        composable("booking") {
                            BookingScreen(navController, viewModel)
                        }

                        composable("summary") {
                            SummaryScreen(navController, viewModel)
                        }
                        composable("healthtips") {
                            HealthTipsScreen(navController)
                        }

                        composable("nearbyclinic") {
                            NearbyClinicScreen(navController)
                        }
                    }
                }
            }
        }
    }
}

// HOME SCREEN
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: BookingViewModel
) {
    val context = LocalContext.current
    var dayInput by remember { mutableStateOf("") }
    var searchClicked by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    // Read saved bookings actively straight out of Room database!
    val persistentBookings by viewModel.allBookingsState.collectAsState()
    // Target the most recently saved entry if it exists
    val bookingData = persistentBookings.firstOrNull()

    val allAppointments = listOf(

        Appointment("Monday - 9:00 AM", listOf("Klinik Kesihatan Padang Besar ", "Klinik Kesihatan Arau ")),

        Appointment("Monday - 11:00 AM", listOf("Klinik Kesihatan Padang Besar ")),

        Appointment("Tuesday - 2:00 PM", listOf("Klinik Kesihatan Arau ", "Klinik Kesihatan Anak Bukit ")),

        Appointment("Wednesday - 10:30 AM", listOf("Klinik Kesihatan Padang Besar")),

        Appointment("Thursday - 1:00 PM", listOf("Klinik Kesihatan Arau ", "Klinik Kesihatan Anak Bukit")),

        Appointment("Friday - 3:00 PM", listOf("Klinik Kesihatan Padang Besar"))
    )

    val filteredAppointments = allAppointments.filter {

        it.time.contains(dayInput, ignoreCase = true)
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.primary
                        )
                    ),

                    shape = RoundedCornerShape(
                        bottomStart = 32.dp,
                        bottomEnd = 32.dp
                    )
                )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 60.dp,
                        start = 24.dp,
                        end = 24.dp
                    ),

                horizontalArrangement = Arrangement.SpaceBetween,

                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    "myNadi",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Opening Citizen ID Card...",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                ) {

                    Icon(
                        Icons.Default.AccountBox,
                        null,
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        // CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = 130.dp,
                    start = 16.dp,
                    end = 16.dp
                )
                .verticalScroll(scrollState),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // SEARCH CARD
            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(20.dp),

                elevation = CardDefaults.cardElevation(8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        "Find Appointment",
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = dayInput,

                        onValueChange = {
                            dayInput = it
                            searchClicked = false
                        },

                        label = {
                            Text("Enter Day (e.g. Monday)")
                        },

                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = {
                            searchClicked = true
                        },

                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text("Search")
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // REMINDER CARD
            if (bookingData != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme
                            .primaryContainer
                            .copy(alpha = 0.4f)
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            "Upcoming Appointment",

                            fontWeight = FontWeight.Bold,

                            fontSize = 18.sp,

                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Clinic: ${bookingData.clinic}")

                        Text("Service: ${bookingData.service}")

                        Text("Date: ${bookingData.date}")

                        Text("Time: ${bookingData.time}")
                    }
                }

                Spacer(Modifier.height(20.dp))
            }

            // RESULTS
            AnimatedVisibility(
                visible = searchClicked,

                enter = fadeIn() + expandVertically()
            ) {

                if (filteredAppointments.isEmpty()) {

                    Text(
                        "No appointments available",
                        color = MaterialTheme.colorScheme.error
                    )

                } else {

                    Column {

                        filteredAppointments.forEach { appointment ->

                            var expanded by remember {
                                mutableStateOf(false)
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable {
                                        expanded = !expanded
                                    },

                                shape = RoundedCornerShape(16.dp),

                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                                )
                            ) {

                                Column(
                                    Modifier.padding(16.dp)
                                ) {

                                    Row(
                                        Modifier.fillMaxWidth(),

                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {

                                        Text(appointment.time)

                                        Icon(
                                            if (expanded)
                                                Icons.Default.KeyboardArrowUp
                                            else
                                                Icons.Default.KeyboardArrowDown,

                                            null
                                        )
                                    }

                                    if (expanded) {

                                        appointment.clinics.forEach { clinic ->

                                            Text(
                                                "• $clinic",

                                                color = MaterialTheme.colorScheme.primary,

                                                modifier = Modifier.padding(
                                                    start = 8.dp,
                                                    top = 4.dp
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // MENU CARD
            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(20.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Row {

                        MenuIconItem(
                            "Appointments",
                            Icons.Default.DateRange,
                            Modifier.weight(1f)
                        ) {

                            navController.navigate("search")
                        }

                        MenuIconItem(
                            "Status",
                            Icons.Default.CheckCircle,
                            Modifier.weight(1f)
                        ) {}

                        MenuIconItem(
                            "Records",
                            Icons.Default.Info,
                            Modifier.weight(1f)
                        ) {}
                    }

                    Spacer(Modifier.height(16.dp))

                    Row {

                        MenuIconItem(
                                "Health Tips",
                                Icons.Default.Info,
                                Modifier.weight(1f)
                            ) {
                                navController.navigate("healthtips")
                            }
                        ) {}

                        MenuIconItem(
                            "Nearby Clinic",
                            Icons.Default.LocationOn,
                            Modifier.weight(1f)
                        ) {
                            navController.navigate("nearbyclinic")
                        } {}

                        MenuIconItem(
                            "Family",
                            Icons.Default.Favorite,
                            Modifier.weight(1f)
                        ) {}
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // BANNER
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),

                shape = RoundedCornerShape(20.dp)
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        "Stay Healthy 💜",

                        color = MaterialTheme.colorScheme.onPrimary,

                        fontWeight = FontWeight.Bold,

                        fontSize = 20.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
fun MenuIconItem(
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Column(
        modifier = modifier.clickable { onClick() },

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Surface(
            modifier = Modifier.size(50.dp),

            shape = RoundedCornerShape(12.dp),

            color = MaterialTheme.colorScheme
                .primaryContainer
                .copy(alpha = 0.4f)
        ) {

            Icon(
                icon,
                null,

                tint = MaterialTheme.colorScheme.primary,

                modifier = Modifier.padding(12.dp)
            )
        }

        Text(
            label,

            fontSize = 12.sp,

            textAlign = TextAlign.Center,

            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// BOTTOM NAVIGATION BAR
@Composable
fun Lab3BottomNavigationBar() {

    NavigationBar {

        NavigationBarItem(
            selected = true,

            onClick = {},

            icon = {
                Icon(Icons.Default.Home, null)
            },

            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = false,

            onClick = {},

            icon = {
                Icon(Icons.Default.Search, null)
            },

            label = {
                Text("Check-in")
            }
        )

        NavigationBarItem(
            selected = false,

            onClick = {},

            icon = {
                Icon(Icons.Default.Person, null)
            },

            label = {
                Text("Profile")
            }
        )
    }
}