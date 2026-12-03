package com.teddy.ui.design

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
