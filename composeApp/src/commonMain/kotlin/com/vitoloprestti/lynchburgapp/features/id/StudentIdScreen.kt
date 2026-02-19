package com.vitoloprestti.lynchburgapp.features.id

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val LynchburgRed  = Color(0xFFB5001E)
private val LynchburgPink = Color(0xFFE8005A)

@Composable
fun StudentIdScreen(modifier: Modifier = Modifier) {
    var showFront by remember { mutableStateOf(true) }
    var showNfcDialog by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (showFront) 0f else 180f,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "cardFlip"
    )
    val isFrontVisible = rotation < 90f

    if (showNfcDialog) {
        AlertDialog(
            onDismissRequest = { showNfcDialog = false },
            title = { Text("📲 Tap to Pay", fontWeight = FontWeight.Bold) },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("📶", fontSize = 48.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Hold your phone near the reader to pay.", textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text("Accepted at:", fontWeight = FontWeight.SemiBold)
                    Text("• Dining Hall\n• Campus Store\n• Vending Machines\n• Printing Stations",
                        style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
                }
            },
            confirmButton = { TextButton(onClick = { showNfcDialog = false }) { Text("Got it") } }
        )
    }

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {

            Text("Student ID", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp))
            Text("Tap card to flip", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                modifier = Modifier.padding(bottom = 24.dp))

            // FLIP CARD
            Box(modifier = Modifier.width(340.dp).height(214.dp)
                .graphicsLayer { rotationY = rotation; cameraDistance = 12f * density }
                .shadow(16.dp, RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .clickable { showFront = !showFront }) {
                if (isFrontVisible) CardFront()
                else Box(Modifier.fillMaxSize().graphicsLayer { rotationY = 180f }) { CardBack() }
            }

            Spacer(Modifier.height(24.dp))

            // NFC BUTTON
            Button(
                onClick = { showNfcDialog = true },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
            ) {
                Text("📶  NFC — Tap to Pay", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
            }

            Spacer(Modifier.height(12.dp))

            Text(if (showFront) "Showing: Front" else "Showing: Back",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
        }
    }
}

@Composable
private fun CardFront() {
    Box(modifier = Modifier.fillMaxSize().background(
        Brush.radialGradient(listOf(Color(0xFF4A2E1A), Color(0xFF1C1008)), radius = 600f))) {
        Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color.Transparent, Color(0x33B5001E)))))
        Row(Modifier.fillMaxSize()) {
            Box(Modifier.width(120.dp).fillMaxHeight()) {
                Box(Modifier.width(8.dp).fillMaxHeight().background(LynchburgRed).align(Alignment.CenterStart))
                Box(Modifier.padding(start = 8.dp).fillMaxSize().background(Color(0xFF3A2010)),
                    contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📷", fontSize = 28.sp)
                        Text("Photo", color = Color.White.copy(alpha = 0.4f), fontSize = 10.sp)
                    }
                }
            }
            Column(Modifier.fillMaxSize().padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("🏛", fontSize = 18.sp)
                    Text("University of Lynchburg", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
                Text("Vito Loprestti", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Column {
                    Text("STUDENT ID", color = Color.White.copy(alpha = 0.85f), fontSize = 9.sp, letterSpacing = 2.sp)
                    Text("UNDENIABLY", color = LynchburgPink, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Life-Changing", color = Color.White.copy(alpha = 0.75f), fontSize = 10.sp, fontStyle = FontStyle.Italic)
                }
            }
        }
    }
}

@Composable
private fun CardBack() {
    Column(Modifier.fillMaxSize().background(Color(0xFFF5F0F0))) {
        Box(Modifier.fillMaxWidth().height(36.dp).background(Color(0xFF111111)))
        Row(Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.SpaceBetween) {
                Text("Altering, lending, or failing to present this card to University authorities upon request will subject the holder to disciplinary action. A replacement fee is charged for loss or damage.",
                    color = Color(0xFF1A1A3A), fontSize = 7.5.sp, lineHeight = 11.sp)
                Spacer(Modifier.height(8.dp))
                Column {
                    Text("CONTACT SAFETY & SECURITY", color = Color(0xFF1A1A3A), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(3.dp))
                    Text("Non-emergency: 434.544.8102", color = Color(0xFF1A1A3A), fontSize = 7.sp)
                    Text("Emergency: 434.544.5555 or 911", color = Color(0xFF1A1A3A), fontSize = 7.sp)
                    Text("Campus Conduct Hotline: 866.943.5787", color = Color(0xFF1A1A3A), fontSize = 7.sp)
                    Text("Office: Hall Campus Center, 1st Floor", color = Color(0xFF1A1A3A), fontSize = 7.sp)
                }
            }
            Spacer(Modifier.width(10.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(72.dp)) {
                Box(Modifier.size(60.dp).background(Color.White).padding(4.dp)) { QrPlaceholder() }
                Box(Modifier.fillMaxWidth().height(14.dp).clip(RoundedCornerShape(bottomEnd = 8.dp)).background(LynchburgPink))
            }
        }
    }
}

@Composable
private fun QrPlaceholder() {
    val pattern = listOf(listOf(1,1,1,0,1), listOf(1,0,1,1,1), listOf(1,1,1,0,0), listOf(0,1,0,1,1), listOf(1,1,1,0,1))
    Column(Modifier.fillMaxSize()) {
        pattern.forEach { row ->
            Row(Modifier.weight(1f)) {
                row.forEach { cell ->
                    Box(Modifier.weight(1f).fillMaxHeight().background(if (cell == 1) Color(0xFF111111) else Color.White))
                }
            }
        }
    }
}