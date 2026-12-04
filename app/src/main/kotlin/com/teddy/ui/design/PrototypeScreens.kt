package com.teddy.ui.design

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.ceil

// ---- ChatMessageArea.kt ----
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

// ---- ChatMessageScreenPrototype.kt ----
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

// ---- ChatListPrototype.kt ----
private val ListGreen = Color(0xFF1DAB61)
private val ListBlue = Color(0xFF009DE2)
private const val SINGLE_TICK = "M15.01 3.316l-.478-.372a.365.365 0 0 0-.51.063L8.666 9.879a.32.32 0 0 1-.484.033l-.358-.325a.319.319 0 0 0-.484.032l-.378.483a.418.418 0 0 0 .036.541l1.32 1.266c.143.14.361.125.484-.033l6.272-8.048a.366.366 0 0 0-.064-.512z"
private const val DOUBLE_TICK = "M15.01 3.316l-.478-.372a.365.365 0 0 0-.51.063L8.666 9.879a.32.32 0 0 1-.484.033l-.358-.325a.319.319 0 0 0-.484.032l-.378.483a.418.418 0 0 0 .036.541l1.32 1.266c.143.14.361.125.484-.033l6.272-8.048a.366.366 0 0 0-.064-.512zm-4.1 0l-.478-.372a.365.365 0 0 0-.51.063L4.566 9.879a.32.32 0 0 1-.484.033L1.891 7.769a.366.366 0 0 0-.515.006l-.423.433a.364.364 0 0 0 .006.514l3.258 3.185c.143.14.361.125.484-.033l6.272-8.048a.365.365 0 0 0-.063-.51z"
private const val PENDING_CLOCK = "M8 1.5A6.5 6.5 0 1 0 14.5 8 6.508 6.508 0 0 0 8 1.5zm0 11.7A5.2 5.2 0 1 1 13.2 8 5.206 5.206 0 0 1 8 13.2zm.65-8.45h-1.3v3.9l3.25 1.95.65-1.07-2.6-1.53V4.75z"

private data class SampleChat(
    val id: Int, val name: String, val time: String, val message: String,
    val tick: String = "none", val unread: Int = 0, val media: String? = null,
    val verified: Boolean = false, val initials: String, val avatar: Color
)

private fun initialChats() = listOf(
    SampleChat(1, "Teddy Ahsan", "6:07 PM", "Hello", "sent", initials = "TA", avatar = Color(0xFF334155)),
    SampleChat(2, "Riya Apu", "5:42 PM", "Video call", unread = 1, media = "video", initials = "RA", avatar = Color(0xFFEAB308)),
    SampleChat(3, "+1 (848) 227-9987", "11/30/26", "Verification code message…", initials = "✓", avatar = Color(0xFFE8F8EE)),
    SampleChat(4, "Tasdit", "7/4/26", "You reacted 🥺 to a message", initials = "T", avatar = Color(0xFF475569)),
    SampleChat(5, "Shakila apu", "11/28/26", "dekhi", "read", initials = "SA", avatar = Color(0xFF15803D)),
    SampleChat(6, "WhatsApp", "11/18/26", "Send Meta AI a photo for quick answers 📸…", initials = "◉", avatar = Color(0xFF25D366)),
    SampleChat(7, "Facebook", "10/1/26", "Keep your account secure.", initials = "f", avatar = Color(0xFF1877F2)),
    SampleChat(8, "Meta AI", "6/21/26", "Gaibandhay Asr er azan…", verified = true, initials = "✦", avatar = Color(0xFF7C3AED)),
    SampleChat(9, "Motiyar Vai", "4/24/26", "Photo", media = "photo", initials = "MV", avatar = Color(0xFF166534)),
    SampleChat(10, "Sriti Studio", "4/14/26", "Hons_Admission_Test_Admit_Card…", "delivered", media = "doc", initials = "S", avatar = Color(0xFFE0E7FF))
)

