package com.vitoloprestti.lynchburgapp.features.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var darkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var emailAlerts by remember { mutableStateOf(true) }
    var diningAlerts by remember { mutableStateOf(false) }
    var biometric by remember { mutableStateOf(false) }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Text("⚙️ Settings", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 24.dp))
            }

            item { SettingsSectionTitle("Account") }
            item {
                SettingsCard {
                    SettingsInfoRow("👤  Name", "Vito Loprestti")
                    Divider()
                    SettingsInfoRow("🎓  Major", "Computer Science")
                    Divider()
                    SettingsInfoRow("📅  Year", "Sophomore")
                    Divider()
                    SettingsInfoRow("📧  Email", "loprestti_v@lynchburg.edu")
                }
            }

            item { Spacer(Modifier.height(16.dp)); SettingsSectionTitle("Preferences") }
            item {
                SettingsCard {
                    SettingsToggleRow("🌙  Dark Mode", darkMode) { darkMode = it }
                    Divider()
                    SettingsToggleRow("🔔  Push Notifications", notifications) { notifications = it }
                    Divider()
                    SettingsToggleRow("📧  Email Alerts", emailAlerts) { emailAlerts = it }
                    Divider()
                    SettingsToggleRow("🍽  Dining Alerts", diningAlerts) { diningAlerts = it }
                }
            }

            item { Spacer(Modifier.height(16.dp)); SettingsSectionTitle("Security") }
            item {
                SettingsCard {
                    SettingsToggleRow("🔒  Biometric Login", biometric) { biometric = it }
                    Divider()
                    SettingsClickRow("🔑  Change Password") { }
                }
            }

            item { Spacer(Modifier.height(16.dp)); SettingsSectionTitle("About") }
            item {
                SettingsCard {
                    SettingsInfoRow("📱  App Version", "1.0.0 Beta")
                    Divider()
                    SettingsInfoRow("🏛  University", "University of Lynchburg")
                    Divider()
                    SettingsInfoRow("👨‍💻  Developer", "Vito Loprestti")
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
            item {
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB5001E))
                ) {
                    Text("🚪  Sign Out", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun SettingsSectionTitle(title: String) {
    Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
        modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
}

@Composable
fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Column(content = content)
    }
}

@Composable
fun SettingsInfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
}

@Composable
fun SettingsToggleRow(label: String, value: Boolean, onToggle: (Boolean) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = value, onCheckedChange = onToggle)
    }
}

@Composable
fun SettingsClickRow(label: String, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp).clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text("›", fontSize = 20.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
    }
}