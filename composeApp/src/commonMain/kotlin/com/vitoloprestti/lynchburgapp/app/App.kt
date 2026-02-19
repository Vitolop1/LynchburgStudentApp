package com.vitoloprestti.lynchburgapp.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.vitoloprestti.lynchburgapp.app.model.AppSections
import com.vitoloprestti.lynchburgapp.features.athletics.AthleticsScreen
import com.vitoloprestti.lynchburgapp.features.dining.DiningScreen
import com.vitoloprestti.lynchburgapp.features.events.EventsScreen
import com.vitoloprestti.lynchburgapp.features.grades.GradesScreen
import com.vitoloprestti.lynchburgapp.features.home.HomeScreen
import com.vitoloprestti.lynchburgapp.features.id.StudentIdScreen
import com.vitoloprestti.lynchburgapp.features.lms.VirtualClassroomScreen
import com.vitoloprestti.lynchburgapp.features.map.MapScreen
import com.vitoloprestti.lynchburgapp.features.professors.ProfessorFinderScreen
import com.vitoloprestti.lynchburgapp.features.schedule.ScheduleScreen
import com.vitoloprestti.lynchburgapp.features.security.SecurityScreen
import com.vitoloprestti.lynchburgapp.features.settings.SettingsScreen
import com.vitoloprestti.lynchburgapp.features.tuition.TuitionScreen
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource

private val WhiteColorScheme = lightColorScheme(
    background = Color.White,
    surface = Color.White,
    surfaceVariant = Color(0xFFF5F5F5),
    primary = Color(0xFFB5001E),
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
)

// Solo "home" nunca muestra back button
// El resto de las tabs sí pueden mostrar back si venís desde otra ruta
private val bottomTabRoutes = setOf("home")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    MaterialTheme(colorScheme = WhiteColorScheme) {
        var currentRoute by remember { mutableStateOf("home") }
        var previousRoute by remember { mutableStateOf("home") }

        var showSplash by remember { mutableStateOf(true) }
        LaunchedEffect(Unit) {
            delay(3000)
            showSplash = false
        }

        if (showSplash) {
            SplashScreen()
            return@MaterialTheme
        }

        val bottomTabs = listOf(
            AppSections.byRoute("home")!!,
            AppSections.byRoute("student_id")!!,
            AppSections.byRoute("schedule")!!,
            AppSections.byRoute("campus_map")!!,
            AppSections.byRoute("dining")!!
        )

        val showBackButton = currentRoute !in bottomTabRoutes && previousRoute != currentRoute

        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.White,
                topBar = {
                    if (showBackButton) {
                        TopAppBar(
                            title = {
                                Text(
                                    text = AppSections.byRoute(currentRoute)?.title ?: "",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            },
                            navigationIcon = {
                                IconButton(onClick = { currentRoute = previousRoute }) {
                                    Text(
                                        text = "‹",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color(0xFF1A1A1A)
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color.White,
                                titleContentColor = Color(0xFF1A1A1A),
                                navigationIconContentColor = Color(0xFF1A1A1A)
                            )
                        )
                    }
                },
                bottomBar = {
                    NavigationBar(
                        containerColor = Color.White,
                        tonalElevation = 0.dp  // elimina el tinte de elevación de Material3
                    ) {
                        bottomTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    previousRoute = currentRoute
                                    currentRoute = tab.route
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent,      // sin fondo violeta/pill
                                    selectedIconColor = Color.Unspecified,
                                    unselectedIconColor = Color.Unspecified,
                                    selectedTextColor = Color(0xFF1A1A1A),
                                    unselectedTextColor = Color(0xFF9E9E9E),
                                ),
                                icon = {
                                    Box(
                                        modifier = Modifier
                                            .size(52.dp)                     // más grande que antes (era 40dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .then(
                                                if (selected) Modifier.border(
                                                    width = 1.5.dp,
                                                    color = Color(0xFF1A1A1A).copy(alpha = 0.25f),
                                                    shape = RoundedCornerShape(12.dp)
                                                ) else Modifier
                                            )
                                            .padding(8.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(tab.icon),
                                            contentDescription = tab.title,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                },
                                label = {
                                    Text(
                                        text = tab.title,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) Color(0xFF1A1A1A) else Color(0xFF9E9E9E)
                                    )
                                }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                val contentModifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)

                when (currentRoute) {
                    "home" -> HomeScreen(modifier = contentModifier, onOpenRoute = { route ->
                        previousRoute = currentRoute
                        currentRoute = route
                    })
                    "student_id" -> StudentIdScreen(modifier = contentModifier)
                    "schedule" -> ScheduleScreen(modifier = contentModifier)
                    "dining" -> DiningScreen(modifier = contentModifier)
                    "campus_map" -> MapScreen(modifier = contentModifier)
                    "grades" -> GradesScreen(modifier = contentModifier)
                    "athletics" -> AthleticsScreen(modifier = contentModifier)
                    "events" -> EventsScreen(modifier = contentModifier)
                    "professor_finder" -> ProfessorFinderScreen(modifier = contentModifier)
                    "security" -> SecurityScreen(modifier = contentModifier)
                    "settings" -> SettingsScreen(modifier = contentModifier)
                    "tuition" -> TuitionScreen(modifier = contentModifier)
                    "virtual_classroom" -> VirtualClassroomScreen(modifier = contentModifier)
                    else -> HomeScreen(modifier = contentModifier, onOpenRoute = { route ->
                        previousRoute = currentRoute
                        currentRoute = route
                    })
                }
            }
        }
    }
}