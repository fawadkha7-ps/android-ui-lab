package com.androiduilab.helpers.numbers

import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Makes a big number short, for small labels like a like count.
 *
 * 950 stays 950, 1200 becomes 1.2K, 3400000 becomes 3.4M.
 * It rounds down, so the label never shows more than the real number.
 */
fun shortNumber(value: Long): String {
    val size = BigDecimal(value).abs()
    val (step, letter) = when {
        size >= BigDecimal(1_000_000_000L) -> 1_000_000_000L to "B"
        size >= BigDecimal(1_000_000L) -> 1_000_000L to "M"
        size >= BigDecimal(1_000L) -> 1_000L to "K"
        else -> return value.toString()
    }
    val short = BigDecimal(value).divide(BigDecimal(step), 1, RoundingMode.DOWN)
    return short.stripTrailingZeros().toPlainString() + letter
}
