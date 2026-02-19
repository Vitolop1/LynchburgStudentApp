package com.vitoloprestti.lynchburgapp.features.professors

import androidx.compose.foundation.clickable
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

data class Professor(val name: String, val title: String, val email: String, val office: String, val department: String)

val departments = mapOf(
    "💻 Computer Science" to listOf(
        Professor("Dr. Alan Carter", "Associate Professor", "carter_a@lynchburg.edu", "Hobbs 204", "Computer Science"),
        Professor("Dr. Maria Santos", "Professor", "santos_m@lynchburg.edu", "Hobbs 210", "Computer Science"),
        Professor("Prof. James Webb", "Lecturer", "webb_j@lynchburg.edu", "Hobbs 208", "Computer Science"),
    ),
    "🔢 Mathematics" to listOf(
        Professor("Dr. Patricia Kim", "Professor", "kim_p@lynchburg.edu", "Schewel 101", "Mathematics"),
        Professor("Dr. Robert Hughes", "Associate Professor", "hughes_r@lynchburg.edu", "Schewel 105", "Mathematics"),
    ),
    "⚗️ Biology & Chemistry" to listOf(
        Professor("Dr. Sarah Mitchell", "Professor", "mitchell_s@lynchburg.edu", "Science 301", "Biology"),
        Professor("Dr. Tom Nguyen", "Associate Professor", "nguyen_t@lynchburg.edu", "Science 305", "Chemistry"),
        Professor("Dr. Laura Chen", "Lecturer", "chen_l@lynchburg.edu", "Science 310", "Biology"),
    ),
    "📚 English & Writing" to listOf(
        Professor("Prof. Emily Davis", "Associate Professor", "davis_e@lynchburg.edu", "Hobbs 110", "English"),
        Professor("Dr. Michael Brown", "Professor", "brown_m@lynchburg.edu", "Hobbs 114", "English"),
    ),
    "🏛 History & Politics" to listOf(
        Professor("Dr. Anne Thompson", "Professor", "thompson_a@lynchburg.edu", "Claytor 201", "History"),
        Professor("Dr. John Williams", "Associate Professor", "williams_j@lynchburg.edu", "Claytor 205", "Politics"),
    ),
    "🎨 Art & Design" to listOf(
        Professor("Prof. Rachel Green", "Lecturer", "green_r@lynchburg.edu", "Art Center 102", "Art"),
        Professor("Dr. Daniel Park", "Associate Professor", "park_d@lynchburg.edu", "Art Center 105", "Design"),
    ),
)

@Composable
fun ProfessorFinderScreen(modifier: Modifier = Modifier) {
    var searchQuery by remember { mutableStateOf("") }
    var expandedDept by remember { mutableStateOf<String?>(null) }

    val filteredDepts = if (searchQuery.isBlank()) {
        departments
    } else {
        departments.mapValues { (_, profs) ->
            profs.filter { it.name.contains(searchQuery, ignoreCase = true) }
        }.filter { it.value.isNotEmpty() }
    }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("👨‍🏫 Professor Finder", style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search by name...") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                leadingIcon = { Text("🔍", fontSize = 18.sp) }
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                filteredDepts.forEach { (dept, profs) ->
                    item {
                        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(2.dp)) {
                            Column {
                                Row(modifier = Modifier.fillMaxWidth().clickable {
                                    expandedDept = if (expandedDept == dept) null else dept
                                }.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Text(dept, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                    Text(if (expandedDept == dept) "▲" else "▼",
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                                }
                                if (expandedDept == dept || searchQuery.isNotBlank()) {
                                    Divider()
                                    profs.forEach { prof ->
                                        ProfessorRow(prof)
                                        if (prof != profs.last()) Divider(modifier = Modifier.padding(horizontal = 16.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfessorRow(prof: Professor) {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(prof.name, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge)
        Text(prof.title, style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        Spacer(Modifier.height(4.dp))
        Text("📧 ${prof.email}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1565C0))
        Text("📍 ${prof.office}", style = MaterialTheme.typography.bodySmall)
    }
}