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

// ---- ChatHeader.kt ----
private val HeaderIconColor = Color(0xFF171A1C)

/** UI-only port of Teddy-WebApp's selected ChatHeader design. */
@Composable
fun ChatHeader(
    displayName: String,
    modifier: Modifier = Modifier,
    statusText: String = "",
    onBack: () -> Unit = {},
    onVideoCall: () -> Unit = {},
    onVoiceCall: () -> Unit = {},
    onMenuAction: (String) -> Unit = {}
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Surface(modifier = modifier.fillMaxWidth(), color = Color.White, shadowElevation = 0.dp) {
        Row(
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(start = 4.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
                HeaderBackIcon()
            }
            Box(
                modifier = Modifier.padding(start = 8.dp).size(42.dp)
                    .clip(CircleShape).background(Color(0xFFE9D8CF)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    displayName.trim().firstOrNull()?.uppercase() ?: "?",
                    color = Color(0xFF493C36),
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            androidx.compose.foundation.layout.Column(
                modifier = Modifier.weight(1f).padding(start = 9.dp, end = 4.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Text(
                    displayName, color = Color(0xFF151719), fontSize = 18.sp,
                    lineHeight = 22.sp, fontWeight = FontWeight.Bold,
                    maxLines = 1, overflow = TextOverflow.Ellipsis
                )
                if (statusText.isNotBlank()) {
                    Text(statusText,
                        color = if (statusText == "Online" || statusText == "Typing…") Color(0xFF128C7E) else Color(0xFF687076),
                        fontSize = 11.sp, lineHeight = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            IconButton(onClick = onVideoCall, modifier = Modifier.size(40.dp)) {
                HeaderVideoIcon()
            }
            Spacer(Modifier.width(11.dp))
            IconButton(onClick = onVoiceCall, modifier = Modifier.size(40.dp)) {
                HeaderPhoneIcon()
            }
            Spacer(Modifier.width(9.dp))
            Box(modifier = Modifier.size(28.dp).offset(x = (-4).dp), contentAlignment = Alignment.Center) {
                IconButton(onClick = { menuExpanded = true }, modifier = Modifier.requiredSize(40.dp)) {
                    HeaderMoreIcon()
                }
                DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                    listOf("View contact", "Search", "Mute notifications", "Test states").forEach { action ->
                        DropdownMenuItem(
                            text = { Text(action) },
                            onClick = {
                                menuExpanded = false
                                onMenuAction(action)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderBackIcon() {
    Canvas(Modifier.size(24.dp)) {
        val path = Path().apply {
            moveTo(size.width * 0.78f, size.height * 0.5f)
            lineTo(size.width * 0.20f, size.height * 0.5f)
            moveTo(size.width * 0.48f, size.height * 0.20f)
            lineTo(size.width * 0.18f, size.height * 0.5f)
            lineTo(size.width * 0.48f, size.height * 0.80f)
        }
        drawPath(path, HeaderIconColor, style = Stroke(2.15.dp.toPx(), cap = StrokeCap.Square, join = StrokeJoin.Round))
    }
}

@Composable
private fun HeaderVideoIcon() {
    Canvas(Modifier.size(25.dp)) {
        val body = Path().apply {
            moveTo(size.width * 0.12f, size.height * 0.25f)
            quadraticTo(size.width * 0.12f, size.height * 0.17f, size.width * 0.22f, size.height * 0.17f)
            lineTo(size.width * 0.62f, size.height * 0.17f)
            quadraticTo(size.width * 0.72f, size.height * 0.17f, size.width * 0.72f, size.height * 0.27f)
            lineTo(size.width * 0.72f, size.height * 0.73f)
            quadraticTo(size.width * 0.72f, size.height * 0.83f, size.width * 0.62f, size.height * 0.83f)
            lineTo(size.width * 0.22f, size.height * 0.83f)
            quadraticTo(size.width * 0.12f, size.height * 0.83f, size.width * 0.12f, size.height * 0.73f)
            close()
        }
        val lens = Path().apply {
            moveTo(size.width * 0.75f, size.height * 0.39f)
            lineTo(size.width * 0.94f, size.height * 0.27f)
            lineTo(size.width * 0.94f, size.height * 0.73f)
            lineTo(size.width * 0.75f, size.height * 0.61f)
            close()
        }
        drawPath(body, HeaderIconColor, style = Stroke(2.05.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawPath(lens, HeaderIconColor, style = Stroke(2.05.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
private fun HeaderPhoneIcon() {
    Canvas(Modifier.size(24.dp)) {
        val path = Path().apply {
            moveTo(size.width * 0.27f, size.height * 0.13f)
            quadraticTo(size.width * 0.18f, size.height * 0.10f, size.width * 0.14f, size.height * 0.22f)
            cubicTo(size.width * 0.10f, size.height * 0.40f, size.width * 0.29f, size.height * 0.72f, size.width * 0.53f, size.height * 0.86f)
            cubicTo(size.width * 0.67f, size.height * 0.94f, size.width * 0.84f, size.height * 0.89f, size.width * 0.88f, size.height * 0.76f)
            lineTo(size.width * 0.91f, size.height * 0.64f)
            quadraticTo(size.width * 0.92f, size.height * 0.58f, size.width * 0.85f, size.height * 0.55f)
            lineTo(size.width * 0.69f, size.height * 0.48f)
            quadraticTo(size.width * 0.63f, size.height * 0.45f, size.width * 0.59f, size.height * 0.51f)
            lineTo(size.width * 0.52f, size.height * 0.61f)
            cubicTo(size.width * 0.40f, size.height * 0.54f, size.width * 0.31f, size.height * 0.43f, size.width * 0.27f, size.height * 0.32f)
            lineTo(size.width * 0.36f, size.height * 0.24f)
            quadraticTo(size.width * 0.41f, size.height * 0.19f, size.width * 0.37f, size.height * 0.14f)
            close()
        }
        drawPath(path, HeaderIconColor, style = Stroke(2.05.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
private fun HeaderMoreIcon() {
    Canvas(Modifier.size(24.dp)) {
        val radius = 1.8.dp.toPx()
        val centerX = size.width / 2f
        listOf(0.25f, 0.5f, 0.75f).forEach { fraction ->
            drawCircle(HeaderIconColor, radius, Offset(centerX, size.height * fraction))
        }
    }
}

// ---- ChatWallpaper.kt ----
private val WallpaperBase = Color(0xFFF7F2EA)
private val WallpaperDoodle = Color(0xFFE7DED2)

/** UI-only port of the lightweight Compose-drawn chat wallpaper. */
@Composable
fun ChatWallpaper(modifier: Modifier = Modifier) {
    Box(modifier.background(WallpaperBase)) {
        Canvas(Modifier.fillMaxSize()) {
            val stepX = 104.dp.toPx()
            val stepY = 96.dp.toPx()
            val stroke = 1.25.dp.toPx()
            var row = 0
            var y = 18.dp.toPx()
            while (y < size.height + stepY) {
                var x = if (row % 2 == 0) 14.dp.toPx() else 62.dp.toPx()
                while (x < size.width + stepX) {
                    val center = Offset(x, y)
                    when ((row + (x / stepX).toInt()) % 5) {
                        0 -> {
                            drawCircle(WallpaperDoodle, 13.dp.toPx(), center, style = Stroke(stroke))
                            drawCircle(WallpaperDoodle, 3.dp.toPx(), center)
                        }
                        1 -> {
                            drawRoundRect(
                                WallpaperDoodle, Offset(x - 15.dp.toPx(), y - 10.dp.toPx()),
                                Size(30.dp.toPx(), 21.dp.toPx()),
                                androidx.compose.ui.geometry.CornerRadius(6.dp.toPx()),
                                style = Stroke(stroke)
                            )
                            drawLine(WallpaperDoodle, Offset(x - 5.dp.toPx(), y + 11.dp.toPx()),
                                Offset(x - 10.dp.toPx(), y + 17.dp.toPx()), stroke)
                        }
                        2 -> {
                            drawCircle(WallpaperDoodle, 10.dp.toPx(), center, style = Stroke(stroke))
                            drawLine(WallpaperDoodle, Offset(x - 5.dp.toPx(), y), Offset(x + 5.dp.toPx(), y), stroke)
                            drawLine(WallpaperDoodle, Offset(x, y - 5.dp.toPx()), Offset(x, y + 5.dp.toPx()), stroke)
                        }
                        3 -> {
                            drawRoundRect(
                                WallpaperDoodle, Offset(x - 12.dp.toPx(), y - 12.dp.toPx()),
                                Size(24.dp.toPx(), 24.dp.toPx()),
                                androidx.compose.ui.geometry.CornerRadius(5.dp.toPx()),
                                style = Stroke(stroke)
                            )
                            drawCircle(WallpaperDoodle, 2.dp.toPx(), Offset(x - 4.dp.toPx(), y - 3.dp.toPx()))
                            drawCircle(WallpaperDoodle, 2.dp.toPx(), Offset(x + 4.dp.toPx(), y - 3.dp.toPx()))
                        }
                        else -> {
                            drawLine(WallpaperDoodle, Offset(x - 10.dp.toPx(), y + 8.dp.toPx()),
                                Offset(x, y - 10.dp.toPx()), stroke)
                            drawLine(WallpaperDoodle, Offset(x, y - 10.dp.toPx()),
                                Offset(x + 10.dp.toPx(), y + 8.dp.toPx()), stroke)
                            drawLine(WallpaperDoodle, Offset(x + 10.dp.toPx(), y + 8.dp.toPx()),
                                Offset(x - 10.dp.toPx(), y + 8.dp.toPx()), stroke)
                        }
                    }
                    x += stepX
                }
                y += stepY
                row++
            }
        }
    }
}

// ---- IncomingMessageBubble.kt ----
/**
 * Customizable incoming message bubble with a visible, outward-facing top-left tail.
 *
 * The bubble's maximum width adapts to the bounded width supplied by its parent.
 * The text remains a native Compose Text. Only the bubble silhouette is custom-shaped.
 */
@Composable
fun IncomingMessageBubble(
    message: String,
    timestamp: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color? = null,
    textColor: Color? = null,
    timestampColor: Color? = null,
    cornerRadius: Dp = 12.dp,
    tailWidth: Dp = 8.dp,
    tailHeight: Dp = 13.dp,
    horizontalPadding: Dp = 7.dp,
    verticalPadding: Dp = 5.dp,
    showTail: Boolean = true
) {
    val isDark = isSystemInDarkTheme()

    val bubbleColor = backgroundColor ?: if (isDark) {
        Color(0xFF202C33)
    } else {
        Color.White
    }
    val messageColor = textColor ?: if (isDark) {
        Color(0xFFE9EDEF)
    } else {
        Color(0xFF111B21)
    }
    val timeColor = timestampColor ?: if (isDark) {
        Color(0xFF8696A0)
    } else {
        Color(0xFF667781)
    }

    val bubbleShape = remember(cornerRadius, tailWidth, tailHeight, showTail) {
        IncomingBubbleShape(
            cornerRadius = cornerRadius,
            tailWidth = tailWidth,
            tailHeight = tailHeight,
            hasTail = showTail
        )
    }

    // Measure the usable width supplied by the parent chat area rather than
    // relying on a fixed device-independent width.
    BoxWithConstraints(modifier = modifier) {
        val bubbleWidthFraction = when {
            maxWidth < 600.dp -> 0.88f
            maxWidth < 840.dp -> 0.72f
            maxWidth < 1200.dp -> 0.60f
            else -> 0.52f
        }
        val responsiveMaxWidth = maxWidth * bubbleWidthFraction

        Box(
            modifier = Modifier
                .widthIn(max = responsiveMaxWidth)
                .background(
                    color = bubbleColor,
                    shape = bubbleShape
                )
                .padding(
                    // Reserve space for the tail so message text starts inside the body.
                    start = horizontalPadding + if (showTail) tailWidth else 0.dp,
                    top = verticalPadding,
                    end = horizontalPadding,
                    bottom = verticalPadding
                )
        ) {
            MessageWithTimestamp(
                message = message,
                timestamp = timestamp,
                messageColor = messageColor,
                timestampColor = timeColor
            )
        }
    }
}

/**
 * Measures the message at its natural bubble width first. For a single-line
 * message, the bubble may grow to fit the timestamp. For multi-line messages,
 * the timestamp shares the final line only if it fits inside the message's
 * established width; otherwise it gets its own right-aligned line.
 */
@Composable
private fun MessageWithTimestamp(
    message: String,
    timestamp: String,
    messageColor: Color,
    timestampColor: Color
) {
    val messageStyle = TextStyle(fontSize = 14.sp, lineHeight = 16.sp)
    val timestampStyle = TextStyle(fontSize = 11.sp, lineHeight = 16.sp)

    SubcomposeLayout { constraints ->
        var messageTextLayout: TextLayoutResult? = null

        val messagePlaceable = subcompose("message") {
            Text(
                text = message,
                color = messageColor,
                style = messageStyle,
                onTextLayout = { messageTextLayout = it }
            )
        }.first().measure(
            constraints.copy(minWidth = 0, minHeight = 0)
        )

        val timestampPlaceable = subcompose("timestamp") {
            Text(
                text = timestamp,
                color = timestampColor,
                style = timestampStyle,
                maxLines = 1,
                softWrap = false
            )
        }.first().measure(
            constraints.copy(minWidth = 0, minHeight = 0)
        )

        val textLayout = messageTextLayout
        val lineCount = textLayout?.lineCount ?: 1
        val lastLineIndex = (lineCount - 1).coerceAtLeast(0)
        val lastLineRight = textLayout
            ?.takeIf { it.lineCount > 0 }
            ?.getLineRight(lastLineIndex)
            ?: messagePlaceable.width.toFloat()
        val lastLineBottom = textLayout
            ?.takeIf { it.lineCount > 0 }
            ?.getLineBottom(lastLineIndex)
            ?: messagePlaceable.height.toFloat()

        val gap = 4.dp.roundToPx()
        val requiredTimestampWidth =
            ceil(lastLineRight).toInt() + gap + timestampPlaceable.width

        // A one-line bubble can grow naturally to accommodate its timestamp.
        // For multi-line text, keep the width established by the message itself.
        val timestampFits = if (lineCount == 1) {
            requiredTimestampWidth <= constraints.maxWidth
        } else {
            requiredTimestampWidth <= messagePlaceable.width
        }

        val contentWidth = when {
            timestampFits && lineCount == 1 ->
                maxOf(messagePlaceable.width, requiredTimestampWidth)
            else ->
                maxOf(messagePlaceable.width, timestampPlaceable.width)
        }

        val timestampX = contentWidth - timestampPlaceable.width
        // WhatsApp's compact timestamp sits slightly lower than the message
        // glyphs on the final visual line. Keep this as a placement-only offset:
        // it must not affect the message's line breaking or final-word position.
        val inlineTimestampDrop = if (timestampFits) 2.dp.roundToPx() else 0
        val timestampY = if (timestampFits) {
            (lastLineBottom.toInt() - timestampPlaceable.height + inlineTimestampDrop)
                .coerceAtLeast(0)
        } else {
            messagePlaceable.height
        }

        val contentHeight = if (timestampFits) {
            maxOf(messagePlaceable.height, timestampY + timestampPlaceable.height)
        } else {
            messagePlaceable.height + timestampPlaceable.height
        }

        val layoutWidth = contentWidth.coerceIn(constraints.minWidth, constraints.maxWidth)
        val layoutHeight = contentHeight.coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(layoutWidth, layoutHeight) {
            messagePlaceable.placeRelative(0, 0)
            timestampPlaceable.placeRelative(timestampX, timestampY)
        }
    }
}

/**
 * Creates one continuous silhouette: rounded message body plus a tail that
 * visibly protrudes from the TOP-LEFT. The tail is part of the Shape bounds.
 */
class IncomingBubbleShape(
    private val cornerRadius: Dp = 12.dp,
    private val tailWidth: Dp = 8.dp,
    private val tailHeight: Dp = 13.dp,
    private val hasTail: Boolean = true
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val tailW = if (hasTail) with(density) {
            tailWidth.toPx()
        }.coerceIn(1f, size.width / 3f) else 0f

        val tailH = with(density) {
            tailHeight.toPx()
        }.coerceIn(1f, size.height * 0.7f)

        val bodyWidth = (size.width - tailW).coerceAtLeast(1f)
        val radius = with(density) {
            cornerRadius.toPx()
        }.coerceAtMost(minOf(bodyWidth, size.height) / 2f)

        if (!hasTail) {
            val roundedPath = Path().apply {
                moveTo(radius, 0f)
                lineTo(size.width - radius, 0f)
                quadraticTo(size.width, 0f, size.width, radius)
                lineTo(size.width, size.height - radius)
                quadraticTo(size.width, size.height, size.width - radius, size.height)
                lineTo(radius, size.height)
                quadraticTo(0f, size.height, 0f, size.height - radius)
                lineTo(0f, radius)
                quadraticTo(0f, 0f, radius, 0f)
                close()
            }
            return Outline.Generic(roundedPath)
        }

        // The incoming tail follows the supplied HTML reference SVG's
        // original 8x13 viewBox and cubic curve. Scale its coordinates to the
        // customizable tail dimensions, then continue directly into the body
        // outline so the tail and bubble remain one seamless silhouette.
        val tailScaleX = tailW / 8f
        val tailScaleY = tailH / 13f

        val path = Path().apply {
            // Body top-left is intentionally square when the incoming tail is present.
            moveTo(tailW, 0f)
            lineTo(size.width - radius, 0f)

            // Top-right corner and right edge.
            quadraticTo(size.width, 0f, size.width, radius)
            lineTo(size.width, size.height - radius)

            // Bottom-right and bottom-left corners.
            quadraticTo(
                size.width,
                size.height,
                size.width - radius,
                size.height
            )
            lineTo(tailW + radius, size.height)
            quadraticTo(
                tailW,
                size.height,
                tailW,
                size.height - radius
            )

            // Trace the exact reference tail back from its body attachment.
            lineTo(tailW, 11.193f * tailScaleY)
            lineTo(1.533f * tailScaleX, 2.568f * tailScaleY)
            cubicTo(
                0.474f * tailScaleX,
                1.156f * tailScaleY,
                1.042f * tailScaleX,
                0f,
                2.812f * tailScaleX,
                0f
            )
            lineTo(tailW, 0f)
            close()
        }

        return Outline.Generic(path)
    }
}

@Composable
internal fun IncomingBubbleDemoScreen() {
    val isDark = isSystemInDarkTheme()
    val chatBackground = if (isDark) {
        Color(0xFF0B141A)
    } else {
        Color(0xFFEFEAE2)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(chatBackground)
            .safeDrawingPadding()
            .padding(20.dp),
        contentAlignment = Alignment.TopStart
    ) {
        Column {
            IncomingMessageBubble(
                message = "Hello! Welcome to Teddy-UI 👋\nThis is our first WhatsApp-style incoming message bubble.",
                timestamp = "10:45 AM"
            )
        }
    }
}

@Preview(
    name = "Incoming Bubble - Light",
    showBackground = true,
    backgroundColor = 0xFFEFEAE2
)
@Composable
private fun IncomingMessageBubbleLightPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFFEFEAE2))
            .padding(16.dp)
    ) {
        IncomingMessageBubble(
            message = "Hello! Welcome to Teddy-UI 👋\nThis is our first WhatsApp-style incoming message bubble.",
            timestamp = "10:45 AM",
            backgroundColor = Color.White,
            textColor = Color(0xFF111B21),
            timestampColor = Color(0xFF667781)
        )
    }
}

@Preview(
    name = "Incoming Bubble - Dark",
    showBackground = true,
    backgroundColor = 0xFF0B141A
)
@Composable
private fun IncomingMessageBubbleDarkPreview() {
    Box(
        modifier = Modifier
            .background(Color(0xFF0B141A))
            .padding(16.dp)
    ) {
        IncomingMessageBubble(
            message = "Hello! Welcome to Teddy-UI 👋\nThis is our first WhatsApp-style incoming message bubble.",
            timestamp = "10:45 AM",
            backgroundColor = Color(0xFF202C33),
            textColor = Color(0xFFE9EDEF),
            timestampColor = Color(0xFF8696A0)
        )
    }
}

// ---- OutgoingMessageBubble.kt ----
private const val WHATSAPP_SINGLE_TICK_PATH = "M15.01 3.316l-.478-.372a.365.365 0 0 0-.51.063L8.666 9.879a.32.32 0 0 1-.484.033l-.358-.325a.319.319 0 0 0-.484.032l-.378.483a.418.418 0 0 0 .036.541l1.32 1.266c.143.14.361.125.484-.033l6.272-8.048a.366.366 0 0 0-.064-.512z"

private const val WHATSAPP_DOUBLE_TICK_PATH =
    "M11.071.653a.457.457 0 0 0-.304-.102.493.493 0 0 0-.381.178l-6.19 7.636-2.405-2.272a.463.463 0 0 0-.336-.146.47.47 0 0 0-.343.146l-.311.31a.445.445 0 0 0-.14.337c0 .136.047.25.14.343l2.996 2.996a.724.724 0 0 0 .501.203.697.697 0 0 0 .546-.266l6.646-8.417a.497.497 0 0 0 .108-.299.441.441 0 0 0-.19-.374l-.337-.273zm3.621 0a.457.457 0 0 0-.304-.102.493.493 0 0 0-.381.178l-6.19 7.636-1.2-1.134-.636.784 1.491 1.491a.724.724 0 0 0 .501.203.697.697 0 0 0 .546-.266l6.646-8.417a.497.497 0 0 0 .108-.299.441.441 0 0 0-.19-.374l-.391-.273z"

/** Outgoing bubble: responsive sizing and timestamp layout match the incoming bubble. */
@Composable
fun OutgoingMessageBubble(
    message: String,
    timestamp: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color? = null,
    textColor: Color? = null,
    timestampColor: Color? = null,
    statusColor: Color? = null,
    status: String = "read",
    cornerRadius: Dp = 12.dp,
    tailWidth: Dp = 8.dp,
    tailHeight: Dp = 13.dp,
    horizontalPadding: Dp = 7.dp,
    verticalPadding: Dp = 5.dp,
    showTail: Boolean = true
) {
    val isDark = isSystemInDarkTheme()
    val bubbleColor = backgroundColor ?: if (isDark) Color(0xFF005C4B) else Color(0xFFD9FDD3)
    val messageColor = textColor ?: if (isDark) Color(0xFFE9EDEF) else Color(0xFF111B21)
    val timeColor = timestampColor ?: if (isDark) Color(0xFF8696A0) else Color(0xFF667781)
    val ticksColor = statusColor ?: Color(0xFF53BDEB)
    val shape = remember(cornerRadius, tailWidth, tailHeight, showTail) {
        OutgoingBubbleShape(cornerRadius, tailWidth, tailHeight, showTail)
    }

    BoxWithConstraints(modifier = modifier) {
        val fraction = when {
            maxWidth < 600.dp -> 0.88f
            maxWidth < 840.dp -> 0.72f
            maxWidth < 1200.dp -> 0.60f
            else -> 0.52f
        }
        Box(
            modifier = Modifier
                .widthIn(max = maxWidth * fraction)
                .background(bubbleColor, shape)
                .padding(
                    start = horizontalPadding,
                    top = verticalPadding,
                    end = horizontalPadding + if (showTail) tailWidth else 0.dp,
                    bottom = verticalPadding
                )
        ) {
            OutgoingMessageWithTimestamp(
                message, timestamp, status, messageColor, timeColor, ticksColor
            )
        }
    }
}

@Composable
private fun WhatsAppDoubleTick(color: Color) {
    val path = remember {
        PathParser().parsePathString(WHATSAPP_DOUBLE_TICK_PATH).toPath()
    }
    Canvas(Modifier.size(width = 15.dp, height = 10.dp)) {
        scale(
            scaleX = size.width / 16f,
            scaleY = size.height / 11f,
            pivot = Offset.Zero
        ) {
            drawPath(path = path, color = color)
        }
    }
}

@Composable
fun MessageStatusIndicator(
    status: String,
    modifier: Modifier = Modifier,
    readColor: Color = Color(0xFF53BDEB)
) {
    if (status == "none" || status.isBlank()) return
    if (status == "pending") {
        Canvas(modifier.size(width = 16.dp, height = 15.dp)) {
            val stroke = 1.25.dp.toPx()
            val center = Offset(size.width / 2f, size.height / 2f)
            drawCircle(Color(0xFF8696A0), size.minDimension * 0.39f, center, style = androidx.compose.ui.graphics.drawscope.Stroke(stroke))
            drawLine(Color(0xFF8696A0), center, Offset(center.x, center.y - size.height * 0.22f), stroke)
            drawLine(Color(0xFF8696A0), center, Offset(center.x + size.width * 0.19f, center.y + size.height * 0.10f), stroke)
        }
    } else {
        val pathData = if (status == "sent") WHATSAPP_SINGLE_TICK_PATH else WHATSAPP_DOUBLE_TICK_PATH
        val path = remember(status) { PathParser().parsePathString(pathData).toPath() }
        val tint = if (status == "read") readColor else Color(0xFF8696A0)
        Canvas(modifier.size(width = 16.dp, height = 15.dp)) {
            scale(size.width / 16f, size.height / 15f, pivot = Offset.Zero) { drawPath(path, tint) }
        }
    }
}

@Composable
private fun OutgoingMessageWithTimestamp(
    message: String,
    timestamp: String,
    status: String,
    messageColor: Color,
    timestampColor: Color,
    statusColor: Color
) {
    val messageStyle = TextStyle(fontSize = 14.sp, lineHeight = 16.sp)
    val timestampStyle = TextStyle(fontSize = 11.sp, lineHeight = 16.sp)

    SubcomposeLayout { constraints ->
        var textLayout: TextLayoutResult? = null
        val messagePlaceable = subcompose("message") {
            Text(message, color = messageColor, style = messageStyle, onTextLayout = { textLayout = it })
        }.first().measure(constraints.copy(minWidth = 0, minHeight = 0))

        val footerPlaceable = subcompose("timestamp-status") {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text(timestamp, color = timestampColor, style = timestampStyle, maxLines = 1, softWrap = false)
                if (status.isNotEmpty()) {
                    Spacer(Modifier.width(3.dp))
                    MessageStatusIndicator(status, Modifier.size(width = 16.dp, height = 15.dp), statusColor)
                }
            }
        }.first().measure(constraints.copy(minWidth = 0, minHeight = 0))

        val lines = textLayout?.lineCount ?: 1
        val last = (lines - 1).coerceAtLeast(0)
        val lastRight = textLayout?.takeIf { it.lineCount > 0 }?.getLineRight(last)
            ?: messagePlaceable.width.toFloat()
        val lastBottom = textLayout?.takeIf { it.lineCount > 0 }?.getLineBottom(last)
            ?: messagePlaceable.height.toFloat()
        val requiredWidth = ceil(lastRight).toInt() + 4.dp.roundToPx() + footerPlaceable.width
        val fits = if (lines == 1) requiredWidth <= constraints.maxWidth
            else requiredWidth <= messagePlaceable.width

        val contentWidth = if (fits && lines == 1) maxOf(messagePlaceable.width, requiredWidth)
            else maxOf(messagePlaceable.width, footerPlaceable.width)
        val footerX = contentWidth - footerPlaceable.width
        val footerY = if (fits) {
            (lastBottom.toInt() - footerPlaceable.height + 2.dp.roundToPx()).coerceAtLeast(0)
        } else messagePlaceable.height
        val contentHeight = if (fits) maxOf(messagePlaceable.height, footerY + footerPlaceable.height)
            else messagePlaceable.height + footerPlaceable.height

        val width = contentWidth.coerceIn(constraints.minWidth, constraints.maxWidth)
        val height = contentHeight.coerceIn(constraints.minHeight, constraints.maxHeight)
        layout(width, height) {
            messagePlaceable.placeRelative(0, 0)
            footerPlaceable.placeRelative(footerX, footerY)
        }
    }
}

/** Single continuous rounded silhouette with the incoming tail mirrored to top-right. */
class OutgoingBubbleShape(
    private val cornerRadius: Dp = 12.dp,
    private val tailWidth: Dp = 8.dp,
    private val tailHeight: Dp = 13.dp,
    private val hasTail: Boolean = true
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val tailW = if (hasTail) with(density) { tailWidth.toPx() }.coerceIn(1f, size.width / 3f) else 0f
        val tailH = with(density) { tailHeight.toPx() }.coerceIn(1f, size.height * 0.7f)
        val radius = with(density) { cornerRadius.toPx() }
            .coerceAtMost(minOf(size.width - tailW, size.height) / 2f)
        if (!hasTail) {
            val roundedPath = Path().apply {
                moveTo(radius, 0f)
                lineTo(size.width - radius, 0f)
                quadraticTo(size.width, 0f, size.width, radius)
                lineTo(size.width, size.height - radius)
                quadraticTo(size.width, size.height, size.width - radius, size.height)
                lineTo(radius, size.height)
                quadraticTo(0f, size.height, 0f, size.height - radius)
                lineTo(0f, radius)
                quadraticTo(0f, 0f, radius, 0f)
                close()
            }
            return Outline.Generic(roundedPath)
        }

        val sx = tailW / 8f
        val sy = tailH / 13f
        val path = Path().apply {
            moveTo(radius, 0f)
            lineTo(size.width - 2.812f * sx, 0f)
            cubicTo(
                size.width - 1.042f * sx, 0f,
                size.width - 0.474f * sx, 1.156f * sy,
                size.width - 1.533f * sx, 2.568f * sy
            )
            lineTo(size.width - tailW, 11.193f * sy)
            lineTo(size.width - tailW, size.height - radius)
            quadraticTo(size.width - tailW, size.height, size.width - tailW - radius, size.height)
            lineTo(radius, size.height)
            quadraticTo(0f, size.height, 0f, size.height - radius)
            lineTo(0f, radius)
            quadraticTo(0f, 0f, radius, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}

// ---- ChatDateSeparator.kt ----
@Composable
fun ChatDateSeparator(date: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth().padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            color = Color.White,
            contentColor = Color(0xFF667781),
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 1.dp
        ) {
            Text(
                date,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                color = Color(0xFF667781),
                fontSize = 14.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
        }
    }
}

// ---- ChatEncryptionNotice.kt ----
/** Sample privacy notice only; this UI does not assert end-to-end encryption. */
@Composable
fun ChatEncryptionNotice(
    modifier: Modifier = Modifier,
    onLearnMore: () -> Unit = {}
) {
    Surface(
        modifier = modifier.padding(horizontal = 18.dp, vertical = 8.dp),
        color = Color(0xFFFFF8E7),
        contentColor = Color(0xFF54656F),
        shape = RoundedCornerShape(8.dp),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Canvas(Modifier.padding(end = 8.dp, top = 2.dp).size(width = 12.dp, height = 14.dp)) {
                val stroke = 1.25.dp.toPx()
                drawArc(
                    color = Color(0xFF54656F), startAngle = 180f, sweepAngle = 180f,
                    useCenter = false,
                    topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.22f, size.height * 0.02f),
                    size = androidx.compose.ui.geometry.Size(size.width * 0.56f, size.height * 0.62f),
                    style = Stroke(width = stroke, cap = StrokeCap.Round)
                )
                drawRoundRect(
                    color = Color(0xFF54656F),
                    topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.10f, size.height * 0.40f),
                    size = androidx.compose.ui.geometry.Size(size.width * 0.80f, size.height * 0.56f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(1.5.dp.toPx()),
                    style = Stroke(width = stroke)
                )
            }
            Text(
                text = buildAnnotatedString {
                    append("Messages are protected in transit and at rest. ")
                    withStyle(SpanStyle(color = Color(0xFF16865A), fontWeight = FontWeight.Bold)) {
                        append("Learn more")
                    }
                },
                modifier = Modifier.weight(1f).clickable(onClick = onLearnMore),
                color = Color(0xFF54656F),
                fontSize = 12.sp,
                lineHeight = 16.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
