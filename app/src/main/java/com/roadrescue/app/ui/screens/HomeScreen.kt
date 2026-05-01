package com.roadrescue.app.ui.screens
// ============================================================
//  HomeScreen.kt — FIXED VERSION
//  Place in: app/src/main/java/com/roadrescue/app/ui/screens/
// ============================================================

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onGetStarted: () -> Unit      // ← lambda, NOT NavController
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0A1520), Color(0xFF0D1B2A), Color(0xFF1A1A2E))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // ── Logo ──────────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE85D1A)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Build,
                    contentDescription = null,
                    tint     = Color.White,
                    modifier = Modifier.size(52.dp)
                )
            }

            Spacer(Modifier.height(36.dp))

            // ── Title ─────────────────────────────────────────
            Text(
                "ROAD  RESCUE",
                color      = Color(0xFFEEF2F7),
                fontSize   = 32.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Emergency Roadside Help,\nAnytime. Anywhere.",
                color     = Color(0xFF8FA4BA),
                fontSize  = 15.sp,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(Modifier.height(16.dp))

            // ── Divider ───────────────────────────────────────
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(3.dp)
                    .background(Color(0xFFE85D1A), RoundedCornerShape(2.dp))
            )

            Spacer(Modifier.height(60.dp))

            // ── Get Started Button ────────────────────────────
            Button(
                onClick  = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape  = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE85D1A))
            ) {
                Text(
                    "GET STARTED",
                    fontSize      = 16.sp,
                    fontWeight    = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color         = Color.White
                )
            }

            Spacer(Modifier.height(20.dp))

            // ── Tag line ──────────────────────────────────────
            Text(
                "Fast  •  Reliable  •  24/7 Support",
                color    = Color(0xFF8FA4BA),
                fontSize = 12.sp
            )
        }

        // ── Voice Assistant FAB ───────────────────────────────
        FloatingActionButton(
            onClick           = { /* voice assistant UI only */ },
            modifier          = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            containerColor    = Color(0xFFE85D1A),
            contentColor      = Color.White,
            shape             = CircleShape
        ) {
            Icon(Icons.Default.Mic, contentDescription = "Voice Assistant")
        }
    }
}
