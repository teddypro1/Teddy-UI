package com.teddy.ui.design

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val BUBBLE_TAIL_WIDTH = 8.dp

private enum class SampleMessageSender { INCOMING, OUTGOING }

private data class SampleChatMessage(
    val sender: SampleMessageSender,
    val message: String,
    val timestamp: String
)

/** Static sample timeline for visual refinement; no repository or backend data. */
@Composable
fun ChatMessageArea(modifier: Modifier = Modifier) {
    val messages = listOf(
        SampleChatMessage(SampleMessageSender.INCOMING, "Swipe left or right to preview more themes 🎨✨", "4:34 PM"),
        SampleChatMessage(SampleMessageSender.INCOMING, "You can explore the available styles before choosing one.", "4:34 PM"),
        SampleChatMessage(SampleMessageSender.OUTGOING, "This will replace your existing default chat theme. Only you see your chat themes.", "4:35 PM"),
        SampleChatMessage(SampleMessageSender.OUTGOING, "Glad you like it 😊", "4:36 PM"),
        SampleChatMessage(SampleMessageSender.INCOMING, "That looks great! The new chat theme feels much cleaner.", "4:37 PM")
    )

    Column(modifier = modifier.fillMaxSize().padding(start = 4.dp, end = 4.dp, top = 8.dp)) {
        ChatEncryptionNotice()
        ChatDateSeparator("Today")

        messages.forEachIndexed { index, item ->
            val isFirstInSenderGroup = index == 0 || messages[index - 1].sender != item.sender
            Spacer(Modifier.height(if (isFirstInSenderGroup) 8.dp else 3.dp))

            when (item.sender) {
                SampleMessageSender.INCOMING -> IncomingMessageBubble(
                    message = item.message,
                    timestamp = item.timestamp,
                    showTail = isFirstInSenderGroup,
                    tailWidth = BUBBLE_TAIL_WIDTH,
                    modifier = if (isFirstInSenderGroup) {
                        Modifier
                    } else {
                        // Align the no-tail bubble body with the body edge of
                        // the group's first bubble, past its left-side tail.
                        Modifier.offset(x = BUBBLE_TAIL_WIDTH)
                    }
                )
                SampleMessageSender.OUTGOING -> Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isFirstInSenderGroup) Modifier
                            else Modifier.padding(end = BUBBLE_TAIL_WIDTH)
                        ),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutgoingMessageBubble(
                        message = item.message,
                        timestamp = item.timestamp,
                        showTail = isFirstInSenderGroup,
                        tailWidth = BUBBLE_TAIL_WIDTH
                    )
                }
            }
        }
    }
}
