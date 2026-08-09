package com.pradeep.novacrypto.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PieChart(
    items: List<PieChartItem>,
    modifier: Modifier = Modifier
) {
    val total = items.sumOf { it.value.toDouble() }.toFloat()

    if(total <= 0f) return

    Canvas(
        modifier = modifier.size(180.dp)
    ) {
        var startAngle = -90f

        items.forEach { item ->
            val sweepAngle = 360f * (item.value / total)

            drawArc(
                color =  item.color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true
            )

            startAngle += sweepAngle
        }
    }
}

data class PieChartItem(
    val value: Float,
    val color: Color,
    val label: String
)

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 500
)
@Composable
private fun PieChartPreview() {
    val data = listOf(
        PieChartItem(
            value = 40f,
            color = Color(0xFF4CAF50),
            label = "Completed"
        ),
        PieChartItem(
            value = 35f,
            color = Color(0xFFFFC107),
            label = "In Progress"
        ),
        PieChartItem(
            value = 25f,
            color = Color(0xFFF44336),
            label = "Remaining"
        )
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PieChart(items = data)
    }
}

