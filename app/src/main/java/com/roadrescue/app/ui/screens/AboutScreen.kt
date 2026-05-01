package com.roadrescue.app.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roadrescue.app.ui.theme.CardDark
import com.roadrescue.app.ui.theme.DarkNavy
import com.roadrescue.app.ui.theme.DeepOrange
import com.roadrescue.app.ui.theme.OrangeRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "About Road Rescue",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavy)
            )
        },
        containerColor = DarkNavy
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Hero banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(OrangeRed, DeepOrange, Color(0xFFFF8C42))
                            )
                        )
                        .padding(28.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Build,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(38.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "ROAD RESCUE",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 2.sp
                        )
                        Text(
                            "Version 1.0.0",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.70f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Mission section
            SectionTitle("Our Mission")
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark)
            ) {
                Text(
                    text = "Road Rescue is your trusted emergency roadside companion. " +
                            "We connect stranded drivers with nearby certified mechanics " +
                            "within minutes — so you're never left helpless on the road.\n\n" +
                            "Whether it's a flat tire, dead battery, engine trouble, or any " +
                            "other emergency, Road Rescue puts expert help right at your fingertips, " +
                            "24 hours a day, 7 days a week.",
                    fontSize = 15.sp,
                    color = Color.White.copy(alpha = 0.80f),
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(18.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Features
            SectionTitle("Key Features")
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FeatureItem(Icons.Default.LocationOn, "Real-Time Location Detection", "Pinpoints your exact location automatically")
                FeatureItem(Icons.Default.Speed, "Fast Response", "Connect with a mechanic in under 3 minutes")
                FeatureItem(Icons.Default.Shield, "Verified Mechanics Only", "All service providers are background-checked")
                FeatureItem(Icons.Default.HeadsetMic, "24/7 Chat Support", "AI-powered support assistant always available")
                FeatureItem(Icons.Default.CheckCircle, "Transparent Pricing", "No hidden fees or surprise charges")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Contact
            SectionTitle("Contact & Support")
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = CardDark)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    ContactRow(label = "Email", value = "support@roadrescue.app")
                    Spacer(modifier = Modifier.height(10.dp))
                    ContactRow(label = "Phone", value = "+1 (800) ROAD-HELP")
                    Spacer(modifier = Modifier.height(10.dp))
                    ContactRow(label = "Website", value = "www.roadrescue.app")
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "© 2026 Road Rescue Inc. All rights reserved.",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.35f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = OrangeRed
    )
}

@Composable
private fun FeatureItem(icon: ImageVector, title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardDark)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(OrangeRed.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = OrangeRed, modifier = Modifier.size(22.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                Text(description, fontSize = 12.sp, color = Color.White.copy(alpha = 0.55f))
            }
        }
    }
}

@Composable
private fun ContactRow(label: String, value: String) {
    Row {
        Text(
            text = "$label: ",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = OrangeRed
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.75f)
        )
    }
}
