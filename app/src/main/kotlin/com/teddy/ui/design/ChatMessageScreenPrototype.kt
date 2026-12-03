package com.teddy.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Full conversation screen composed entirely from local sample state. */
@Composable
fun ChatMessageScreenPrototypeScreen() {
    var draft by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF7F2EA)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        ChatHeader(
            displayName = "Teddy Ahsan",
            onBack = { feedback = "Back tapped — prototype only." },
            onVideoCall = { feedback = "Video call tapped — prototype only." },
            onVoiceCall = { feedback = "Voice call tapped — prototype only." },
            onMenuAction = { feedback = "$it — prototype only." }
        )

        Box(Modifier.weight(1f).fillMaxWidth()) {
            ChatWallpaper(Modifier.fillMaxSize())
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp, vertical = 4.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ChatMessageArea(Modifier.fillMaxWidth())
            }
        }

        Surface(color = Color.White, shadowElevation = 2.dp) {
            Column(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { feedback = "Attachment control — prototype only." }) {
                        Text("＋", fontSize = 24.sp, color = Color(0xFF54656F))
                    }
                    OutlinedTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Write a message") },
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                        maxLines = 4
                    )
                    Surface(
                        modifier = Modifier.size(48.dp),
                        color = if (draft.isBlank()) Color(0xFFE8EDEF) else Color(0xFF00A884),
                        shape = CircleShape,
                        onClick = {
                            feedback = if (draft.isBlank()) "Type a sample message first."
                            else "Send tapped — prototype only; no message was sent."
                            draft = ""
                        }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("➤", color = if (draft.isBlank()) Color(0xFF667781) else Color.White, fontSize = 20.sp)
                        }
                    }
                }
                if (feedback.isNotBlank()) {
                    Text(
                        feedback,
                        modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, bottom = 6.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}

@Preview(name = "Chat Message Screen — UI/UX Lab", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun ChatMessageScreenPrototypePreview() {
    MaterialTheme {
        ChatMessageScreenPrototypeScreen()
    }
}
