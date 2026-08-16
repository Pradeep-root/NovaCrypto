package com.pradeep.novacrypto.presentation.market

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pradeep.novacrypto.presentation.components.SparkLine
import com.pradeep.novacrypto.presentation.components.TrendPercentage

@Composable
fun TrendingComponent(
    uiState: TrendingState,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth()
    ) {
        items(uiState.data) { item ->
            TrendingCard(item = item)
        }
    }
}

@Composable
fun TrendingCard(
    item: TrendingModel,
    modifier: Modifier = Modifier,
) {
    Card(
        shape = RoundedCornerShape(48.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F7FF)),
        modifier = modifier
            .width(320.dp)
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(Color(0xFFFFF9E6), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (item.coinCode == "BTC") "₿" else item.name.take(1),
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.Black
                    )
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = item.coinCode,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF8E8E93)
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            SparkLine(
                data = item.sparkLineData,
                trend = item.trend,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = item.currentPrice,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(Modifier.height(16.dp))

            TrendPercentage(
                percentage = item.trendPercentage,
                trend = item.trend
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrendingCardPreview() {
    TrendingCard(
        item = TrendingModel(
            iconUrl = "",
            name = "Bitcoin",
            coinCode = "BTC",
            sparkLineData = listOf(60000.0, 61000.0, 59500.0, 62000.0, 61500.0, 63000.0, 62500.0, 64000.0, 65000.0, 66000.0, 67420.0),
            trend = Trend.UP,
            currentPrice = "$67,420",
            trendPercentage = 3.24
        )
    )
}

@Preview(showBackground = true)
@Composable
fun TrendingComponentPreview() {
    TrendingComponent(
        uiState = TrendingState(
            data = listOf(
                TrendingModel(
                    iconUrl = "",
                    name = "Bitcoin",
                    coinCode = "BTC",
                    sparkLineData = listOf(60000.0, 61000.0, 59500.0, 62000.0, 63000.0),
                    trend = Trend.UP,
                    currentPrice = "$63,120.45",
                    trendPercentage = 2.4
                ),
                TrendingModel(
                    iconUrl = "",
                    name = "Ethereum",
                    coinCode = "ETH",
                    sparkLineData = listOf(3500.0, 3400.0, 3450.0, 3300.0, 3200.0),
                    trend = Trend.DOWN,
                    currentPrice = "$3,210.12",
                    trendPercentage = -1.8
                )
            )
        )
    )
}

data class TrendingState(
    val data: List<TrendingModel> = listOf()
)

data class TrendingModel(
    val iconUrl: String = "",
    val name: String = "",
    val coinCode: String = "",
    val sparkLineData: List<Double> = listOf(),
    val trend: Trend,
    val currentPrice: String,
    val trendPercentage: Double
)

enum class Trend {
    UP, DOWN, NEUTRAL
}
