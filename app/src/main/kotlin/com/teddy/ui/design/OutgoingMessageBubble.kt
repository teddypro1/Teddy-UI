package com.teddy.ui.design

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.ceil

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
