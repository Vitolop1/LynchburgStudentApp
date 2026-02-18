package com.vitoloprestti.lynchburgapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Lynchburg Student App",
                style = MaterialTheme.typography.titleLarge
            )

            FeatureCard("My ID", "Show your student ID")
            FeatureCard("Schedule", "Today’s classes + locations")
            FeatureCard("Dining", "Menu preview + hours")
            FeatureCard("Campus Map", "Find buildings fast")
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
