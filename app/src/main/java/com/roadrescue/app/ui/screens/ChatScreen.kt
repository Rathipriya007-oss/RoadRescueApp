package com.roadrescue.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roadrescue.app.ui.theme.CardDark
import com.roadrescue.app.ui.theme.DarkNavy
import com.roadrescue.app.ui.theme.DeepOrange
import com.roadrescue.app.ui.theme.MidnightBlue
import com.roadrescue.app.ui.theme.OrangeRed
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: String
)

val botReplies = listOf(
    "Hello! I'm your Road Rescue assistant. How can I help you today? 🚗",
    "I can help you find nearby mechanics, track your service request, or answer any questions!",
    "Your safety is our priority. A mechanic has been notified and is on their way! 🔧",
    "Estimated arrival time is approximately 12–15 minutes. Please stay safe in your vehicle.",
    "I've sent your location to the nearest available mechanic. You'll receive a confirmation shortly.",
    "Is there anything else I can assist you with? We're here 24/7! 😊",
    "Thank you for using Road Rescue. Don't hesitate to reach out anytime!",
    "I understand your concern. Let me escalate this to a senior technician right away.",
    "Your case ID is #RR-20260420. Please keep this for future reference.",
    "Great news! A highly rated mechanic — AutoFix Pro (4.8⭐) — has accepted your request!"
)

fun getCurrentTime(): String {
    val hour = (8..18).random()
    val minute = (0..59).random()
    return "${hour}:${minute.toString().padStart(2, '0')} ${if (hour < 12) "AM" else "PM"}"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(onBackClick: () -> Unit) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                "Hello! Welcome to Road Rescue Support 👋 How can I assist you today?",
                isUser = false,
                timestamp = "12:00 PM"
            )
        )
    }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var botReplyIndex by remember { mutableStateOf(1) }
    var isTyping by remember { mutableStateOf(false) }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    fun sendMessage() {
        val text = inputText.trim()
        if (text.isBlank()) return
        messages.add(ChatMessage(text, isUser = true, timestamp = getCurrentTime()))
        inputText = ""
        isTyping = true
        scope.launch {
            delay(1200)
            isTyping = false
            val reply = botReplies.getOrElse(botReplyIndex % botReplies.size) { botReplies[0] }
            messages.add(ChatMessage(reply, isUser = false, timestamp = getCurrentTime()))
            botReplyIndex++
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    brush = Brush.linearGradient(
                                        colors = listOf(OrangeRed, DeepOrange)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Build, null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("RR Support Bot", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
                            Text(
                                if (isTyping) "typing..." else "● Online",
                                fontSize = 12.sp,
                                color = if (isTyping) Color.White.copy(0.55f) else Color(0xFF4CAF50)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavy)
            )
        },
        containerColor = MidnightBlue
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Message list
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { message ->
                    ChatBubble(message = message)
                }
                if (isTyping) {
                    item {
                        TypingIndicator()
                    }
                }
            }

            // Input bar
            Surface(
                color = DarkNavy,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text(
                                "Type your message...",
                                color = Color.White.copy(alpha = 0.40f),
                                fontSize = 14.sp
                            )
                        },
                        shape = RoundedCornerShape(28.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = OrangeRed,
                            unfocusedBorderColor = Color.White.copy(0.15f),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = OrangeRed,
                            focusedContainerColor = CardDark,
                            unfocusedContainerColor = CardDark
                        ),
                        maxLines = 3,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { sendMessage() })
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    // Voice button
                    IconButton(
                        onClick = { /* voice placeholder */ },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(CardDark)
                    ) {
                        Icon(Icons.Default.Mic, "Voice", tint = OrangeRed.copy(alpha = 0.80f))
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Send button
                    IconButton(
                        onClick = { sendMessage() },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(OrangeRed, DeepOrange)
                                )
                            )
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, "Send", tint = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage) {
    val isUser = message.isUser
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isUser) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(listOf(OrangeRed, DeepOrange))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Build, null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp,
                            bottomStart = if (isUser) 20.dp else 4.dp,
                            bottomEnd = if (isUser) 4.dp else 20.dp
                        )
                    )
                    .background(
                        if (isUser)
                            Brush.linearGradient(colors = listOf(OrangeRed, DeepOrange))
                        else
                            Brush.linearGradient(colors = listOf(CardDark, CardDark))
                    )
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Text(
                    text = message.text,
                    fontSize = 14.sp,
                    color = Color.White,
                    lineHeight = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = message.timestamp,
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.35f)
            )
        }

        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2E3D4F)),
                contentAlignment = Alignment.Center
            ) {
                Text("U", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
fun TypingIndicator() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(OrangeRed, DeepOrange))),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Build, null, tint = Color.White, modifier = Modifier.size(16.dp))
        }
        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomEnd = 20.dp, bottomStart = 4.dp))
                .background(CardDark)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text("• • •", fontSize = 16.sp, color = Color.White.copy(0.60f), letterSpacing = 3.sp)
        }
    }
}
