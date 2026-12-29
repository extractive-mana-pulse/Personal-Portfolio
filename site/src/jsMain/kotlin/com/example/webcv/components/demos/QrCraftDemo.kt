package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.components.copyToClipboard
import com.example.webcv.data.Site
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.Element

private const val PREVIEW_LENGTH = 140
private const val HISTORY_SIZE = 8

private enum class QrType(val label: String, val glyph: String, val background: String, val color: String, val hint: String) {
    Plain("Text", "T", "#E8E1FB", "#5B3FC4", "Type any text"),
    Link("Link", "↗", "#F2F8C4", "#6A7A00", "https://"),
    Contact("Contact", "☺", "#DDF1E7", "#1E7A4C", "Name, phone, email"),
    Phone("Phone Number", "☎", "#FBE5DA", "#B4501F", "+998 ..."),
    Location("Geolocation", "⌖", "#FBDDE7", "#B0255A", "41.3111, 69.2797"),
    Wifi("Wi-Fi", "≋", "#DDE6FB", "#2F55C4", "Network name"),
}

private data class QrCode(val type: QrType, val text: String, val generated: Boolean = false)

private val samples = listOf(
    "Link" to QrCode(QrType.Link, Site.GITHUB),
    "Wi-Fi" to QrCode(QrType.Wifi, "WIFI:S:Campus-Guest;T:WPA;P:mobiledev2025;;"),
    "Contact" to QrCode(QrType.Contact, "MECARD:N:Lackner,Philipp;ORG:PL Coding;URL:pl-coding.com;;"),
    "Long text" to QrCode(
        QrType.Plain,
        "QrCraft was built for the Mobile Dev Campus monthly challenge. The scanner opens straight to the camera, asks for permission once, and detects codes in real time with ML Kit. When a code holds a lot of text, the result screen shows the first lines and lets you expand the rest, so the Share and Copy buttons stay in reach.",
    ),
)

private sealed interface QrScreen {
    data object Scan : QrScreen
    data object Create : QrScreen
    data object History : QrScreen
    data class Compose(val type: QrType) : QrScreen
    data class Result(val code: QrCode) : QrScreen
}

@Composable
internal fun QrCraftDemo(toaster: Toaster) {
    var screen by remember { mutableStateOf<QrScreen>(QrScreen.Scan) }
    var history by remember { mutableStateOf(emptyList<QrCode>()) }
    val show = { code: QrCode ->
        history = (listOf(code) + history).take(HISTORY_SIZE)
        screen = QrScreen.Result(code)
    }

    val dark = screen is QrScreen.Scan || screen is QrScreen.Result
    Div({ classes("d-app", if (dark) "dark" else "light") }) {
        when (val current = screen) {
            QrScreen.Scan -> Scanner(show)
            QrScreen.Create -> Div({ classes("d-scroll") }) {
                B({ classes("q-title") }) { Text("Create QR") }
                Div({ classes("q-types") }) {
                    QrType.entries.forEach { type ->
                        Btn(onClick = { screen = QrScreen.Compose(type) }) {
                            Glyph(type)
                            Text(type.label)
                        }
                    }
                }
            }
            is QrScreen.Compose -> Composer(current.type, onBack = { screen = QrScreen.Create }, show)
            is QrScreen.Result -> Result(current.code, toaster, onBack = { screen = QrScreen.Scan })
            QrScreen.History -> Div({ classes("d-scroll") }) {
                B({ classes("q-title") }) { Text("Scan history") }
                if (history.isEmpty()) P({ classes("d-empty") }) { Text("Nothing yet. Scan or create a code and it shows up here.") }
                history.forEach { code ->
                    Btn("q-row", onClick = { screen = QrScreen.Result(code) }) {
                        Glyph(code.type)
                        Span {
                            B { Text("${code.type.label} · ${if (code.generated) "Generated" else "Scanned"}") }
                            Small { Text(code.text) }
                        }
                    }
                }
            }
        }
        Div({ classes("q-bar") }) {
            Btn(label = "History", pressed = screen == QrScreen.History, onClick = { screen = QrScreen.History }) { Icons.History() }
            Btn("q-scan", label = "Scan", onClick = { screen = QrScreen.Scan }) { Icons.Scan() }
            Btn(
                label = "Create", pressed = screen == QrScreen.Create || screen is QrScreen.Compose,
                onClick = { screen = QrScreen.Create },
            ) { Icons.Create() }
        }
    }
}

