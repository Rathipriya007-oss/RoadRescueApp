package com.roadrescue.app.ui.screens

// ============================================================
//  IntroScreen.kt — FIXED VERSION
//  Place in: app/src/main/java/com/roadrescue/app/ui/screens/
// ============================================================

import android.Manifest
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.permissions.*
import com.roadrescue.app.ui.viewmodel.LocationState
import com.roadrescue.app.ui.viewmodel.LocationViewModel

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun IntroScreen(
    onLocationFound: (lat: Double, lng: Double) -> Unit,   // ← lambda
    onBack: () -> Unit,                                     // ← lambda
    viewModel: LocationViewModel = viewModel()
) {
    val locationState   by viewModel.locationState.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()

    // GPS permission
    val locationPermission = rememberMultiplePermissionsState(
        permissions = listOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
    )

    LaunchedEffect(locationPermission.allPermissionsGranted) {
        if (locationPermission.allPermissionsGranted) viewModel.fetchLocation()
    }

    LaunchedEffect(Unit) {
        if (!locationPermission.allPermissionsGranted)
            locationPermission.launchMultiplePermissionRequest()
        else
            viewModel.fetchLocation()
    }

    // Radar pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "radar")
    val pulse1 by infiniteTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1.4f, label = "p1",
        animationSpec = infiniteRepeatable(
            tween(1500, easing = LinearEasing), RepeatMode.Restart)
    )
    val pulse2 by infiniteTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1.4f, label = "p2",
        animationSpec = infiniteRepeatable(
            tween(1500, 500, easing = LinearEasing), RepeatMode.Restart)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0A1520), Color(0xFF0D1B2A))
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(60.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, null, tint = Color(0xFFEEF2F7))
                }
                Text("Your Location", color = Color(0xFFEEF2F7),
                    fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(50.dp))

            // Radar Animation
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(180.dp)) {
                Box(modifier = Modifier.size(160.dp).scale(pulse1).clip(CircleShape)
                    .background(Color(0xFFE85D1A).copy(alpha = (1f - pulse1 / 1.4f) * 0.3f)))
                Box(modifier = Modifier.size(160.dp).scale(pulse2).clip(CircleShape)
                    .background(Color(0xFFE85D1A).copy(alpha = (1f - pulse2 / 1.4f) * 0.2f)))
                Box(modifier = Modifier.size(120.dp).clip(CircleShape)
                    .background(Color(0xFFE85D1A).copy(alpha = 0.1f)))
                Box(
                    modifier = Modifier.size(80.dp).clip(CircleShape)
                        .background(Color(0xFFE85D1A)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.MyLocation, null,
                        tint = Color.White, modifier = Modifier.size(36.dp))
                }
            }

            Spacer(Modifier.height(32.dp))

            // Status
            when (val state = locationState) {

                is LocationState.PermissionDenied -> {
                    Text("Location Permission Required",
                        color = Color(0xFFFF6B6B), fontSize = 18.sp,
                        fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(12.dp))
                    Text("Road Rescue needs GPS to find nearby mechanics.",
                        color = Color(0xFF8FA4BA), fontSize = 13.sp,
                        textAlign = TextAlign.Center)
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = { locationPermission.launchMultiplePermissionRequest() },
                        colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFFE85D1A)),
                        shape   = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Icon(Icons.Default.LocationOn, null, tint = Color.White)
                        Spacer(Modifier.width(8.dp))
                        Text("Grant Permission", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                is LocationState.Loading, LocationState.Idle -> {
                    Text("Detecting Location...", color = Color(0xFFEEF2F7),
                        fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Please ensure location services are enabled",
                        color = Color(0xFF8FA4BA), fontSize = 13.sp,
                        textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    CircularProgressIndicator(color = Color(0xFFE85D1A),
                        modifier = Modifier.size(32.dp))
                }

                is LocationState.Error -> {
                    Text("Location Error", color = Color(0xFFFF6B6B),
                        fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text(state.message, color = Color(0xFF8FA4BA),
                        fontSize = 13.sp, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(20.dp))
                    Button(
                        onClick = { viewModel.fetchLocation() },
                        colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFFE85D1A)),
                        shape   = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Icon(Icons.Default.Refresh, null, tint = Color.White)
                        Spacer(Modifier.width(8.dp))
                        Text("Retry", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                is LocationState.Success -> {
                    val loc = state.location
                    Text("Location Detected!", color = Color(0xFF3DD68C),
                        fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(24.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors   = CardDefaults.cardColors(containerColor = Color(0xFF1C2B3A)),
                        shape    = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, null,
                                    tint = Color(0xFFE85D1A), modifier = Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Detected Location", color = Color(0xFF8FA4BA), fontSize = 12.sp)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(loc.address, color = Color(0xFFEEF2F7),
                                fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            if (loc.city.isNotBlank()) {
                                Text("${loc.city}, ${loc.state}",
                                    color = Color(0xFF8FA4BA), fontSize = 13.sp)
                            }
                            HorizontalDivider(color = Color(0xFF243344),
                                modifier = Modifier.padding(vertical = 14.dp))
                            Row(modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly) {
                                GPSStat("GPS",
                                    "${String.format("%.4f", loc.latitude)}° N",
                                    Icons.Default.GpsFixed)
                                GPSStat("Accuracy", "±${loc.accuracy.toInt()} m",
                                    Icons.Default.Speed)
                                GPSStat("Signal",
                                    if (loc.accuracy < 10) "Strong"
                                    else if (loc.accuracy < 30) "Good" else "Weak",
                                    Icons.Default.SignalCellularAlt)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            // Find Mechanics Button
            val isReady = locationState is LocationState.Success
            Button(
                onClick = {
                    currentLocation?.let { loc ->
                        onLocationFound(loc.latitude, loc.longitude)   // ← lambda call
                    }
                },
                enabled  = isReady,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = ButtonDefaults.buttonColors(
                    containerColor         = if (isReady) Color(0xFFE85D1A) else Color(0xFF1C2B3A),
                    disabledContainerColor = Color(0xFF1C2B3A)
                )
            ) {
                Icon(Icons.Default.Search, null, tint = Color.White,
                    modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    if (isReady) "Find Nearby Mechanics" else "Getting your location...",
                    color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun GPSStat(label: String, value: String,
                    icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = Color(0xFFE85D1A), modifier = Modifier.size(20.dp))
        Spacer(Modifier.height(4.dp))
        Text(label, color = Color(0xFF8FA4BA), fontSize = 10.sp)
        Text(value, color = Color(0xFFEEF2F7), fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}
