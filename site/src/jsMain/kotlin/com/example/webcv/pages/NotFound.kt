package com.example.webcv.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.webcv.data.Section
import com.example.webcv.data.Site
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.navigation.BasePath
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

/** The site used to be several pages. Their addresses now lead to the matching section. */
private val movedPages = mapOf(
    "work" to Section.Projects,
    "resume" to Section.Experience,
    "writing" to Section.Contact,
    "contact" to Section.Contact,
)

@Page("404")
@Composable
fun NotFoundPage() = NotFoundContent()

@Composable
fun NotFoundContent() {
    val home = BasePath.prependTo("/")

    LaunchedEffect(Unit) {
        document.title = "Page not found · ${Site.NAME}"
        val page = window.location.pathname.removePrefix(home).substringBefore('/')
        movedPages[page]?.let { window.location.replace("$home#${it.id}") }
    }

    Div({ classes("pf") }) {
        Div({ classes("nf", "wrap") }) {
            P({ classes("kicker") }) { Text("Error 404") }
            H1 { Text("Nothing at this address.") }
            P({ classes("hero-lede") }) { Text("The page moved, or the link was wrong to begin with.") }
            A(home, { classes("btn", "primary") }) { Text("Go to the portfolio") }
        }
    }
}
