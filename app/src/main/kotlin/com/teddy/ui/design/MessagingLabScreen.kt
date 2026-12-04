package com.teddy.ui.design

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material3.ripple
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import kotlinx.coroutines.flow.collect
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private data class LabMessage(
    val id: Long, val body: String, val time: String,
    val outgoing: Boolean, val delivery: String = "none"
)

private data class LabConversation(
    val id: String, val name: String, val initials: String,
    val avatarColor: Color, val preview: String, val time: String,
    val unread: Int = 0, val online: Boolean = false,
    val draft: Boolean = false, val outgoing: Boolean = false,
    val delivery: String = "none"
)

private val labAvatarPalette = listOf(
    Color(0xFFDCE8F5), Color(0xFFF5E4D7), Color(0xFFE4E1F4), Color(0xFFDDEDE4),
    Color(0xFFF5E5EC), Color(0xFFE8E9D9), Color(0xFFDDEBF0), Color(0xFFF2E3D3)
)

private fun initialLabConversations() = listOf(
    LabConversation("teddy", "Teddy Ahsan", "TA", labAvatarPalette[0], "Hello! How are you?", "6:07 PM", online = true, outgoing = true, delivery = "read"),
    LabConversation("riya", "Riya Apu", "RA", labAvatarPalette[1], "Video call", "5:42 PM", unread = 1),
    LabConversation("tasdit", "Tasdit", "T", labAvatarPalette[2], "You reacted 🥺 to a message", "Yesterday"),
    LabConversation("shakila", "Shakila apu", "SA", labAvatarPalette[3], "dekhi", "Yesterday", outgoing = true, delivery = "delivered"),
    LabConversation("motiyar", "Motiyar Vai", "MV", labAvatarPalette[4], "Photo", "Monday"),
    LabConversation("sriti", "Sriti Studio", "SS", labAvatarPalette[5], "Admission test admit card", "Sunday", unread = 2),
    LabConversation("facebook", "Facebook", "f", Color(0xFF1877F2), "Keep your account secure.", "11/28/26")
)

private fun initialLabMessages(): SnapshotStateList<LabMessage> = mutableStateListOf(
    LabMessage(1, "Assalamu alaikum! Kemon acho?", "4:32 PM", false),
    LabMessage(2, "Walaikum assalam. Alhamdulillah bhalo achi 😊", "4:33 PM", true, "read"),
    LabMessage(3, "Teddy app-er chat UI ta dekhecho?", "4:34 PM", false),
    LabMessage(4, "Haan, ami ekhon UI/UX test korchi.", "4:35 PM", true, "delivered"),
    LabMessage(5, "Great! Message send kore different state-o check koro.", "4:36 PM", false),
    LabMessage(6, "Sure, test korchi 👍", "4:37 PM", true, "sent")
)

