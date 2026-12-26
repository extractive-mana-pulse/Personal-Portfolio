package com.example.webcv.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.browser.document
import kotlinx.browser.localStorage

private const val STORAGE_KEY = "theme"

/**
 * Dark unless the visitor picked light. The choice is a `light` class on `<html>`,
 * which a small inline script (see build.gradle.kts) restores before first paint.
 */
object Theme {
    var isDark by mutableStateOf(document.documentElement?.classList?.contains("light") != true)
        private set

    fun toggle() {
        isDark = !isDark
        document.documentElement?.classList?.toggle("light", !isDark)
        // Storage can throw in a private window; the toggle still works for this visit.
        runCatching { localStorage.setItem(STORAGE_KEY, if (isDark) "dark" else "light") }
    }
}
