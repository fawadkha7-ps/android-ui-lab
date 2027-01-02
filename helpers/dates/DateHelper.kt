package com.androiduilab.helpers.dates

import java.text.DateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Turns a time in milliseconds into a short, readable date.
 * The order and month names follow the given language.
 * Works on all Android versions, with no extra library.
 */
fun formatDate(
    timeMillis: Long,
    locale: Locale = Locale.getDefault(),
    timeZone: TimeZone = TimeZone.getDefault(),
): String {
    val format = DateFormat.getDateInstance(DateFormat.MEDIUM, locale)
    format.timeZone = timeZone
    return format.format(Date(timeMillis))
}

/** True when both times fall on the same calendar day. */
fun isSameDay(
    firstMillis: Long,
    secondMillis: Long,
    timeZone: TimeZone = TimeZone.getDefault(),
): Boolean {
    val first = Calendar.getInstance(timeZone).apply { timeInMillis = firstMillis }
    val second = Calendar.getInstance(timeZone).apply { timeInMillis = secondMillis }
    return first.get(Calendar.ERA) == second.get(Calendar.ERA) &&
        first.get(Calendar.YEAR) == second.get(Calendar.YEAR) &&
        first.get(Calendar.DAY_OF_YEAR) == second.get(Calendar.DAY_OF_YEAR)
}
