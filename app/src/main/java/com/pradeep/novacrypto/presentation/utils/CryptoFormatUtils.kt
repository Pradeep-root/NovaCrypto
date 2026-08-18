package com.pradeep.novacrypto.presentation.utils

import java.math.BigDecimal
import java.math.RoundingMode

object CryptoFormatUtils {

    fun formatCurrency(
        value: Double,
        symbol: String,
        decimals: Int = 2
    ): String {
        val rounded = BigDecimal
            .valueOf(value)
            .setScale(decimals, RoundingMode.HALF_UP)

        return "$symbol${rounded.toPlainString()}"
    }

    fun formatCompactCurrency(
        value: Double,
        symbol: String = "$",
        decimals: Int = 2
    ): String {
        val amount = BigDecimal.valueOf(value)
        val abs = amount.abs()

        val divisor: BigDecimal
        val suffix: String

        when {
            abs >= BigDecimal("1_000_000_000_000".replace("_", "")) -> {
                divisor = BigDecimal("1000000000000")
                suffix = "T"
            }

            abs >= BigDecimal("1000000000") -> {
                divisor = BigDecimal("1000000000")
                suffix = "B"
            }

            abs >= BigDecimal("1000000") -> {
                divisor = BigDecimal("1000000")
                suffix = "M"
            }

            abs >= BigDecimal("1000") -> {
                divisor = BigDecimal("1000")
                suffix = "K"
            }

            else -> {
                return formatCurrency(value, symbol, decimals)
            }
        }

        val formatted = amount
            .divide(divisor, decimals, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()

        return "$symbol$formatted$suffix"
    }

    fun percentage(
        value: Double,
        decimals: Int = 2,
        showPlus: Boolean = true
    ): String {
        val rounded = BigDecimal
            .valueOf(value)
            .setScale(decimals, RoundingMode.HALF_UP)

        val sign = if (
            showPlus && rounded > BigDecimal.ZERO
        ) {
            "+"
        } else {
            ""
        }

        return "$sign${rounded.toPlainString()}%"
    }

}