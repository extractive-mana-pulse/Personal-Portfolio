package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.browser.document
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.ContentBuilder
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLButtonElement

private const val START =
    "<div>Hello World</div><div><b>Hello World</b></div><div><i>Hello World</i></div><div><u>Hello World</u></div>" +
        "<div><strike>Hello World</strike></div><div><font color=\"#D9541E\">Hello World</font></div>" +
        "<div>Try it: select a word and press B.</div>"

private val fonts = listOf("Sans" to "IBM Plex Sans", "Serif" to "Georgia", "Mono" to "IBM Plex Mono")
private val sizes = listOf("Small" to "2", "Medium" to "3", "Large" to "5")
private val colors = listOf("Ink" to "#1D2330", "Orange" to "#D9541E", "Purple" to "#7F52FF", "Green" to "#1E8E5A", "Blue" to "#2F6FE0")

private enum class Panel { Palette, More }

/** Deprecated, but still the only formatting command every browser has built in, and enough for a demo. */
private fun format(command: String, value: String? = null) {
    val page = document.asDynamic()
    page.execCommand("styleWithCSS", false, false)
    page.execCommand(command, false, value)
}

@Composable
internal fun RichTextDemo() {
    var panel by remember { mutableStateOf<Panel?>(null) }
    var ink by remember { mutableStateOf(colors.first().second) }
    val toggle = { which: Panel -> panel = if (panel == which) null else which }

    Div({ classes("d-app") }) {
        Div({ classes("r-head") }) {
            B { Text("New note") }
            Small { Text("Select text, then style it") }
        }
        // The browser owns what is inside: Compose only puts the starting text there.
        Div({
            classes("r-editor")
            attr("contenteditable", "true")
            attr("spellcheck", "false")
            attr("role", "textbox")
            attr("aria-multiline", "true")
            attr("aria-label", "Rich text editor")
            ref { it.innerHTML = START; onDispose { } }
        })
        if (panel == Panel.More) {
            Div({ classes("r-more") }) {
                Div {
                    Small { Text("Font") }
                    fonts.forEach { (label, family) ->
                        Tool(style = "font-family:'$family'", onClick = { format("fontName", family) }) { Text(label) }
                    }
                }
                Div {
                    Small { Text("Size") }
                    sizes.forEach { (label, size) -> Tool(onClick = { format("fontSize", size) }) { Text(label) } }
                }
                Div {
                    Tool(style = "text-decoration:line-through", onClick = { format("strikeThrough") }) { Text("Strikethrough") }
                    Tool(onClick = { format("removeFormat") }) { Text("↺ Reset") }
                }
            }
        }
        if (panel == Panel.Palette) {
            Div({ classes("r-palette") }) {
                colors.forEach { (name, hex) ->
                    Tool(label = name, style = "background:$hex", onClick = {
                        format("foreColor", hex)
                        ink = hex
                        panel = null
                    }) { }
                }
            }
        }
        Div({ classes("r-bar"); attr("role", "toolbar"); attr("aria-label", "Formatting") }) {
            Tool("Bold", "font-weight:700", onClick = { format("bold") }) { Text("B") }
            Tool("Italic", "font-style:italic", onClick = { format("italic") }) { Text("I") }
            Tool("Underline", "text-decoration:underline", onClick = { format("underline") }) { Text("U") }
            I()
            Tool("Text color", expanded = panel == Panel.Palette, onClick = { toggle(Panel.Palette) }) {
                Span({ classes("r-ink"); attr("style", "background:$ink") })
            }
            I()
            Tool("More options", expanded = panel == Panel.More, onClick = { toggle(Panel.More) }) { Text("⋮") }
        }
    }
}

/** A button that leaves the selection in the editor alone when it is pressed. */
@Composable
private fun Tool(
    label: String? = null,
    style: String? = null,
    expanded: Boolean? = null,
    onClick: () -> Unit,
    content: ContentBuilder<HTMLButtonElement>,
) {
    Button({
        attr("type", "button")
        label?.let { attr("aria-label", it) }
        style?.let { attr("style", it) }
        expanded?.let { attr("aria-expanded", it.toString()) }
        onMouseDown { it.preventDefault() }
        onClick { onClick() }
    }, content)
}
