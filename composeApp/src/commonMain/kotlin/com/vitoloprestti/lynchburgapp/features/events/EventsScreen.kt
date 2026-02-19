package com.vitoloprestti.lynchburgapp.features.events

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

data class AcademicEvent(val date: String, val title: String, val category: String, val color: Color)

val academicCalendar = listOf(
    AcademicEvent("Feb 2", "Last day to change courses to Pass/Fail", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Feb 13", "Last day to withdraw from Spring 1 courses", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Feb 16", "Summer registration opens for all students", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Feb 27", "Last day of classes for Spring 1", "🎓 Academic", Color(0xFF6A1B9A)),
    AcademicEvent("Mar 2–8", "🌴 Spring Break", "🌴 Break", Color(0xFF2E7D32)),
    AcademicEvent("Mar 4", "Faculty turn in mid-term grades by 9am", "📝 Grades", Color(0xFF00838F)),
    AcademicEvent("Mar 6", "March degree conferral date", "🎓 Academic", Color(0xFF6A1B9A)),
    AcademicEvent("Mar 9", "First day of classes for Spring 2", "🎓 Academic", Color(0xFF6A1B9A)),
    AcademicEvent("Mar 9–13", "Schedule advising meetings with advisor", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Mar 11", "End of add period for Spring 2", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Mar 18", "End of drop period for Spring 2", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Mar 16–27", "Advisor meetings for next year planning", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Mar 23", "End of 10-week withdrawal period for Spring", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Mar 31", "Fall/Spring registration opens — Grad, Westovers, Seniors", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Apr 2", "Fall/Spring registration opens — Juniors", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Apr 7", "Fall/Spring registration opens — Sophomores", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Apr 9", "Fall/Spring registration opens — Freshmen", "📅 Registration", Color(0xFF1565C0)),
    AcademicEvent("Apr 10", "Last day to withdraw from Spring 2 courses", "📋 Deadline", Color(0xFFE65100)),
    AcademicEvent("Apr 14–19", "⭐ Founder's Week", "🎉 Special Event", Color(0xFFB5001E)),
    AcademicEvent("Apr 16", "Student Scholar Showcase — No classes", "🎉 Special Event", Color(0xFFB5001E)),
    AcademicEvent("Apr 17", "Academic Awards Ceremony", "🏆 Ceremony", Color(0xFFB5001E)),
    AcademicEvent("Apr 28", "Last day of classes (Thursday class day)", "🎓 Academic", Color(0xFF6A1B9A)),
    AcademicEvent("Apr 29 – May 5", "📝 FINAL EXAMS", "📝 Exams", Color(0xFF37474F)),
    AcademicEvent("May 5", "May degree conferral date", "🎓 Academic", Color(0xFF6A1B9A)),
    AcademicEvent("May 7–8", "🎓 Commencement Ceremonies", "🎓 Graduation", Color(0xFFB5001E)),
    AcademicEvent("May 12", "Faculty turn in final grades by 9am", "📝 Grades", Color(0xFF00838F)),
)

@Composable
fun EventsScreen(modifier: Modifier = Modifier) {
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "📋 Deadline", "📅 Registration", "🎓 Academic", "🌴 Break", "🎉 Special Event", "📝 Exams")

    val filtered = if (selectedCategory == "All") academicCalendar
    else academicCalendar.filter { it.category == selectedCategory }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Text("📅 Academic Calendar", style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold)
                Text("Spring 2026", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 12.dp))

                androidx.compose.foundation.lazy.LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        val selected = selectedCategory == cat
                        FilterChip(selected = selected, onClick = { selectedCategory = cat },
                            label = { Text(cat, fontSize = 11.sp) })
                    }
                }
            }

            LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered) { event ->
                    EventCard(event)
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
fun EventCard(event: AcademicEvent) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(5.dp).fillMaxHeight().background(event.color))
            Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(event.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(2.dp))
                    Text(event.category, style = MaterialTheme.typography.bodySmall,
                        color = event.color, fontWeight = FontWeight.Medium)
                }
                Spacer(Modifier.width(8.dp))
                Box(modifier = Modifier.background(event.color.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)) {
                    Text(event.date, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = event.color)
                }
            }
        }
    }
}