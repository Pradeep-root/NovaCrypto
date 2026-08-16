package com.pradeep.novacrypto.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pradeep.novacrypto.presentation.market.Trend
import kotlin.math.abs

import java.util.Locale

@Composable
fun TrendPercentage(
    modifier: Modifier = Modifier,
    percentage: Double,
    trend: Trend,
) {
    val color = if (trend == Trend.UP) Color(0xFF2E7D32) else Color(0xFFC62828)
    val backgroundColor = if (trend == Trend.UP) Color(0xFFE6F7ED) else Color(0xFFFFEBEE)

    Row(
        modifier.background(
            color = backgroundColor,
            shape = RoundedCornerShape(8.dp)
        ).padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (trend == Trend.UP) Icons.Filled.ArrowDropUp else Icons.Filled.ArrowDropDown,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = "${String.format(Locale.US, "%.2f", abs(percentage))}%",
            color = color,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}


@Preview
@Composable
fun TrendPercentagePreview() {
    Column {
        TrendPercentage(percentage = 4.7, trend = Trend.UP)
        Spacer(Modifier.size(10.dp))
        TrendPercentage(percentage = 1.2, trend = Trend.DOWN)
    }
}