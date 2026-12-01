package com.teddy.ui.design

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.isSystemInDarkTheme
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.geometry.Size

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IncomingBubbleDemoScreen()
        }
    }
}

/**
 * A customizable WhatsApp-inspired incoming message bubble.
 *
 * The bubble body and its top-left tail are one continuous Shape.
 * Message text and timestamp remain native Compose text for accessibility,
 * font scaling, and natural line wrapping.
 */
@Composable
fun IncomingMessageBubble(
    message: String,
    timestamp: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color? = null,
    textColor: Color? = null,
    timestampColor: Color? = null,
    maxWidth: Dp = 320.dp,
    cornerRadius: Dp = 16.dp,
    tailWidth: Dp = 13.dp,
    tailHeight: Dp = 16.dp,
    horizontalPadding: Dp = 12.dp,
    verticalPadding: Dp = 9.dp
) {
    val isDark = isSystemInDarkTheme()

    val bubbleColor = backgroundColor ?: if (isDark) {
        Color(0xFF202C33)
    } else {
        Color(0xFFFFFFFF)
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

    val bubbleShape = remember(cornerRadius, tailWidth, tailHeight) {
        IncomingBubbleShape(
            cornerRadius = cornerRadius,
            tailWidth = tailWidth,
            tailHeight = tailHeight
        )
    }

    val messageWithTime = buildAnnotatedString {
        append(message)
        append("  ")
        withStyle(
            SpanStyle(
                color = timeColor,
                fontSize = 11.sp
            )
        ) {
            append(timestamp)
        }
    }

    Box(
        modifier = modifier
            .widthIn(max = maxWidth)
            .background(
                color = bubbleColor,
                shape = bubbleShape
            )
            .padding(
                start = horizontalPadding,
                top = verticalPadding,
                end = horizontalPadding,
                bottom = verticalPadding
            )
    ) {
        Text(
            text = messageWithTime,
            color = messageColor,
            style = TextStyle(
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        )
    }
}

/**
 * Draws a rounded message body with a curved tail at the TOP-LEFT.
 *
 * Adjust cornerRadius, tailWidth, and tailHeight in IncomingMessageBubble()
 * to customize the silhouette without changing the message layout.
 */
class IncomingBubbleShape(
    private val cornerRadius: Dp = 16.dp,
    private val tailWidth: Dp = 13.dp,
    private val tailHeight: Dp = 16.dp
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val radius = with(density) {
            cornerRadius.toPx()
        }.coerceAtMost(minOf(size.width, size.height) / 2f)

        val tailW = with(density) {
            tailWidth.toPx()
        }.coerceAtMost(size.width / 3f)

        val tailH = with(density) {
            tailHeight.toPx()
        }.coerceAtMost(size.height)

        val path = Path().apply {
            // Start just after the top-left tail and draw the top edge.
            moveTo(tailW, 0f)
            lineTo(size.width - radius, 0f)

            // Top-right and bottom-right rounded corners.
            quadraticTo(size.width, 0f, size.width, radius)
            lineTo(size.width, size.height - radius)
            quadraticTo(
                size.width,
                size.height,
                size.width - radius,
                size.height
            )

            // Bottom edge and bottom-left rounded corner.
            lineTo(radius, size.height)
            quadraticTo(0f, size.height, 0f, size.height - radius)

            // Left edge flows into a curved top-left tail.
            lineTo(0f, tailH)
            cubicTo(
                0f,
                tailH * 0.38f,
                tailW * 0.30f,
                0f,
                tailW,
                0f
            )
            close()
        }

        return Outline.Generic(path)
    }
}

@Composable
private fun IncomingBubbleDemoScreen() {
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
            .padding(16.dp),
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
