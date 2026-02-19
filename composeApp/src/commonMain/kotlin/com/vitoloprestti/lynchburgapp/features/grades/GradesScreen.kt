package com.vitoloprestti.lynchburgapp.features.grades

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GradeItem(
    val course: String,
    val credits: Int,
    val grade: String,
    val percentage: Int
)

val mockGrades = listOf(
    GradeItem("CS 101 - Intro to CS", 3, "A", 95),
    GradeItem("MATH 201 - Calculus II", 3, "B+", 88),
    GradeItem("ENG 110 - Writing", 3, "A-", 92),
    GradeItem("PHYS 201 - Physics I", 4, "B", 85),
    GradeItem("CS 301 - Data Structures", 3, "A", 97),
)

fun gradeColor(grade: String): Color = when {
    grade.startsWith("A") -> Color(0xFF2E7D32)
    grade.startsWith("B") -> Color(0xFF1565C0)
    grade.startsWith("C") -> Color(0xFFE65100)
    else -> Color(0xFFB71C1C)
}

fun gpaFromGrade(grade: String): Double = when (grade) {
    "A" -> 4.0; "A-" -> 3.7
    "B+" -> 3.3; "B" -> 3.0; "B-" -> 2.7
    "C+" -> 2.3; "C" -> 2.0
    else -> 0.0
}

@Composable
fun GradesScreen(modifier: Modifier = Modifier) {
    val totalCredits = mockGrades.sumOf { it.credits }
    val gpa = mockGrades.sumOf { gpaFromGrade(it.grade) * it.credits } / totalCredits

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Text(
                text = "📊 My Grades",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Spring 2026",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // GPA Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0))
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Current GPA", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                        Text(
                            text = "${(gpa * 100).toInt() / 100.0}",                            color = Color.White,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Credits", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                        Text(
                            text = "$totalCredits",
                            color = Color.White,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(mockGrades) { grade ->
                    GradeCard(grade)
                }
            }
        }
    }
}

@Composable
fun GradeCard(grade: GradeItem) {
    val color = gradeColor(grade.grade)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(grade.course, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                Text(
                    "${grade.credits} credits  •  ${grade.percentage}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = grade.grade,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}