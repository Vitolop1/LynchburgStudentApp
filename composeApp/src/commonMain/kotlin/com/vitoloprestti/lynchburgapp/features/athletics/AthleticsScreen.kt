package com.vitoloprestti.lynchburgapp.features.athletics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GameEvent(
    val date: String,
    val sport: String,
    val opponent: String,
    val time: String,
    val isHome: Boolean
)

val hornetsSchedule = listOf(
    GameEvent("Feb 21", "Softball", "vs. Methodist", "Noon", true),
    GameEvent("Feb 21", "Softball", "vs. Methodist", "2:00 PM", true),
    GameEvent("Feb 21", "Men's Basketball", "vs. Va. Wesleyan", "2:00 PM", true),
    GameEvent("Feb 24", "Men's Basketball", "ODAC 1st Round", "TBD", false),
    GameEvent("Feb 25", "Men's Volleyball", "vs. Randolph", "6:00 PM", true),
    GameEvent("Feb 27", "Softball", "vs. Muskingum", "Noon", true),
    GameEvent("Feb 27", "Softball", "vs. Muskingum", "2:00 PM", true),
    GameEvent("Feb 27", "Baseball", "vs. York", "2:00 PM", false),
    GameEvent("Feb 28", "Baseball", "vs. York", "Noon", false),
    GameEvent("Feb 28", "Track & Field", "ODACS", "TBD", false),
)

val sportEmoji = mapOf(
    "Softball" to "🥎",
    "Men's Basketball" to "🏀",
    "Men's Volleyball" to "🏐",
    "Baseball" to "⚾",
    "Track & Field" to "🏃"
)

@Composable
fun AthleticsScreen(modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("🏆 Hornets Athletics", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("University of Lynchburg", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 16.dp))

            // Legend
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(bottom = 12.dp)) {
                LegendChip("HOME", Color(0xFFB5001E))
                LegendChip("AWAY", Color(0xFF1565C0))
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(hornetsSchedule) { game ->
                    GameCard(game)
                }
            }
        }
    }
}

@Composable
fun LegendChip(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(modifier = Modifier.size(10.dp).background(color, RoundedCornerShape(2.dp)))
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
}

@Composable
fun GameCard(game: GameEvent) {
    val accentColor = if (game.isHome) Color(0xFFB5001E) else Color(0xFF1565C0)
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(5.dp).height(80.dp).background(accentColor))
            Row(modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("${sportEmoji[game.sport] ?: "🏅"} ${game.sport}", fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleSmall)
                    Text(game.opponent, style = MaterialTheme.typography.bodyMedium)
                    Text(if (game.isHome) "📍 Home" else "✈️ Away",
                        fontSize = 11.sp, color = accentColor, fontWeight = FontWeight.Medium)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(game.date, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = accentColor)
                    Text(game.time, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
        }
    }
}