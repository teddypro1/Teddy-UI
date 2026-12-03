package com.teddy.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val OutgoingBubbleColor = Color(0xFFD9FDD3)
private val MessageTextColor = Color(0xFF111B21)
private val MessageTimeColor = Color(0xFF667781)
private val MessageTickColor = Color(0xFF53BDEB)

/** Static sample timeline for visual refinement; no repository or backend data. */
@Composable
fun ChatMessageArea(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(start = 4.dp, end = 4.dp, top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChatEncryptionNotice()
        ChatDateSeparator("Today")

        IncomingMessageBubble(
            message = "Swipe left or right to preview more themes 🎨✨",
            timestamp = "4:34 PM"
        )

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            OutgoingMessageBubble(
                message = "This will replace your existing default chat theme. Only you see your chat themes.",
                timestamp = "4:34 PM"
            )
        }

        IncomingMessageBubble(
            message = "That looks great! The new chat theme feels much cleaner.",
            timestamp = "4:35 PM"
        )

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            OutgoingMessageBubble(
                message = "Glad you like it 😊",
                timestamp = "4:36 PM"
            )
        }
    }
}
