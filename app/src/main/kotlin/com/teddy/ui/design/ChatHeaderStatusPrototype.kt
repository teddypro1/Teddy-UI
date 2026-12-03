package com.teddy.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Isolated prototype for the missing Chat Header presence subtitle.
 * The existing Teddy-WebApp header already has the base avatar/name/actions;
 * this experiment focuses on the additional Online / Last seen line.
 */
@Composable
fun ChatHeaderStatusPrototypeScreen() {
    var presence by remember { mutableStateOf("Online") }
    var actionFeedback by remember { mutableStateOf("Choose a presence state to compare the header.") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = 28.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Chat Header — Presence",
            modifier = Modifier.padding(horizontal = 20.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Existing header layout with the missing presence subtitle added.",
            modifier = Modifier.padding(horizontal = 20.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        ChatHeaderPresencePrototype(
            displayName = "Teddy Ahsan",
            presenceText = presence,
            onBack = { actionFeedback = "Back action tapped (prototype only)." },
            onVideoCall = { actionFeedback = "Video call action tapped (prototype only)." },
            onVoiceCall = { actionFeedback = "Voice call action tapped (prototype only)." },
            onMoreAction = { actionFeedback = it }
        )

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Presence states", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = {
                    presence = "Online"
                    actionFeedback = "Online state preview."
                }) { Text("Online") }
                TextButton(onClick = {
                    presence = "last seen today at 10:42 AM"
                    actionFeedback = "Last seen state preview."
                }) { Text("Last seen") }
            }
            Text(
                text = actionFeedback,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ChatHeaderPresencePrototype(
    displayName: String,
    presenceText: String,
    onBack: () -> Unit,
    onVideoCall: () -> Unit,
    onVoiceCall: () -> Unit,
    onMoreAction: (String) -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
                Text("‹", fontSize = 30.sp, color = MaterialTheme.colorScheme.onSurface)
            }

            Box(
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = displayName.firstOrNull()?.uppercase() ?: "?",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 9.dp, end = 2.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = displayName,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 17.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = presenceText,
                    color = if (presenceText == "Online") MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    lineHeight = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(onClick = onVideoCall, modifier = Modifier.size(40.dp)) {
                Text("▣", fontSize = 20.sp, color = MaterialTheme.colorScheme.onSurface)
            }
            Spacer(Modifier.width(2.dp))
            IconButton(onClick = onVoiceCall, modifier = Modifier.size(40.dp)) {
                Text("☎", fontSize = 21.sp, color = MaterialTheme.colorScheme.onSurface)
            }
            Box {
                IconButton(onClick = { menuExpanded = true }, modifier = Modifier.size(40.dp)) {
                    Text("⋮", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                }
                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false }
                ) {
                    listOf("View contact", "Search", "Mute notifications").forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item) },
                            onClick = {
                                menuExpanded = false
                                onMoreAction("$item selected (prototype only).")
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Chat Header — Online", showBackground = true, widthDp = 360)
@Composable
private fun ChatHeaderPresencePreview() {
    MaterialTheme {
        ChatHeaderPresencePrototype(
            displayName = "Teddy Ahsan",
            presenceText = "Online",
            onBack = {},
            onVideoCall = {},
            onVoiceCall = {},
            onMoreAction = {}
        )
    }
}