@Composable
private fun Glyph(type: QrType) = Span({
    classes("q-glyph")
    attr("aria-hidden", "true")
    attr("style", "background:${type.background};color:${type.color}")
}) { Text(type.glyph) }

@Composable
private fun Scanner(onScan: (QrCode) -> Unit) = Div({ classes("q-camera") }) {
    Span { Text("Point your camera at a QR code") }
    Div({ classes("q-frame") }) { repeat(5) { I() } }
    Small { Text("No camera here, so pick a code to scan:") }
    Div({ classes("q-samples") }) {
        samples.forEach { (label, code) -> Btn(onClick = { onScan(code) }) { Text(label) } }
    }
}

@Composable
private fun Composer(type: QrType, onBack: () -> Unit, onGenerate: (QrCode) -> Unit) {
    var draft by remember { mutableStateOf("") }
    val generate = { if (draft.isNotBlank()) onGenerate(QrCode(type, draft.trim(), generated = true)) }

    Div({ classes("d-scroll") }) {
        Div({ classes("d-top") }) {
            BackButton(onBack)
            B { Text(type.label) }
        }
        Div({ classes("q-form") }) {
            DemoField(draft, type.hint, type.label, onEnter = generate) { draft = it }
            Btn(enabled = draft.isNotBlank(), onClick = generate) { Text("Generate QR code") }
        }
    }
}

@Composable
private fun Result(code: QrCode, toaster: Toaster, onBack: () -> Unit) {
    var expanded by remember(code) { mutableStateOf(false) }
    val long = code.text.length > PREVIEW_LENGTH

    Div({ classes("d-scroll") }) {
        Div({ classes("d-top") }) {
            BackButton(onBack)
            B { Text(if (code.generated) "Your QR code" else "Scan Result") }
        }
        Div({ classes("q-code") }) { QrPicture(code) }
        Div({ classes("q-card") }) {
            B { Text(code.type.label) }
            P({ if (code.type == QrType.Link) classes("q-link") }) {
                Text(if (long && !expanded) code.text.take(PREVIEW_LENGTH) + "…" else code.text)
            }
            if (long) Btn("q-more", onClick = { expanded = !expanded }) { Text(if (expanded) "Show less" else "Show more") }
            Div({ classes("q-actions") }) {
                Btn(onClick = { toaster.show("Share sheet opens on a real device") }) { Text("Share") }
                Btn(onClick = { copyToClipboard(code.text) { toaster.show("Copied to clipboard") } }) { Text("Copy") }
            }
        }
    }
}

/** An illustration, not an encoder: a pattern that looks like a code and is always the same for the same text. */
@Composable
private fun QrPicture(code: QrCode) = Div({
    ref { host ->
        val svg = host.ownerDocument!!.createElementNS("http://www.w3.org/2000/svg", "svg")
        svg.setAttribute("viewBox", "0 0 $MODULES $MODULES")
        svg.setAttribute("shape-rendering", "crispEdges")
        svg.setAttribute("aria-hidden", "true")
        val path: Element = host.ownerDocument!!.createElementNS("http://www.w3.org/2000/svg", "path")
        path.setAttribute("d", qrPath(code.type.name + code.text))
        path.setAttribute("fill", "#11161B")
        svg.appendChild(path)
        host.appendChild(svg)
        onDispose { host.innerHTML = "" }
    }
})

private const val MODULES = 21

private fun qrPath(seed: String): String {
    var hash = seed.fold(-2128831035) { hash, char -> (hash xor char.code) * 16777619 }
    fun coin(): Boolean {
        hash = hash xor (hash shl 13)
        hash = hash xor (hash ushr 17)
        hash = hash xor (hash shl 5)
        return hash < 0
    }

    val far = MODULES - 7
    return buildString {
        for (y in 0 until MODULES) for (x in 0 until MODULES) {
            // Position inside one of the three corner squares, if this module is in one.
            val fx = if (x < 7) x else x - far
            val fy = if (y < 7) y else y - far
            val finder = fx in 0..6 && fy in 0..6 && !(x >= far && y >= far)
            val separator = (x in 0..7 || x >= far - 1) && (y in 0..7 || y >= far - 1) && !(x >= far - 1 && y >= far - 1)
            val on = when {
                finder -> fx == 0 || fx == 6 || fy == 0 || fy == 6 || (fx in 2..4 && fy in 2..4)
                separator -> false
                y == 6 -> x % 2 == 0
                x == 6 -> y % 2 == 0
                else -> coin()
            }
            if (on) append("M$x ${y}h1v1h-1z")
        }
    }
}
