package com.vitoloprestti.lynchburgapp.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import lynchburgstudentapp.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import lynchburgstudentapp.composeapp.generated.resources.university_logo

@Composable
fun SplashScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(Res.drawable.university_logo),
                contentDescription = "University Logo"
            )
        }
    }
}
