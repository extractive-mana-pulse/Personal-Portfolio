package com.example.webcv.ui

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.Span
import org.w3c.dom.parsing.DOMParser

/**
 * Inline SVG, so `currentColor` keeps inheriting the surrounding text colour.
 *
 * The markup is parsed as `image/svg+xml` rather than assigned through
 * `innerHTML`: an HTML-namespace parse lowercases `viewBox` and produces inert
 * elements that never paint. The wrapper is `display: contents`, so the `<svg>`
 * still lays out as a direct child of whatever contains the icon.
 *
 * Every string below is a hardcoded constant in this file, never user input.
 */
@Composable
private fun Svg(attributes: String, body: String) {
    val markup = """<svg xmlns="http://www.w3.org/2000/svg" aria-hidden="true" $attributes>$body</svg>"""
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

@Composable
private fun Stroke(size: Int, width: Double, body: String) = Svg(
    """width="$size" height="$size" viewBox="0 0 24 24" fill="none" stroke="currentColor" """ +
        """stroke-width="$width" stroke-linecap="round" stroke-linejoin="round"""",
    body,
)

object Icons {
    @Composable
    fun Sun() = Stroke(19, 1.8, """<circle cx="12" cy="12" r="4.2"/><path d="M12 2.5v2.2M12 19.3v2.2M4.6 4.6l1.6 1.6M17.8 17.8l1.6 1.6M2.5 12h2.2M19.3 12h2.2M4.6 19.4l1.6-1.6M17.8 6.2l1.6-1.6"/>""")

    @Composable
    fun Moon() = Stroke(18, 1.8, """<path d="M20.5 14.2A8.5 8.5 0 0 1 9.8 3.5a8.5 8.5 0 1 0 10.7 10.7z"/>""")

    @Composable
    fun Close(size: Int = 14) = Stroke(size, 2.4, """<path d="M6 6l12 12M18 6L6 18"/>""")

    @Composable
    fun Previous() = Stroke(14, 2.4, """<path d="M15 6l-6 6 6 6"/>""")

    @Composable
    fun Next() = Stroke(14, 2.4, """<path d="M9 6l6 6-6 6"/>""")

    @Composable
    fun Expand() = Stroke(12, 2.4, """<path d="M15 3h6v6M9 21H3v-6M21 3l-7 7M3 21l7-7"/>""")

    @Composable
    fun Check() = Stroke(30, 2.4, """<path d="M5 12.5l4.5 4.5L19 7.5"/>""")

    @Composable
    fun Plus() = Stroke(20, 2.4, """<path d="M12 5v14M5 12h14"/>""")

    @Composable
    fun Play() = Svg("""width="22" height="22" viewBox="0 0 24 24" fill="currentColor"""", """<path d="M8 5.5v13l11-6.5z"/>""")

    @Composable
    fun Send() = Svg("""width="16" height="16" viewBox="0 0 24 24" fill="currentColor"""", """<path d="M3 20l18-8L3 4v6l12 2-12 2z"/>""")

    @Composable
    fun History() = Stroke(18, 2.0, """<path d="M3 12a9 9 0 103-6.7L3 8"/><path d="M3 3v5h5M12 7v5l3 2"/>""")

    @Composable
    fun Scan() = Stroke(22, 2.0, """<path d="M4 8V5a1 1 0 011-1h3M16 4h3a1 1 0 011 1v3M20 16v3a1 1 0 01-1 1h-3M8 20H5a1 1 0 01-1-1v-3M7 12h10"/>""")

    @Composable
    fun Create() = Stroke(18, 2.0, """<circle cx="12" cy="12" r="9"/><path d="M12 8v8M8 12h8"/>""")

    @Composable
    fun Search() = Stroke(13, 2.6, """<circle cx="11" cy="11" r="7"/><path d="M20 20l-4-4"/>""")

    @Composable
    fun Compose() = Svg(
        """width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="#E0A800" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"""",
        """<path d="M12 20h9"/><path d="M16.5 3.5a2.1 2.1 0 013 3L7 19l-4 1 1-4z"/>""",
    )

    @Composable
    fun Quote() = Svg(
        """width="22" height="22" viewBox="0 0 24 24" fill="currentColor"""",
        """<path d="M7.2 6C4.9 7.3 3.5 9.6 3.5 12.6V18h6v-6H6.6c0-1.9.9-3.3 2.4-4.2L7.2 6zm10 0c-2.3 1.3-3.7 3.6-3.7 6.6V18h6v-6h-2.9c0-1.9.9-3.3 2.4-4.2L17.2 6z"/>""",
    )

    @Composable
    fun Gmail() = Svg(
        """width="15" height="15" viewBox="0 0 24 24"""",
        """<path fill="#EA4335" d="M24 5.457v13.909c0 .904-.732 1.636-1.636 1.636h-3.819V11.73L12 16.64l-6.545-4.91v9.273H1.636A1.636 1.636 0 0 1 0 19.366V5.457c0-2.023 2.309-3.178 3.927-1.964L5.455 4.64 12 9.548l6.545-4.91 1.528-1.145C21.69 2.28 24 3.434 24 5.457z"/>""",
    )

    @Composable
    fun Signal() = Svg("""width="12" height="10" viewBox="0 0 12 10"""", """<path d="M0 10h12V0z" fill="currentColor"/>""")

    @Composable
    fun Battery() = Svg(
        """width="16" height="9" viewBox="0 0 16 9"""",
        """<rect x=".5" y=".5" width="13" height="8" rx="2" fill="none" stroke="currentColor"/><rect x="2" y="2" width="8" height="5" rx="1" fill="currentColor"/><rect x="14" y="3" width="1.5" height="3" fill="currentColor"/>""",
    )
}
