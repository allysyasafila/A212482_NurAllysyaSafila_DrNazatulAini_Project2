package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun HealthTipsScreen(
    navController: NavController
) {

    var advice by remember {
        mutableStateOf("Loading health tip...")
    }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        try {

            val response =
                RetrofitInstance.api.getAdvice()

            advice = response.slip.advice

        } catch (e: Exception) {

            advice = "Unable to load health tip."
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "Daily Health Tip",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = advice,
                modifier = Modifier.padding(20.dp)
            )
        }
    }
}