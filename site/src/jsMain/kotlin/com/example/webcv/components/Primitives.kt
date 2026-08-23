package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.navigation.BasePath
import org.jetbrains.compose.web.attributes.AttrsScope
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.ContentBuilder
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLAnchorElement
import org.w3c.dom.HTMLElement

/**
 * Resolves a site-absolute path against the deployment's base path, so the same
 * `/icons/x.png` works at the domain root and under a GitHub Pages project
 * subpath. The router is given un-prefixed routes — it prepends its own.
 */
fun sitePath(path: String): String = BasePath.prependTo(path)

/**
 * An in-app link. It stays a real `<a href>` — so middle-click, "open in new
 * tab" and crawlers all behave — but a plain click routes through Kobweb's
 * router instead of reloading the document.
 */
@Composable
fun AppLink(
    href: String,
    vararg classes: String,
    current: Boolean = false,
    attrs: (AttrsScope<HTMLAnchorElement>.() -> Unit)? = null,
    content: ContentBuilder<HTMLAnchorElement>,
) {
    val ctx = rememberPageContext()
    A(href = sitePath(href), attrs = {
        if (classes.isNotEmpty()) classes(*classes)
        if (current) attr("aria-current", "page")
        onClick { evt ->
            // Let the browser own anything that is not a plain left click.
            if (evt.ctrlKey || evt.metaKey || evt.shiftKey || evt.altKey || evt.button.toInt() != 0) return@onClick
            evt.preventDefault()
            ctx.router.navigateTo(href)
        }
        attrs?.invoke(this)
    }, content = content)
}

/** An outbound link. Always opens in a new tab, never leaks the referrer window. */
@Composable
fun ExtLink(
    href: String,
    vararg classes: String,
    ariaLabel: String? = null,
    content: ContentBuilder<HTMLAnchorElement>,
) {
    A(href = href, attrs = {
        if (classes.isNotEmpty()) classes(*classes)
        attr("target", "_blank")
        attr("rel", "noopener noreferrer")
        ariaLabel?.let { attr("aria-label", it) }
    }, content = content)
}

/** The blueprint frame's four registration marks. */
@Composable
fun Corners() {
    I(attrs = { classes("corner", "tl") })
    I(attrs = { classes("corner", "tr") })
    I(attrs = { classes("corner", "bl") })
    I(attrs = { classes("corner", "br") })
}

@Composable
fun Kicker(text: String, vararg extraClasses: String) {
    org.jetbrains.compose.web.dom.Div(attrs = { classes("kicker", *extraClasses) }) { Text(text) }
}

@Composable
fun TagChip(label: String, toneClass: String) {
    Span(attrs = { classes("tag", toneClass) }) { Text(label) }
}

/** A `<button>` carrying the design system's `.btn` classes. */
@Composable
fun Btn(
    vararg classes: String,
    ariaLabel: String? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
    content: ContentBuilder<HTMLElement>,
) {
    Button(attrs = {
        classes("btn", *classes)
        attr("type", "button")
        if (!enabled) attr("disabled", "")
        ariaLabel?.let { attr("aria-label", it) }
        onClick { if (enabled) onClick() }
    }, content = content)
}