@Composable
fun ChatListPrototypeScreen() {
    val chats = remember { mutableStateListOf<SampleChat>().apply { addAll(initialChats()) } }
    var query by remember { mutableStateOf("") }
    var dark by remember { mutableStateOf(false) }
    var bounds by remember { mutableStateOf(false) }
    var tab by remember { mutableStateOf("chats") }
    var active by remember { mutableStateOf("Tap any chat row to cycle its tick state") }
    var firstState by remember { mutableStateOf("SENT") }
    val bg = if (dark) Color(0xFF0B141A) else Color.White
    val primary = if (dark) Color(0xFFE9EDEF) else Color(0xFF111B21)
    val secondary = if (dark) Color(0xFF8696A0) else Color(0xFF667781)

    MaterialTheme {
        Column(Modifier.fillMaxSize().background(bg).safeDrawingPadding().verticalScroll(rememberScrollState())) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 5.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("7:28  ▣  ▶", color = primary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                Text("VoLTE  ◢  ▰  56%", color = secondary, fontSize = 10.sp)
            }
            Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 12.dp, top = 7.dp, bottom = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(when (tab) { "chats" -> "WhatsApp"; "updates" -> "Updates"; "communities" -> "Communities"; "calls" -> "Calls"; else -> "Settings" },
                    color = if (tab == "chats" && !dark) ListGreen else primary, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                ActionChip(if (dark) "🌙 Dark" else "☀️ Light", dark, dark) { dark = !dark }
                Text("⋮", color = primary, fontSize = 25.sp, modifier = Modifier.clickable { active = "Overflow menu: New group · Linked devices · Settings" }.padding(horizontal = 10.dp))
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp).clip(CircleShape).background(if (dark) Color(0xFF202C33) else Color(0xFFF6F5F3)).padding(horizontal = 14.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("⌕", color = secondary, fontSize = 21.sp)
                Spacer(Modifier.width(9.dp))
                BasicTextField(query, { query = it }, Modifier.weight(1f), singleLine = true, cursorBrush = SolidColor(ListGreen),
                    textStyle = TextStyle(color = primary, fontSize = 14.sp), decorationBox = { inner ->
                        if (query.isEmpty()) Text("Ask Meta AI or Search", color = secondary, fontSize = 14.sp)
                        inner()
                    })
                if (query.isNotEmpty()) Text("×", color = secondary, modifier = Modifier.clickable { query = "" })
            }
            Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("CHATS", color = secondary, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.weight(1f))
                Text("Bounds", color = secondary, fontSize = 11.sp)
                Spacer(Modifier.width(5.dp))
                ActionChip(if (bounds) "ON" else "OFF", bounds, dark) { bounds = !bounds }
            }
            val visible = chats.filter { it.name.contains(query, true) || it.message.contains(query, true) }
            visible.forEach { chat ->
                ChatRow(chat, dark, bounds) {
                    val state = if (chat.unread > 0) "unread" else chat.tick
                    val cycle = listOf("sent", "delivered", "read", "unread")
                    val next = if (state == "none") "sent" else cycle[(cycle.indexOf(state) + 1) % cycle.size]
                    val changed = if (next == "unread") chat.copy(tick = "none", unread = 1) else chat.copy(tick = next, unread = 0)
                    val i = chats.indexOfFirst { it.id == chat.id }
                    if (i >= 0) chats[i] = changed
                    active = "${chat.name}: ${next.uppercase()}"
                    if (chat.id == 1) firstState = next.uppercase()
                }
                Box(Modifier.fillMaxWidth().padding(start = 76.dp).height(0.7.dp).background(if (dark) Color(0xFF1F2C34) else Color(0xFFE9EDEF)))
            }
            if (visible.isEmpty()) Text("No chats found", color = secondary, fontSize = 13.sp, modifier = Modifier.padding(24.dp))
            Row(Modifier.fillMaxWidth().height(68.dp).border(0.6.dp, if (dark) Color(0xFF1F2C34) else Color(0xFFE9EDEF)), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                listOf("chats" to "▤", "updates" to "◉", "communities" to "♧", "calls" to "⌕", "you" to "☻").forEach { (key, glyph) ->
                    val selected = tab == key
                    Column(Modifier.weight(1f).clickable { tab = key; active = "Tab: ${key.replaceFirstChar { it.uppercase() }}" }, horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(58.dp, 30.dp).clip(CircleShape).background(if (selected) Color(0xFFD8FDD2) else Color.Transparent), contentAlignment = Alignment.Center) {
                            Text(glyph, color = if (selected) Color(0xFF0A332C) else secondary, fontSize = 20.sp)
                        }
                        Text(when (key) { "chats" -> "Chats"; "updates" -> "Updates"; "communities" -> "Communities"; "calls" -> "Calls"; else -> "You" },
                            color = primary, fontSize = 11.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
                    }
                }
            }
            Column(Modifier.fillMaxWidth().background(if (dark) Color(0xFF111B21) else Color(0xFFF0F4F8)).padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("TICK STATE LAB", color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp)
                    Spacer(Modifier.weight(1f))
                    Text(firstState, color = ListGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Text("Tap a row to cycle its state, or set the first row directly.", color = secondary, fontSize = 11.sp)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("pending" to "◷ Pending", "sent" to "✓ Sent", "delivered" to "✓✓ Delivered", "read" to "✓✓ Read", "unread" to "● Unread 1", "unread12" to "● Unread 12").forEach { (state, label) ->
                        ActionChip(label, firstState.equals(state, true), dark) {
                            val first = chats[0]
                            chats[0] = when (state) {
                                "unread" -> first.copy(tick = "none", unread = 1)
                                "unread12" -> first.copy(tick = "none", unread = 12)
                                else -> first.copy(tick = state, unread = 0)
                            }
                            firstState = state.uppercase()
                            active = "Teddy Ahsan: ${state.uppercase()}"
                        }
                    }
                }
                Spacer(Modifier.height(7.dp))
                Text(active, color = secondary, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun ChatRow(chat: SampleChat, dark: Boolean, bounds: Boolean, onClick: () -> Unit) {
    val primary = if (dark) Color(0xFFE9EDEF) else Color(0xFF111B21)
    val secondary = if (dark) Color(0xFF8696A0) else Color(0xFF667781)
    val unread = chat.unread > 0
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(48.dp).clip(CircleShape).background(chat.avatar).then(if (bounds) Modifier.border(1.dp, Color(0xFF8B5CF6), CircleShape) else Modifier), contentAlignment = Alignment.Center) {
            Text(chat.initials, color = if (chat.id == 3 || chat.id == 10) Color(0xFF6366F1) else Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                    Text(chat.name, color = primary, fontSize = 15.5.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    if (chat.verified) Text(" ✦", color = ListBlue, fontSize = 13.sp)
                }
                Text(chat.time, color = if (unread) ListGreen else secondary, fontSize = 11.5.sp, fontWeight = if (unread) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = if (bounds) Modifier.border(1.dp, Color(0xFFF97316), RoundedCornerShape(3.dp)) else Modifier)
            }
            Spacer(Modifier.height(2.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                if (chat.tick != "none") {
                    WhatsAppTick(chat.tick, dark, if (bounds) Modifier.border(1.dp, ListBlue, RoundedCornerShape(3.dp)) else Modifier)
                    Spacer(Modifier.width(4.dp))
                }
                if (chat.media != null) {
                    Text(when (chat.media) { "video" -> "▣"; "photo" -> "▧"; else -> "▤" }, color = secondary, fontSize = 13.sp)
                    Spacer(Modifier.width(4.dp))
                }
                Text(chat.message, Modifier.weight(1f), color = secondary, fontSize = 13.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (unread) {
                    Spacer(Modifier.width(6.dp))
                    Box(Modifier.widthIn(min = 20.dp).height(20.dp).background(ListGreen, CircleShape).padding(horizontal = 6.dp), contentAlignment = Alignment.Center) {
                        Text(chat.unread.toString(), color = Color.White, fontSize = 11.sp, lineHeight = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun WhatsAppTick(state: String, dark: Boolean, modifier: Modifier = Modifier) {
    val path = when (state) { "pending" -> PENDING_CLOCK; "sent" -> SINGLE_TICK; else -> DOUBLE_TICK }
    val tint = when { state == "read" -> ListBlue; dark -> Color(0xFF8696A0); else -> Color(0xFF667781) }
    val image = remember(path) {
        ImageVector.Builder("WhatsAppTick", 16.dp, 15.dp, 16f, 15f)
            .addPath(PathParser().parsePathString(path).toNodes(), fill = SolidColor(Color.White)).build()
    }
    Icon(image, contentDescription = state, tint = tint, modifier = modifier.size(16.dp, 15.dp))
}

@Composable
private fun ActionChip(label: String, selected: Boolean, dark: Boolean, onClick: () -> Unit) {
    val bg = if (selected) { if (dark) Color(0xFF1F3A31) else Color(0xFFD8FDD2) } else if (dark) Color(0xFF202C33) else Color.White
    val fg = if (selected) { if (dark) Color(0xFF9BE7B4) else Color(0xFF0A332C) } else if (dark) Color(0xFFE9EDEF) else Color(0xFF334155)
    Surface(Modifier.clickable(onClick = onClick), color = bg, shape = RoundedCornerShape(10.dp),
        border = androidx.compose.foundation.BorderStroke(0.7.dp, if (dark) Color(0xFF33434D) else Color(0xFFE2E8F0))) {
        Text(label, color = fg, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp))
    }
}

// ---- ChatHeaderStatusPrototype.kt ----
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
