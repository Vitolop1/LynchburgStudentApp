package com.vitoloprestti.lynchburgapp.app

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import com.vitoloprestti.lynchburgapp.features.directory.DirectoryScreen
import com.vitoloprestti.lynchburgapp.features.dining.DiningScreen
import com.vitoloprestti.lynchburgapp.features.home.HomeScreen
import com.vitoloprestti.lynchburgapp.features.map.MapScreen
import com.vitoloprestti.lynchburgapp.features.schedule.ScheduleScreen

private enum class MainTab(val label: String) {
    HOME("Home"),
    SCHEDULE("Schedule"),
    MAP("Map"),
    DINING("Dining"),
    DIRECTORY("Directory")
}

@Composable
fun App() {
    MaterialTheme {
        var selected by remember { mutableStateOf(MainTab.HOME) }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                NavigationBar {
                    val tabs = listOf(
                        MainTab.HOME,
                        MainTab.SCHEDULE,
                        MainTab.MAP,
                        MainTab.DINING,
                        MainTab.DIRECTORY
                    )
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = { },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { _ ->
            when (selected) {
                MainTab.HOME -> HomeScreen()
                MainTab.SCHEDULE -> ScheduleScreen()
                MainTab.MAP -> MapScreen()
                MainTab.DINING -> DiningScreen()
                MainTab.DIRECTORY -> DirectoryScreen()
            }
        }
    }
}
