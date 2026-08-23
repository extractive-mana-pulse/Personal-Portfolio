package com.example.webcv.ui

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.Span
import org.w3c.dom.parsing.DOMParser

/**
 * The design's icon set, inlined verbatim so `stroke: currentColor` keeps
 * inheriting the surrounding text colour — something an `<img>` cannot do.
 *
 * The markup is parsed as `image/svg+xml` rather than assigned through
 * `innerHTML`: an HTML-namespace parse lowercases `viewBox` and produces inert
 * elements that never paint. The wrapper is `display: contents`, so the `<svg>`
 * still lays out as a direct child of whatever contains the icon.
 *
 * Every string below is a hardcoded constant in this file, never user input.
 */
@Composable
private fun Glyph(size: Int, body: String) {
    val markup = """<svg xmlns="http://www.w3.org/2000/svg" width="$size" height="$size" """ +
        """viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" """ +
        """stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">$body</svg>"""

    Span(attrs = {
        classes("ico")
        ref { host ->
            host.innerHTML = ""
            val parsed = DOMParser().parseFromString(markup, "image/svg+xml").documentElement
            if (parsed != null) host.appendChild(host.ownerDocument!!.importNode(parsed, true))
            onDispose { host.innerHTML = "" }
        }
    })
}

object Icons {
    @Composable
    fun Monitor(size: Int = 19) = Glyph(
        size,
        """<rect width="20" height="14" x="2" y="3" rx="2"></rect><path d="M2 20h20"></path>"""
    )

    @Composable
    fun Handshake(size: Int = 19) = Glyph(
        size,
        """<path d="m11 17 2 2a1 1 0 1 0 3-3"></path>""" +
            """<path d="m14 14 2.5 2.5a1 1 0 1 0 3-3l-3.88-3.88a3 3 0 0 0-4.24 0l-.88.88a1 1 0 1 1-3-3l2.81-2.81a5.79 5.79 0 0 1 7.06-.87l.47.28a2 2 0 0 0 1.42.25L21 4"></path>""" +
            """<path d="M3 3 2 14l6.5 6.5a1 1 0 1 0 3-3"></path><path d="M3 4h8"></path>"""
    )

    @Composable
    fun Message(size: Int = 19) = Glyph(
        size,
        """<path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"></path>"""
    )

    @Composable
    fun ArrowUpRight(size: Int = 14) = Glyph(
        size,
        """<path d="M7 7h10v10"></path><path d="M7 17 17 7"></path>"""
    )

    @Composable
    fun Github(size: Int = 19) = Glyph(
        size,
        """<path d="M15 22v-4a4.8 4.8 0 0 0-1-3.5c3 0 6-2 6-5.5.08-1.25-.27-2.48-1-3.5.28-1.15.28-2.35 0-3.5 0 0-1 0-3 1.5-2.64-.5-5.36-.5-8 0C6 2 5 2 5 2c-.3 1.15-.3 2.35 0 3.5A5.4 5.4 0 0 0 4 9c0 3.5 3 5.5 6 5.5-.39.49-.68 1.05-.85 1.65-.17.6-.22 1.23-.15 1.85v4"></path>""" +
            """<path d="M9 18c-4.51 2-5-2-7-2"></path>"""
    )

    @Composable
    fun LinkedIn(size: Int = 19) = Glyph(
        size,
        """<path d="M16 8a6 6 0 0 1 6 6v7h-4v-7a2 2 0 0 0-4 0v7h-4v-7a6 6 0 0 1 6-6z"></path>""" +
            """<rect width="4" height="12" x="2" y="9"></rect><circle cx="4" cy="4" r="2"></circle>"""
    )

    @Composable
    fun Medium(size: Int = 19) = Glyph(
        size,
        """<path d="M21.174 6.812a1 1 0 0 0-3.986-3.987L3.842 16.174a2 2 0 0 0-.5.83l-1.321 4.352a.5.5 0 0 0 .623.622l4.353-1.32a2 2 0 0 0 .83-.497z"></path>""" +
            """<path d="m15 5 4 4"></path>"""
    )

    @Composable
    fun Mail(size: Int = 18) = Glyph(
        size,
        """<rect width="20" height="16" x="2" y="4" rx="2"></rect>""" +
            """<path d="m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7"></path>"""
    )

    @Composable
    fun MapPin(size: Int = 18) = Glyph(
        size,
        """<path d="M20 10c0 4.993-5.539 10.193-7.399 11.799a1 1 0 0 1-1.202 0C9.539 20.193 4 14.993 4 10a8 8 0 0 1 16 0"></path>""" +
            """<circle cx="12" cy="10" r="3"></circle>"""
    )

    @Composable
    fun Send(size: Int = 16) = Glyph(
        size,
        """<path d="M14.536 21.686a.5.5 0 0 0 .937-.024l6.5-19a.496.496 0 0 0-.635-.635l-19 6.5a.5.5 0 0 0-.024.937l7.93 3.18a2 2 0 0 1 1.112 1.11z"></path>""" +
            """<path d="m21.854 2.147-10.94 10.939"></path>"""
    )

    @Composable
    fun Menu(size: Int = 18) = Glyph(
        size,
        """<path d="M4 6h16"></path><path d="M4 12h16"></path><path d="M4 18h16"></path>"""
    )

    @Composable
    fun Close(size: Int = 18) = Glyph(
        size,
        """<path d="M18 6 6 18"></path><path d="m6 6 12 12"></path>"""
    )

    @Composable
    fun ChevronLeft(size: Int = 18) = Glyph(
        size,
        """<path d="m15 18-6-6 6-6"></path>"""
    )
}
