package com.pradeep.novacrypto.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pradeep.novacrypto.presentation.market.Trend

@Composable
fun SparkLine(
    data: List<Double>,
    trend: Trend,
    modifier: Modifier = Modifier,
) {
    if (data.size < 2) return

    val color = when (trend) {
        Trend.UP -> Color(0xFF2E7D32)
        Trend.DOWN -> Color(0xFFC62828)
        Trend.NEUTRAL -> Color.Gray
    }

    Canvas(modifier = modifier) {
        val minPrice = data.minOrNull() ?: 0.0
        val maxPrice = data.maxOrNull() ?: 0.0
        val priceRange = (maxPrice - minPrice).coerceAtLeast(1.0)

        val width = size.width
        val height = size.height
        val xStep = width / (data.size - 1)

        val path = Path()
        data.forEachIndexed { index, price ->
            val x = index * xStep
            val y = height - (((price - minPrice) / priceRange) * height).toFloat()

            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = 3.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SparkLinePreview() {
    val data = listOf(4.4, 8.5, 10.0, 13.0, 16.4, 21.0, 23.0, 24.5, 27.8, 28.9)
    SparkLine(
        data = data,
        trend = Trend.UP,
        modifier = Modifier
            .width(150.dp)
            .height(50.dp)
    )
}