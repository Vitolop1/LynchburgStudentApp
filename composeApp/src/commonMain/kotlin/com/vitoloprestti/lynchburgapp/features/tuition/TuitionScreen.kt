package com.vitoloprestti.lynchburgapp.features.tuition

import androidx.compose.foundation.background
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
fun TuitionScreen(modifier: Modifier = Modifier) {
    val totalDue = 18750.00
    val paid = 12500.00
    val remaining = totalDue - paid
    val progress = (paid / totalDue).toFloat()

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Text("💳 Tuition & Fees", style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 4.dp))
                Text("Spring 2026", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 16.dp))
            }

            // Balance summary card
            item {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0))) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Balance Due", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                        Text("${"$"}${"%,.2f".format(remaining)}", color = Color.White,
                            fontSize = 36.sp, fontWeight = FontWeight.ExtraBold)
                        Spacer(Modifier.height(12.dp))
                        LinearProgressIndicator(progress = { progress },
                            modifier = Modifier.fillMaxWidth().height(8.dp),
                            color = Color(0xFF4CAF50),
                            trackColor = Color.White.copy(alpha = 0.3f))
                        Spacer(Modifier.height(6.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Paid: ${"$"}${"%,.2f".format(paid)}", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                            Text("Total: ${"$"}${"%,.2f".format(totalDue)}", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Breakdown
            item {
                Text("BREAKDOWN", fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(2.dp)) {
                    Column {
                        TuitionRow("📚  Tuition", "$15,000.00")
                        Divider()
                        TuitionRow("🏠  Housing", "$2,500.00")
                        Divider()
                        TuitionRow("🍽  Meal Plan", "$1,000.00")
                        Divider()
                        TuitionRow("📋  Student Fees", "$250.00")
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Additional charges
            item {
                Text("ADDITIONAL CHARGES", fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    color = Color(0xFFB5001E), modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3F3)),
                    elevation = CardDefaults.cardElevation(2.dp)) {
                    Column {
                        TuitionRow("🔑  Lost Key Replacement", "$25.00", Color(0xFFB5001E))
                        Divider()
                        TuitionRow("📖  Library Fine", "$5.00", Color(0xFFB5001E))
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Payment history
            item {
                Text("PAYMENT HISTORY", fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(2.dp)) {
                    Column {
                        PaymentRow("Jan 15, 2026", "$6,250.00", "✅")
                        Divider()
                        PaymentRow("Dec 10, 2025", "$6,250.00", "✅")
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            item {
                Button(onClick = { }, modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))) {
                    Text("💳  Make a Payment", fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun TuitionRow(label: String, amount: String, amountColor: Color = MaterialTheme.colorScheme.onSurface) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(amount, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = amountColor)
    }
}

@Composable
fun PaymentRow(date: String, amount: String, status: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text(date, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text("Bank Transfer", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(amount, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
            Text(status, fontSize = 16.sp)
        }
    }
}