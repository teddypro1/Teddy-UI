package com.teddy.ui.design

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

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