@Composable
fun TeddyMessagingLabScreen() {
    val conversations = remember {
        mutableStateListOf<LabConversation>().apply { addAll(initialLabConversations()) }
    }
    val messagesByChat = remember {
        mutableStateMapOf<String, SnapshotStateList<LabMessage>>().apply {
            put("teddy", initialLabMessages())
            put("riya", mutableStateListOf(
                LabMessage(20, "Hi! Are you free now?", "5:39 PM", false),
                LabMessage(21, "I'll call you in a bit.", "5:40 PM", true, "read")
            ))
            put("tasdit", mutableStateListOf(
                LabMessage(30, "The new design looks good.", "Yesterday", false),
                LabMessage(31, "Thank you!", "Yesterday", true, "read")
            ))
            put("shakila", mutableStateListOf(
                LabMessage(40, "Document ta peyecho?", "Monday", false),
                LabMessage(41, "Yes, dekhi.", "Monday", true, "delivered")
            ))
        }
    }
    var selectedChatId by remember { mutableStateOf<String?>(null) }
    BackHandler(enabled = selectedChatId != null) { selectedChatId = null }
    var listQuery by remember { mutableStateOf("") }
    var listTestPanel by remember { mutableStateOf(false) }
    var labNotice by remember { mutableStateOf("") }
    var nextMessageId by remember { mutableLongStateOf(100L) }

    val selectedConversation = conversations.firstOrNull { it.id == selectedChatId }
    val selectedMessages = selectedChatId?.let { messagesByChat[it] }

    if (selectedConversation == null || selectedMessages == null) {
        ChatListLab(
            conversations, listQuery, { listQuery = it }, listTestPanel,
            { listTestPanel = !listTestPanel }, labNotice,
            onOpenChat = { id ->
                selectedChatId = id
                listTestPanel = false
                labNotice = ""
                if (!messagesByChat.containsKey(id)) {
                    messagesByChat[id] = mutableStateListOf(
                        LabMessage(nextMessageId++, "Hi! This is a sample conversation.", "4:30 PM", false),
                        LabMessage(nextMessageId++, "Hello 👋", "4:31 PM", true, "read")
                    )
                }
                val index = conversations.indexOfFirst { it.id == id }
                if (index >= 0) conversations[index] = conversations[index].copy(unread = 0)
            },
            onSetFirstState = { state, unread ->
                if (conversations.isNotEmpty()) conversations[0] = conversations[0].copy(
                    delivery = state, outgoing = state != "none", unread = unread
                )
            },
            onNewChat = { labNotice = "New-chat flow is not connected in this UI-only mock." }
        )
    } else {
        ChatScreenLab(
            conversation = selectedConversation,
            messages = selectedMessages,
            onBack = { selectedChatId = null },
            nextMessageId = { nextMessageId++ },
            onMessageSent = { message ->
                selectedMessages.add(message)
                val index = conversations.indexOfFirst { it.id == selectedConversation.id }
                if (index >= 0) conversations[index] = conversations[index].copy(
                    preview = message.body, time = message.time, outgoing = true,
                    delivery = message.delivery, unread = 0
                )
            },
            onUpdateDelivery = { state ->
                val lastOutgoing = selectedMessages.indexOfLast { it.outgoing }
                if (lastOutgoing >= 0) selectedMessages[lastOutgoing] =
                    selectedMessages[lastOutgoing].copy(delivery = state)
                val index = conversations.indexOfFirst { it.id == selectedConversation.id }
                if (index >= 0) conversations[index] = conversations[index].copy(delivery = state)
            },
            onSimulateIncoming = {
                val incoming = LabMessage(
                    nextMessageId++, listOf("Got it!", "Okay, thank you 😊", "I'll check and let you know.", "Sounds good 👍").random(),
                    LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a")), false
                )
                selectedMessages.add(incoming)
                val index = conversations.indexOfFirst { it.id == selectedConversation.id }
                if (index >= 0) conversations[index] = conversations[index].copy(
                    preview = incoming.body, time = incoming.time, outgoing = false, delivery = "none"
                )
            }
        )
    }
}

@Composable
private fun ChatListLab(
    conversations: List<LabConversation>, query: String, onQueryChange: (String) -> Unit,
    testPanelVisible: Boolean, onToggleTestPanel: () -> Unit, notice: String,
    onOpenChat: (String) -> Unit, onSetFirstState: (String, Int) -> Unit, onNewChat: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val visible = conversations.filter { it.name.contains(query, true) || it.preview.contains(query, true) }
    Column(Modifier.fillMaxSize().background(Color.White).safeDrawingPadding()) {
        Surface(color = Color.White, modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth().height(56.dp).padding(start = 12.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("WhatsApp", color = Color(0xFF159B58), fontSize = 18.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = (-0.35).sp, modifier = Modifier.weight(1f))
                Box {
                    Text("⋮", color = Color(0xFF161616), fontSize = 25.sp,
                        modifier = Modifier.clickable { menuExpanded = true }.padding(horizontal = 8.dp))
                    DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                        DropdownMenuItem(
                            text = { Text(if (testPanelVisible) "Hide test states" else "Show test states") },
                            onClick = { menuExpanded = false; onToggleTestPanel() }
                        )
                    }
                }
            }
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 9.dp).height(46.dp)
                .clip(RoundedCornerShape(percent = 50)).background(Color(0xFFF5F4F2))
                .padding(start = 14.dp, end = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ChatListSearchGlyph()
            Spacer(Modifier.width(7.dp))
            Box(Modifier.weight(1f)) {
                if (query.isEmpty()) Text("Ask Meta AI or Search", color = Color(0xFF62686D), fontSize = 17.sp)
                BasicTextField(
                    value = query, onValueChange = onQueryChange, modifier = Modifier.fillMaxWidth(),
                    singleLine = true, cursorBrush = SolidColor(Color(0xFF1DAB61)),
                    textStyle = androidx.compose.ui.text.TextStyle(color = Color(0xFF111B21), fontSize = 17.sp)
                )
            }
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(40.dp)) {
                    Text("×", color = Color(0xFF667781), fontSize = 22.sp)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Box(Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(Modifier.fillMaxSize().background(Color.White), contentPadding = PaddingValues(bottom = 96.dp)) {
                itemsIndexed(visible, key = { _, item -> item.id }) { _, chat ->
                    ConversationLabRow(chat) { onOpenChat(chat.id) }
                    Box(Modifier.fillMaxWidth().padding(start = 76.dp).height(0.7.dp).background(Color(0xFFE9EDEF)))
                }
                if (visible.isEmpty()) item {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 36.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("No chats found", color = Color(0xFF334155), fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(5.dp))
                        Text("Try a different name or message", color = Color(0xFF667781), fontSize = 13.sp)
                    }
                }
                item { ChatListPrivacyFooter() }
            }
            Surface(
                onClick = onNewChat,
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = 18.dp, bottom = 16.dp)
                    .size(56.dp).semantics { contentDescription = "Start new chat" },
                shape = RoundedCornerShape(16.dp), color = Color(0xFF1FAF62), shadowElevation = 6.dp, tonalElevation = 0.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    NewChatFabGlyph()
                }
            }
        }
        if (testPanelVisible) {
            Column(Modifier.fillMaxWidth().background(Color(0xFFF0F4F8)).padding(horizontal = 12.dp, vertical = 9.dp)) {
                Text("CHAT LIST STATE LAB", color = Color(0xFF334155), fontSize = 10.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp)
                Spacer(Modifier.height(7.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(
                        Triple("pending", "◷ Pending", 0), Triple("sent", "✓ Sent", 0),
                        Triple("delivered", "✓✓ Delivered", 0), Triple("read", "✓✓ Read", 0),
                        Triple("none", "Unread 1", 1), Triple("none", "Unread 12", 12)
                    ).forEach { (state, label, unread) -> LabStateChip(label) { onSetFirstState(state, unread) } }
                }
            }
        }
        if (notice.isNotBlank()) Text(notice, color = Color(0xFF667781), fontSize = 11.sp,
            modifier = Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 14.dp, vertical = 5.dp))
    }
}

