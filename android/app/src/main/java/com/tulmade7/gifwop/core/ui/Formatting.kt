package com.tulmade7.gifwop.core.ui

import kotlin.math.roundToInt

private val GROUP_SEPARATOR = Char(0x2009)

private val PERCENT_SIGN = Char(0x0025).toString()

fun formatPoints(value: Int): String {
    val digits = value.toString()
    if (digits.length <= 3) return digits
    val builder = StringBuilder()
    val head = digits.length % 3
    if (head > 0) builder.append(digits.substring(0, head))
    var index = head
    while (index < digits.length) {
        if (builder.isNotEmpty()) builder.append(GROUP_SEPARATOR)
        builder.append(digits.substring(index, index + 3))
        index += 3
    }
    return builder.toString()
}

private fun twoDecimals(value: Double): String {
    val scaled = (value * 100.0).roundToInt()
    return (scaled / 100).toString() + "." + (scaled % 100).toString().padStart(2, '0')
}

private fun trimmedDecimals(value: Double): String {
    val scaled = (value * 100.0).roundToInt()
    val whole = scaled / 100
    val rest = scaled % 100
    return if (rest % 10 == 0) {
        whole.toString() + "." + (rest / 10).toString()
    } else {
        whole.toString() + "." + rest.toString().padStart(2, '0')
    }
}

fun formatGravity(value: Double): String = twoDecimals(value)

fun formatHardness(value: Double): String = trimmedDecimals(value)

fun formatMultiplier(value: Float): String = "x" + trimmedDecimals(value.toDouble())

fun formatPercent(value: Int): String = value.toString() + PERCENT_SIGN
