package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.data.Link
import com.example.webcv.data.Logo
import com.example.webcv.data.Section
import com.varabyte.kobweb.navigation.BasePath
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.ContentBuilder
import org.jetbrains.compose.web.dom.ElementBuilder
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.TagElement
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLAnchorElement
import org.w3c.dom.HTMLButtonElement
import org.w3c.dom.HTMLElement

/** A file under `/img`, resolved against the deployment's base path. */
fun image(file: String): String = BasePath.prependTo("/img/$file")

/** For tags Compose HTML has no function for, such as `<dl>` and `<q>`. */
@Composable
fun Tag(name: String, vararg classes: String, content: ContentBuilder<HTMLElement>) {
    TagElement<HTMLElement>(ElementBuilder.createBuilder(name), { classes(*classes) }, content)
}

@Composable
fun Mono(text: String) = Span({ classes("mono") }) { Text(text) }

/** Decorative by default: the name is always written next to the logo. */
@Composable
fun LogoTile(logo: Logo, alt: String = "") {
    Span({
        classes("tile")
        if (logo.inset) classes("inset")
        attr("style", "background:${logo.background}")
    }) {
        if (logo.image != null) Img(image(logo.image), alt) else Text(logo.mono)
    }
}

@Composable
fun ExternalLink(href: String, vararg classes: String, content: ContentBuilder<HTMLAnchorElement>) {
    A(href, {
        classes(*classes)
        attr("target", "_blank")
        attr("rel", "noopener noreferrer")
    }, content)
}

@Composable
fun LinkChip(link: Link) = ExternalLink(link.href, "link") {
    LogoTile(link.logo)
    Text(link.label)
}

/** [pressed] marks a toggle and is announced as one; leave it null for a plain button. */
@Composable
fun Btn(
    vararg classes: String,
    label: String? = null,
    pressed: Boolean? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
    content: ContentBuilder<HTMLButtonElement>,
) {
    Button({
        classes(*classes)
        attr("type", "button")
        label?.let { attr("aria-label", it) }
        pressed?.let { attr("aria-pressed", it.toString()) }
        if (!enabled) attr("disabled", "")
        onClick { onClick() }
    }, content)
}

/** A link to a section of this page: scrolls smoothly and keeps the URL shareable. */
@Composable
fun SectionLink(
    section: Section,
    vararg classes: String,
    onNavigate: () -> Unit = {},
    content: ContentBuilder<HTMLAnchorElement>,
) {
    A("#${section.id}", {
        classes(*classes)
        onClick {
            // Let the browser own anything that is not a plain left click.
            if (it.ctrlKey || it.metaKey || it.shiftKey || it.altKey) return@onClick
            it.preventDefault()
            onNavigate()
            scrollToId(section.id)
        }
    }, content)
}

/** Scrolls to an element; the page's CSS decides whether that is smooth. */
fun scrollToId(id: String) {
    document.getElementById(id)?.scrollIntoView()
    window.history.replaceState(window.history.state, "", "#$id")
}
