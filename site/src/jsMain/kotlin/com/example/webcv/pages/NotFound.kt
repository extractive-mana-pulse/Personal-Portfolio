package com.example.webcv.pages

import androidx.compose.runtime.Composable
import com.example.webcv.components.AppLink
import com.example.webcv.components.Corners
import com.example.webcv.components.Kicker
import com.example.webcv.components.PageScaffold
import com.example.webcv.data.Routes
import com.example.webcv.i18n.strings
import com.varabyte.kobweb.core.Page
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Page("404")
@Composable
fun NotFoundPage() = NotFoundContent()

/**
 * Also rendered in place when a `/work/{slug}` route names a project that does
 * not exist, so a bad deep link lands on the design's 404 rather than a blank.
 */
@Composable
fun NotFoundContent() {
    val s = strings

    PageScaffold(active = null, title = "404 — ${s.brandFull}") {
        Div(attrs = { classes("nf") }) {
            Div(attrs = { classes("nf-copy") }) {
                Kicker(s.notFoundKicker)
                H1 { Text(s.notFoundTitle) }
                P { Text(s.notFoundBody) }
                Div(attrs = { classes("nf-cta") }) {
                    AppLink(Routes.WORK, "btn", "btn-primary", "btn-lg") { Text(s.notFoundBackToWork) }
                    AppLink(Routes.HOME, "btn", "btn-secondary", "btn-lg") { Text(s.notFoundHome) }
                }
            }
            Div(attrs = { classes("nf-plate") }) {
                Div(attrs = { classes("blueprint", "nf-num") }) {
                    Corners()
                    Text("404")
                }
            }
        }
    }
}
