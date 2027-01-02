package com.androiduilab.helpers.clicks

import android.os.SystemClock

/**
 * Stops a fast double tap from doing the same thing twice,
 * like opening a page two times.
 *
 * Keep one guard for each button. In Compose, wrap it in remember { ClickGuard() }.
 */
class ClickGuard(
    private val waitMillis: Long = 600L,
    private val clock: () -> Long = { SystemClock.elapsedRealtime() },
) {
    private var lastClick: Long? = null

    /** Runs [action], unless the last one ran less than [waitMillis] ago. */
    fun click(action: () -> Unit) {
        val now = clock()
        val last = lastClick
        if (last != null && now - last < waitMillis) return
        lastClick = now
        action()
    }
}
