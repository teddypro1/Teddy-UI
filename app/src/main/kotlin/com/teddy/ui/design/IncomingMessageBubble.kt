package com.teddy.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.ceil
import androidx.compose.ui.unit.sp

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
        val tailW = with(density) {
            tailWidth.toPx()
        }.coerceIn(1f, size.width / 3f)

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
