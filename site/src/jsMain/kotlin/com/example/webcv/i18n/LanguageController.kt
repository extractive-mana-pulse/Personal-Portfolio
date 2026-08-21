package com.example.webcv.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.browser.document
import kotlinx.browser.localStorage
import kotlinx.browser.window

private const val STORAGE_KEY = "webcv.lang"

/**
 * Holds the active [Language] and mirrors it into `localStorage` and `<html lang>`.
 *
 * Storage is best-effort: a private window or a headless export run can throw on
 * access, and the site has to keep working when it does.
 */
@Stable
class LanguageController(initial: Language) {
    var language by mutableStateOf(initial)
        private set

    fun select(next: Language) {
        if (next == language) return
        language = next
        runCatching { localStorage.setItem(STORAGE_KEY, next.code) }
        applyDocumentLang()
    }

    fun applyDocumentLang() {
        runCatching { document.documentElement?.setAttribute("lang", language.code) }
    }

    companion object {
        /** Stored choice first, then the browser's preference, then English. */
        fun restore(): Language {
            val stored = runCatching { localStorage.getItem(STORAGE_KEY) }.getOrNull()
            Language.entries.firstOrNull { it.code == stored }?.let { return it }
            val browser = runCatching { window.navigator.language }.getOrNull()
            return Language.fromTag(browser) ?: Language.Default
        }
    }
}

val LocalLanguageController = staticCompositionLocalOf<LanguageController> {
    error("No LanguageController provided — is the composable outside AppEntry?")
}

val LocalStrings = staticCompositionLocalOf<Strings> { Language.Default.strings }

/** Shorthand so composables can read `strings.navWork` without a local of their own. */
val strings: Strings
    @Composable get() = LocalStrings.current
