package com.vitoloprestti.lynchburgapp.app.model

import lynchburgstudentapp.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.DrawableResource
import lynchburgstudentapp.composeapp.generated.resources.athletics
import lynchburgstudentapp.composeapp.generated.resources.campus_map
import lynchburgstudentapp.composeapp.generated.resources.counseling
import lynchburgstudentapp.composeapp.generated.resources.dining
import lynchburgstudentapp.composeapp.generated.resources.events
import lynchburgstudentapp.composeapp.generated.resources.grades
import lynchburgstudentapp.composeapp.generated.resources.health
import lynchburgstudentapp.composeapp.generated.resources.home
import lynchburgstudentapp.composeapp.generated.resources.housing
import lynchburgstudentapp.composeapp.generated.resources.it_helpdesk
import lynchburgstudentapp.composeapp.generated.resources.logo_header
import lynchburgstudentapp.composeapp.generated.resources.mailroom
import lynchburgstudentapp.composeapp.generated.resources.professor_finder
import lynchburgstudentapp.composeapp.generated.resources.schedule
import lynchburgstudentapp.composeapp.generated.resources.security
import lynchburgstudentapp.composeapp.generated.resources.settings
import lynchburgstudentapp.composeapp.generated.resources.student_id
import lynchburgstudentapp.composeapp.generated.resources.tuition
import lynchburgstudentapp.composeapp.generated.resources.university_logo
import lynchburgstudentapp.composeapp.generated.resources.virtual_classroom



data class AppSection(
    val id: String,
    val title: String,
    val route: String,
    val icon: DrawableResource
)

object AppSections {

    val all: List<AppSection> = listOf(
        AppSection("home", "Home", "home", Res.drawable.home),
        AppSection("student_id", "Student ID", "student_id", Res.drawable.student_id),
        AppSection("schedule", "Schedule", "schedule", Res.drawable.schedule),
        AppSection("campus_map", "Campus Map", "campus_map", Res.drawable.campus_map),
        AppSection("dining", "Dining", "dining", Res.drawable.dining),

        AppSection("tuition", "Tuition", "tuition", Res.drawable.tuition),
        AppSection("events", "Events", "events", Res.drawable.events),
        AppSection("athletics", "Athletics", "athletics", Res.drawable.athletics),
        AppSection("professor_finder", "Professor Finder", "professor_finder", Res.drawable.professor_finder),
        AppSection("virtual_classroom", "Virtual Classroom", "virtual_classroom", Res.drawable.virtual_classroom),
        AppSection("security", "Security", "security", Res.drawable.security),
        AppSection("it_helpdesk", "IT Helpdesk", "it_helpdesk", Res.drawable.it_helpdesk),
        AppSection("mailroom", "Mailroom", "mailroom", Res.drawable.mailroom),
        AppSection("housing", "Housing", "housing", Res.drawable.housing),
        AppSection("health", "Health", "health", Res.drawable.health),
        AppSection("counseling", "Counseling", "counseling", Res.drawable.counseling),
        AppSection("grades", "Grades", "grades", Res.drawable.grades),
        AppSection("settings", "Settings", "settings", Res.drawable.settings),
    )

    val homeTiles: List<AppSection> = all.filter { it.route != "home" }

    fun byRoute(route: String): AppSection? = all.firstOrNull { it.route == route }
}