@Composable
private fun ConversationLabRow(chat: LabConversation, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed = interactionSource.collectIsPressedAsState().value
    val rowColor by animateColorAsState(
        if (pressed) Color(0xFFECEFEF) else Color.White,
        label = "conversation-row-pressed-background"
    )
    Row(
        Modifier.fillMaxWidth().height(76.dp).background(rowColor).clickable(
            interactionSource = interactionSource,
            indication = ripple(bounded = true, color = Color(0xFF667781)),
            onClick = onClick
        ).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(48.dp).clip(CircleShape).background(chat.avatarColor), contentAlignment = Alignment.Center) {
            Text(chat.initials, color = Color(0xFF334155),
                fontSize = if (chat.initials.length == 1) 29.sp else 27.sp, fontWeight = FontWeight.Medium)
            if (chat.online) Box(Modifier.align(Alignment.BottomEnd).size(13.dp)
                .background(Color.White, CircleShape).padding(2.dp).background(Color(0xFF25D366), CircleShape))
        }
        Column(Modifier.weight(1f).padding(start = 12.dp), verticalArrangement = Arrangement.Center) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(chat.name, Modifier.weight(1f), color = Color(0xFF111B21), fontSize = 15.5.sp,
                    lineHeight = 19.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(chat.time, Modifier.padding(start = 8.dp),
                    color = if (chat.unread > 0) Color(0xFF1DAB61) else Color(0xFF667781),
                    fontSize = 11.5.sp, fontWeight = if (chat.unread > 0) FontWeight.SemiBold else FontWeight.Normal, maxLines = 1)
            }
            Row(Modifier.fillMaxWidth().padding(top = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                if (chat.draft) Text("Draft: ", color = Color(0xFF159B58), fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                if (chat.outgoing && chat.delivery != "none") {
                    MessageStatusIndicator(chat.delivery, Modifier.padding(end = 4.dp).size(width = 19.dp, height = 16.dp))
                }
                Text(chat.preview, Modifier.weight(1f), color = Color(0xFF667781), fontSize = 13.5.sp,
                    lineHeight = 17.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (chat.unread > 0) {
                    Box(Modifier.padding(start = 6.dp).widthIn(min = 20.dp).height(20.dp)
                        .background(Color(0xFF1DAB61), CircleShape).padding(horizontal = 6.dp), contentAlignment = Alignment.Center) {
                        Text(if (chat.unread > 99) "99+" else chat.unread.toString(), color = Color.White,
                            fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatListSearchGlyph() {
    Canvas(Modifier.size(22.dp)) {
        val stroke = 2.dp.toPx()
        val radius = 5.9.dp.toPx()
        val center = Offset(size.width * 0.43f, size.height * 0.42f)
        drawCircle(Color(0xFF62686D), radius, center,
            style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
        drawLine(Color(0xFF62686D), Offset(center.x + radius * 0.72f, center.y + radius * 0.72f),
            Offset(size.width * 0.88f, size.height * 0.88f), stroke,
            cap = androidx.compose.ui.graphics.StrokeCap.Round)
    }
}

@Composable
private fun NewChatFabGlyph() {
    Canvas(Modifier.size(28.dp)) {
        val sx = size.width / 22f
        val sy = size.height / 22f
        val bubble = androidx.compose.ui.graphics.Path().apply {
            moveTo(6f * sx, 3f * sy)
            lineTo(17f * sx, 3f * sy)
            quadraticTo(19f * sx, 3f * sy, 19f * sx, 5f * sy)
            lineTo(19f * sx, 13.4f * sy)
            quadraticTo(19f * sx, 15.4f * sy, 17f * sx, 15.4f * sy)
            lineTo(10f * sx, 15.4f * sy)
            lineTo(5f * sx, 19f * sy)
            lineTo(6.2f * sx, 15.4f * sy)
            lineTo(5.8f * sx, 15.4f * sy)
            quadraticTo(4f * sx, 15.4f * sy, 4f * sx, 13.4f * sy)
            lineTo(4f * sx, 5f * sy)
            quadraticTo(4f * sx, 3f * sy, 6f * sx, 3f * sy)
            close()
        }
        drawPath(bubble, Color.White)
        val center = Offset(11.5f * sx, 9.2f * sy)
        val arm = 2.6f * minOf(sx, sy)
        val width = 1.55f * minOf(sx, sy)
        drawLine(Color(0xFF1FAF62), Offset(center.x - arm, center.y), Offset(center.x + arm, center.y),
            width, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        drawLine(Color(0xFF1FAF62), Offset(center.x, center.y - arm), Offset(center.x, center.y + arm),
            width, cap = androidx.compose.ui.graphics.StrokeCap.Round)
    }
}

@Composable
private fun ChatListPrivacyFooter() {
    Column(Modifier.fillMaxWidth().background(Color.White)) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE9EDEF)))
        Row(Modifier.fillMaxWidth().height(52.dp).padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Text("UI preview • Sample chats are stored in memory only",
                color = Color(0xFF667781), fontSize = 12.sp, lineHeight = 16.sp, maxLines = 2)
        }
    }
}

@Composable
private fun ChatScreenLab(
    conversation: LabConversation, messages: SnapshotStateList<LabMessage>, onBack: () -> Unit,
    nextMessageId: () -> Long, onMessageSent: (LabMessage) -> Unit,
    onUpdateDelivery: (String) -> Unit, onSimulateIncoming: () -> Unit
) {
    var draft by remember(conversation.id) { mutableStateOf("") }
    var testPanelVisible by remember(conversation.id) { mutableStateOf(false) }
    var online by remember(conversation.id) { mutableStateOf(conversation.online) }
    var typing by remember(conversation.id) { mutableStateOf(false) }
    var isComposing by remember(conversation.id) { mutableStateOf(false) }
    var anchoredToBottom by remember(conversation.id) { mutableStateOf(true) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val bottomThresholdPx = with(density) { 24.dp.toPx() }
    val nearBottomMinPx = with(density) { 96.dp.toPx() }
    val nearBottomMaxPx = with(density) { 168.dp.toPx() }
    val imeBottomPx = WindowInsets.ime.getBottom(density)
    // Accumulate only IME-driven viewport contractions while the reader is near the
    // latest messages. The coordinator applies the accumulated delta once per frame.
    var pendingViewportCompensationPx by remember(conversation.id) { mutableFloatStateOf(0f) }
    var isAutomaticScrollInProgress by remember(conversation.id) { mutableStateOf(false) }
    val isAtBottom by remember(bottomThresholdPx) {
        derivedStateOf {
            val info = listState.layoutInfo
            val last = info.visibleItemsInfo.lastOrNull()
            info.totalItemsCount == 0 || (last != null && last.index >= info.totalItemsCount - 1 &&
                last.offset + last.size <= info.viewportEndOffset + bottomThresholdPx)
        }
    }
    // Estimate the remaining content distance using measured visible item extents.
    // A small, viewport-relative window includes the last few messages but excludes
    // readers who have deliberately moved several messages up the conversation.
    val isNearBottom by remember(nearBottomMinPx, nearBottomMaxPx) {
        derivedStateOf {
            val info = listState.layoutInfo
            val visible = info.visibleItemsInfo
            val last = visible.lastOrNull()
            if (info.totalItemsCount == 0 || last == null) {
                true
            } else {
                val averageItemExtent = visible.sumOf { it.size }.toFloat() / visible.size
                val remainingItems = (info.totalItemsCount - last.index - 1).coerceAtLeast(0)
                val trailingGap = (info.viewportEndOffset - last.offset - last.size).coerceAtLeast(0)
                val estimatedDistanceToBottom = remainingItems * averageItemExtent + trailingGap
                val viewportHeight = (info.viewportEndOffset - info.viewportStartOffset).coerceAtLeast(0)
                val proximityWindow = (viewportHeight * 0.22f).coerceIn(nearBottomMinPx, nearBottomMaxPx)
                estimatedDistanceToBottom <= proximityWindow
            }
        }
    }

    // Queue new-message follow requests instead of starting a second scroll animation
    // independently of viewport compensation. The scroll coordinator below serializes both.
    val lastMessageViewportHeight = remember(conversation.id) { intArrayOf(0) }
    var pendingBottomFollow by remember(conversation.id) { mutableStateOf(false) }
    LaunchedEffect(conversation.id, messages.size) {
        // Re-evaluate proximity after the new item enters the list. This also
        // recovers a stale anchor when the reader was still within the latest-message
        // viewport window immediately before the incoming item was appended.
        if (messages.isNotEmpty() && (anchoredToBottom || isNearBottom)) {
            anchoredToBottom = true
            pendingBottomFollow = true
        }
    }

    var actionNotice by remember(conversation.id) { mutableStateOf("") }

    // Show the local typing status only while text is actively being entered.
    // An idle composer (even if left focused for minutes) must not look active.
    LaunchedEffect(draft) {
        if (draft.isBlank()) {
            isComposing = false
        } else {
            isComposing = true
            kotlinx.coroutines.delay(1_000L)
            isComposing = false
        }
    }

    // Edge-to-edge is enabled by the Activity. Apply system-safe insets first,
    // then the remaining IME inset. Compose animates this inset with the native
    // keyboard transition, keeping the composer visually attached to the keyboard.
    Column(Modifier.fillMaxSize().background(Color.White).safeDrawingPadding().imePadding()) {
        Column(Modifier.weight(1f).fillMaxWidth()) {
            ChatHeader(
                displayName = conversation.name,
                statusText = when { typing || isComposing -> "Typing…"; online -> "Online"; else -> "last seen recently" },
                onBack = onBack,
                onVideoCall = { actionNotice = "Video calling is not connected in this UI preview." },
                onVoiceCall = { actionNotice = "Voice calling is not connected in this UI preview." },
                onMenuAction = { if (it == "Test states") testPanelVisible = !testPanelVisible }
            )
            if (actionNotice.isNotBlank()) {
                Row(
                    Modifier.fillMaxWidth().background(Color(0xFFF0F4F8))
                        .padding(start = 14.dp, end = 6.dp, top = 7.dp, bottom = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(actionNotice, Modifier.weight(1f), color = Color(0xFF475569), fontSize = 11.sp, lineHeight = 15.sp)
                    Text("×", Modifier.clickable { actionNotice = "" }.padding(horizontal = 8.dp),
                        color = Color(0xFF667781), fontSize = 18.sp)
                }
            }
            Box(Modifier.weight(1f).fillMaxWidth()) {
                ChatWallpaper(Modifier.fillMaxSize())
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                        .onSizeChanged { size ->
                            val previousHeight = lastMessageViewportHeight[0]
                            lastMessageViewportHeight[0] = size.height
                            if (imeBottomPx > 0 && previousHeight > size.height && anchoredToBottom) {
                                // Only preserve the latest-message anchor during keyboard
                                // expansion. When the reader is farther up, natural viewport
                                // resizing keeps their reading position untouched.
                                pendingViewportCompensationPx += (previousHeight - size.height).toFloat()
                            }
                        },
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    itemsIndexed(
                        messages,
                        key = { _, message -> message.id },
                        contentType = { _, message -> if (message.outgoing) "outgoing-message" else "incoming-message" }
                    ) { index, message ->
                        val showTail = index == 0 || messages[index - 1].outgoing != message.outgoing
                        Row(Modifier.fillMaxWidth().padding(top = if (showTail) 8.dp else 3.dp),
                            horizontalArrangement = if (message.outgoing) Arrangement.End else Arrangement.Start) {
                            if (message.outgoing) {
                                Row(Modifier.fillMaxWidth().then(if (showTail) Modifier else Modifier.padding(end = 8.dp)),
                                    horizontalArrangement = Arrangement.End) {
                                    OutgoingMessageBubble(message.body, message.time, showTail = showTail, status = message.delivery)
                                }
                            } else {
                                IncomingMessageBubble(message.body, message.time,
                                    showTail = showTail, modifier = if (showTail) Modifier else Modifier.offset(x = 8.dp))
                            }
                        }
                    }
                }
                Canvas(Modifier.align(Alignment.CenterEnd).fillMaxHeight().width(4.dp).padding(end = 1.dp)) {
                    val info = listState.layoutInfo
                    val visible = info.visibleItemsInfo
                    if (info.totalItemsCount > visible.size && visible.isNotEmpty()) {
                        val thumbWidth = 3.dp.toPx()
                        val thumbHeight = (size.height * visible.size / info.totalItemsCount.toFloat())
                            .coerceAtLeast(20.dp.toPx()).coerceAtMost(size.height)
                        val maxTop = (size.height - thumbHeight).coerceAtLeast(0f)
                        val maxIndex = (info.totalItemsCount - visible.size).coerceAtLeast(1)
                        val fraction = (visible.first().index.toFloat() / maxIndex).coerceIn(0f, 1f)
                        drawRoundRect(Color.White.copy(alpha = 0.30f),
                            Offset((size.width - thumbWidth) / 2f, maxTop * fraction),
                            Size(thumbWidth, thumbHeight), CornerRadius(thumbWidth / 2f))
                    }
                }
                // Chevron reflects the reader's scroll intent, not the transient
                // layout position while a newly appended message is being measured.
                // If the reader was following the latest messages, keep it hidden and
                // let the serialized bottom-follow coordinator reveal the new message.
                if (!anchoredToBottom) {
                    Surface(
                        onClick = {
                            anchoredToBottom = true
                            scope.launch {
                                isAutomaticScrollInProgress = true
                                try {
                                    listState.animateScrollToItem(messages.lastIndex)
                                } finally {
                                    isAutomaticScrollInProgress = false
                                }
                            }
                        },
                        modifier = Modifier.align(Alignment.BottomEnd).padding(10.dp).size(36.dp),
                        shape = CircleShape, color = Color.White.copy(alpha = 0.96f),
                        shadowElevation = 3.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            MessagingLabGlyph(LabComposerGlyph.DoubleChevron, Color(0xFF54656F), Modifier.size(19.dp))
                        }
                    }
                }
            }
        }

        if (testPanelVisible) {
            Column(Modifier.fillMaxWidth().background(Color(0xFFF0F4F8)).padding(horizontal = 10.dp, vertical = 7.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("MESSAGE STATE LAB", color = Color(0xFF334155), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("Hide", color = Color(0xFF16865A), fontSize = 11.sp,
                        modifier = Modifier.clickable { testPanelVisible = false })
                }
                Spacer(Modifier.height(6.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    listOf("pending", "sent", "delivered", "read").forEach { state ->
                        LabStateChip(state.uppercase()) { onUpdateDelivery(state) }
                    }
                    LabStateChip("Incoming") { onSimulateIncoming() }
                    LabStateChip(if (typing) "Stop typing" else "Typing") { typing = !typing }
                    LabStateChip(if (online) "Go offline" else "Go online") { online = !online }
                }
            }
        }

        MessagingLabComposer(
            text = draft, onTextChange = { draft = it.take(10000) },
            onInsertEmoji = { draft = (draft + "😊").take(10000) },
            onSend = {
                val body = draft.trim()
                if (body.isNotEmpty()) {
                    onMessageSent(LabMessage(nextMessageId(), body,
                        LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a")), true, "pending"))
                    draft = ""
                    anchoredToBottom = true
                }
            },
            onAttachment = { actionNotice = "Attachment picker is not connected in this UI preview." },
            onCamera = { actionNotice = "Camera is not connected in this UI preview." },
            onVoice = { actionNotice = "Voice messages are not connected in this UI preview." }
        )
    }

    // One coordinator serializes viewport compensation and automatic bottom-follow.
    // This prevents IME resize, message insertion, and their scroll jobs from fighting.
    // Work is coalesced to a frame; user gestures can cancel an automatic child scroll
    // without killing the coordinator or changing the user's scroll intent.
    LaunchedEffect(listState) {
        snapshotFlow {
            pendingViewportCompensationPx > 0f || pendingBottomFollow
        }.collect { hasPendingWork ->
            if (hasPendingWork) {
                withFrameNanos { }
                val delta = pendingViewportCompensationPx
                pendingViewportCompensationPx = 0f
                val shouldFollowLatest = pendingBottomFollow
                pendingBottomFollow = false

                if (anchoredToBottom && delta > 0f) {
                    isAutomaticScrollInProgress = true
                    try {
                        val compensation = scope.launch {
                            try {
                                listState.scrollBy(delta)
                            } catch (_: kotlinx.coroutines.CancellationException) {
                                // A user gesture takes priority over automatic compensation.
                            }
                        }
                        compensation.join()
                    } finally {
                        isAutomaticScrollInProgress = false
                    }
                }

                if (anchoredToBottom && shouldFollowLatest && messages.isNotEmpty()) {
                    isAutomaticScrollInProgress = true
                    try {
                        val follow = scope.launch {
                            try {
                                listState.animateScrollToItem(messages.lastIndex)
                            } catch (_: kotlinx.coroutines.CancellationException) {
                                // A user gesture takes priority over automatic bottom-follow.
                            }
                        }
                        follow.join()
                    } finally {
                        isAutomaticScrollInProgress = false
                    }
                }
            }
        }
    }

    // Track actual user scrolling only. Viewport/IME resizing must not change the
    // user's bottom-anchor intent; this is the same strategy used in Teddy-WebApp.
    val currentIsNearBottom = rememberUpdatedState(isNearBottom)
    LaunchedEffect(listState) {
        snapshotFlow {
            Triple(
                listState.isScrollInProgress,
                isAutomaticScrollInProgress,
                listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
            )
        }.collect { (isScrolling, isAutomaticScroll, _) ->
            if (isScrolling && !isAutomaticScroll) {
                anchoredToBottom = currentIsNearBottom.value
            }
        }
    }
}

@Composable
private fun MessagingLabComposer(
    text: String, onTextChange: (String) -> Unit, onInsertEmoji: () -> Unit,
    onSend: () -> Unit, onAttachment: () -> Unit, onCamera: () -> Unit, onVoice: () -> Unit
) {
    Row(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Bottom) {
        Surface(Modifier.weight(1f), shape = RoundedCornerShape(24.dp), color = Color.White, shadowElevation = 1.dp) {
            Row(Modifier.heightIn(min = 48.dp, max = 116.dp).padding(horizontal = 5.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
                LabComposerIconButton(LabComposerGlyph.Emoji, onInsertEmoji)
                BasicTextField(
                    value = text, onValueChange = onTextChange,
                    modifier = Modifier.weight(1f).heightIn(min = 32.dp, max = 88.dp).padding(horizontal = 2.dp, vertical = 4.dp),
                    maxLines = 4, cursorBrush = SolidColor(Color(0xFF1DAB61)),
                    textStyle = androidx.compose.ui.text.TextStyle(color = Color(0xFF111B21), fontSize = 15.sp, lineHeight = 20.sp),
                    decorationBox = { inner ->
                        Box(contentAlignment = Alignment.CenterStart) {
                            if (text.isEmpty()) Text("Message", color = Color(0xFF667781), fontSize = 15.sp)
                            inner()
                        }
                    }
                )
                LabComposerIconButton(LabComposerGlyph.Attachment, onAttachment)
                LabComposerIconButton(LabComposerGlyph.Camera, onCamera)
            }
        }
        Surface(onClick = { if (text.isBlank()) onVoice() else onSend() },
            modifier = Modifier.size(48.dp).semantics {
                contentDescription = if (text.isBlank()) "Record voice message" else "Send message"
            }, shape = CircleShape, color = Color(0xFF1DAB61), shadowElevation = 2.dp) {
            Box(contentAlignment = Alignment.Center) {
                MessagingLabGlyph(if (text.isBlank()) LabComposerGlyph.Microphone else LabComposerGlyph.Send, Color.White, Modifier.size(21.dp))
            }
        }
    }
}

private enum class LabComposerGlyph { Emoji, Attachment, Camera, Send, Microphone, DoubleChevron }

@Composable
private fun LabComposerIconButton(kind: LabComposerGlyph, onClick: () -> Unit) {
    val label = when (kind) {
        LabComposerGlyph.Emoji -> "Insert emoji"
        LabComposerGlyph.Attachment -> "Attach file"
        LabComposerGlyph.Camera -> "Open camera"
        else -> "Composer action"
    }
    Box(
        Modifier.size(40.dp).clip(CircleShape).clickable(onClick = onClick)
            .semantics { contentDescription = label; role = Role.Button },
        contentAlignment = Alignment.Center
    ) {
        MessagingLabGlyph(kind, Color(0xFF54656F), Modifier.size(20.dp))
    }
}

@Composable
private fun MessagingLabGlyph(kind: LabComposerGlyph, tint: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val stroke = 1.8.dp.toPx()
        val cx = size.width / 2f
        val cy = size.height / 2f
        when (kind) {
            LabComposerGlyph.Emoji -> {
                drawCircle(tint, size.minDimension * 0.43f, Offset(cx, cy),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
                drawCircle(tint, stroke * 0.65f, Offset(cx - size.width * 0.15f, cy - size.height * 0.10f))
                drawCircle(tint, stroke * 0.65f, Offset(cx + size.width * 0.15f, cy - size.height * 0.10f))
                val smile = androidx.compose.ui.graphics.Path().apply {
                    moveTo(cx - size.width * 0.20f, cy + size.height * 0.10f)
                    quadraticTo(cx, cy + size.height * 0.34f, cx + size.width * 0.20f, cy + size.height * 0.10f)
                }
                drawPath(smile, tint, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            }
            LabComposerGlyph.Attachment -> {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width * 0.72f, size.height * 0.30f)
                    lineTo(size.width * 0.40f, size.height * 0.70f)
                    cubicTo(size.width * 0.22f, size.height * 0.90f, size.width * 0.02f, size.height * 0.66f, size.width * 0.20f, size.height * 0.46f)
                    lineTo(size.width * 0.52f, size.height * 0.12f)
                    cubicTo(size.width * 0.72f, -size.height * 0.05f, size.width * 0.98f, size.height * 0.20f, size.width * 0.78f, size.height * 0.40f)
                    lineTo(size.width * 0.43f, size.height * 0.77f)
                    cubicTo(size.width * 0.32f, size.height * 0.88f, size.width * 0.18f, size.height * 0.72f, size.width * 0.30f, size.height * 0.60f)
                    lineTo(size.width * 0.62f, size.height * 0.27f)
                }
                drawPath(path, tint, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round))
            }
            LabComposerGlyph.Camera -> {
                drawRoundRect(tint, Offset(size.width * 0.08f, size.height * 0.28f),
                    Size(size.width * 0.84f, size.height * 0.58f), CornerRadius(size.width * 0.10f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
                drawRoundRect(tint, Offset(size.width * 0.31f, size.height * 0.14f),
                    Size(size.width * 0.30f, size.height * 0.16f), CornerRadius(size.width * 0.04f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
                drawCircle(tint, size.width * 0.15f, Offset(cx, size.height * 0.57f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            }
            LabComposerGlyph.Send -> {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width * 0.10f, size.height * 0.12f)
                    lineTo(size.width * 0.91f, size.height * 0.50f)
                    lineTo(size.width * 0.10f, size.height * 0.88f)
                    lineTo(size.width * 0.27f, size.height * 0.55f)
                    lineTo(size.width * 0.63f, size.height * 0.50f)
                    lineTo(size.width * 0.27f, size.height * 0.45f)
                    close()
                }
                drawPath(path, tint)
            }
            LabComposerGlyph.Microphone -> {
                drawRoundRect(tint, Offset(size.width * 0.36f, size.height * 0.08f),
                    Size(size.width * 0.28f, size.height * 0.54f), CornerRadius(size.width * 0.14f))
                val arc = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width * 0.20f, size.height * 0.48f)
                    cubicTo(size.width * 0.20f, size.height * 0.95f, size.width * 0.80f, size.height * 0.95f, size.width * 0.80f, size.height * 0.48f)
                }
                drawPath(arc, tint, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round))
                drawLine(tint, Offset(cx, size.height * 0.86f), Offset(cx, size.height * 0.98f), stroke)
                drawLine(tint, Offset(size.width * 0.36f, size.height * 0.98f), Offset(size.width * 0.64f, size.height * 0.98f), stroke)
            }
            LabComposerGlyph.DoubleChevron -> {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width * 0.20f, size.height * 0.28f)
                    lineTo(cx, size.height * 0.56f)
                    lineTo(size.width * 0.80f, size.height * 0.28f)
                    moveTo(size.width * 0.20f, size.height * 0.53f)
                    lineTo(cx, size.height * 0.81f)
                    lineTo(size.width * 0.80f, size.height * 0.53f)
                }
                drawPath(path, tint, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round, join = androidx.compose.ui.graphics.StrokeJoin.Round))
            }
        }
    }
}

@Composable
private fun LabStateChip(label: String, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Color.White, shape = RoundedCornerShape(10.dp),
        border = androidx.compose.foundation.BorderStroke(0.7.dp, Color(0xFFE2E8F0))) {
        Text(label, color = Color(0xFF334155), fontSize = 10.5.sp, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp))
    }
}
