package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import com.example.webcv.data.Certificate
import com.example.webcv.data.Letter
import com.example.webcv.data.Logo
import com.example.webcv.data.ProjectPage
import com.example.webcv.data.Site
import com.example.webcv.data.certificates
import com.example.webcv.ui.Icons
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLElement
import org.w3c.dom.events.Event
import org.w3c.dom.events.KeyboardEvent

/** What the document viewer is showing. */
sealed interface Document {
    data class Cert(val index: Int) : Document
    data object Recommendation : Document
    data class Screenshot(val project: ProjectPage, val index: Int) : Document
}

/**
 * A modal. The page behind it is made `inert` by the caller, which keeps Tab and
 * screen readers inside; this handles Escape, scroll lock and handing focus back.
 */
@Composable
fun Modal(kind: String, label: String, onClose: () -> Unit, onKey: (String) -> Unit = {}, content: @Composable () -> Unit) {
    val close by rememberUpdatedState(onClose)
    val key by rememberUpdatedState(onKey)

    DisposableEffect(Unit) {
        val opener = document.activeElement as? HTMLElement
        val listener: (Event) -> Unit = {
            val pressed = (it as KeyboardEvent).key
            if (pressed == "Escape") close() else key(pressed)
        }
        window.addEventListener("keydown", listener)
        document.body?.style?.setProperty("overflow", "hidden")
        onDispose {
            window.removeEventListener("keydown", listener)
            document.body?.style?.removeProperty("overflow")
            // After this frame: the page is still inert here, and inert elements refuse focus.
            window.setTimeout({ opener?.focus() }, 0)
        }
    }

    Div({
        classes("scrim")
        onClick { if (it.target == it.currentTarget) close() }
    }) {
        Div({
            classes("dialog", kind)
            attr("role", "dialog")
            attr("aria-modal", "true")
            attr("aria-label", label)
            attr("tabindex", "-1")
            ref { it.focus(); onDispose { } }
        }) { content() }
    }
}

@Composable
fun DocumentViewer(shown: Document, onShow: (Document) -> Unit, onClose: () -> Unit) {
    when (shown) {
        is Document.Cert -> CertificateViewer(shown.index, { onShow(Document.Cert(it)) }, onClose)
        Document.Recommendation -> LetterViewer(onClose)
        is Document.Screenshot -> ScreenshotViewer(shown.project, shown.index, { onShow(shown.copy(index = it)) }, onClose)
    }
}

@Composable
private fun ViewerHead(logo: Logo, title: String, subtitle: String, onClose: () -> Unit, controls: @Composable () -> Unit) {
    Div({ classes("v-head") }) {
        LogoTile(logo)
        Div({ classes("v-title") }) {
            Text(title)
            Small { Text(subtitle) }
        }
        controls()
        Btn("icon-btn", label = "Close", onClick = onClose) { Icons.Close() }
    }
}

@Composable
private fun StepButtons(what: String, step: (Int) -> Unit) = Div({ classes("v-nav") }) {
    Btn("icon-btn", label = "Previous $what", onClick = { step(-1) }) { Icons.Previous() }
    Btn("icon-btn", label = "Next $what", onClick = { step(1) }) { Icons.Next() }
}

@Composable
private fun CertificateViewer(index: Int, onShow: (Int) -> Unit, onClose: () -> Unit) {
    val cert = certificates[index]
    val step = { by: Int -> onShow((index + by + certificates.size) % certificates.size) }

    Modal("viewer", "${cert.title} certificate", onClose, onKey = {
        if (it == "ArrowRight") step(1) else if (it == "ArrowLeft") step(-1)
    }) {
        ViewerHead(Logo(cert.logo), cert.title, "${cert.issuer} · ${cert.date}", onClose) {
            StepButtons("certificate", step)
        }
        Div({ classes("v-body") }) {
            Div({ classes("v-doc") }) { CertificateImage(cert) }
            Div({ classes("v-facts") }) {
                Tag("dl") { cert.facts.forEach { (term, value) -> Fact(term, value) } }
                if (cert.skills.isNotEmpty()) {
                    Div {
                        Span({ classes("muted") }) { Text("Covers") }
                        Div({ classes("chips") }) { cert.skills.forEach { Span { Text(it) } } }
                    }
                }
                cert.verifyUrl?.let { ExternalLink(it, "btn", "primary") { Text("Verify online") } }
                Mono("${index + 1} / ${certificates.size}")
            }
        }
    }
}

@Composable
private fun CertificateImage(cert: Certificate) {
    if (cert.image != null) {
        Img(image(cert.image), "${cert.title} certificate issued to ${Site.NAME}")
    } else {
        Div({ classes("v-missing") }) {
            Img(image(cert.logo), "")
            Span {
                Text(
                    if (cert.verifyUrl != null) "This certificate lives on ${cert.issuer}. Open it there to see it in full."
                    else "Certificate image coming soon."
                )
            }
        }
    }
}

@Composable
private fun LetterViewer(onClose: () -> Unit) {
    var language by remember { mutableStateOf(0) }

    Modal("viewer", "Letter of recommendation", onClose) {
        ViewerHead(Logo("masterbek.png"), "Letter of recommendation", Letter.SUBTITLE, onClose) {
            Div({ classes("langs"); attr("role", "group"); attr("aria-label", "Letter language") }) {
                Letter.scans.forEachIndexed { index, (label, _) ->
                    Btn(pressed = index == language, onClick = { language = index }) { Text(label) }
                }
            }
        }
        Div({ classes("v-body") }) {
            Div({ classes("v-doc") }) {
                val (label, file) = Letter.scans[language]
                Img(image(file), "Letter of recommendation from MASTERBEK LLC, in $label") { classes("letter") }
            }
        }
    }
}

@Composable
private fun ScreenshotViewer(project: ProjectPage, index: Int, onShow: (Int) -> Unit, onClose: () -> Unit) {
    val shot = project.shots[index]
    val step = { by: Int -> onShow((index + by + project.shots.size) % project.shots.size) }

    Modal("viewer", "${project.title} screenshots", onClose, onKey = {
        if (it == "ArrowRight") step(1) else if (it == "ArrowLeft") step(-1)
    }) {
        ViewerHead(
            project.logo, "${project.title}: ${shot.caption}",
            "Screenshot ${index + 1} of ${project.shots.size}, from the GitHub repository", onClose,
        ) { StepButtons("screenshot", step) }
        Div({ classes("v-body") }) {
            Div({ classes("v-doc") }) {
                Img(image(shot.image), "${project.title} screenshot, ${shot.caption}") {
                    classes(if (shot.wide) "tablet" else "handset")
                }
            }
        }
    }
}
