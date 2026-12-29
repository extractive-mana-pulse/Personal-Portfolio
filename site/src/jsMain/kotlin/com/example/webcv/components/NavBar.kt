package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.data.Section
import com.example.webcv.data.Site
import com.example.webcv.ui.Icons
import com.example.webcv.ui.Theme
import com.varabyte.kobweb.core.rememberPageContext
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.HTMLElement
import org.w3c.dom.events.Event

@Composable
fun NavBar() {
    val router = rememberPageContext().router
    val active = rememberActiveSection()

    // On a phone the links scroll sideways: keep the current one in view.
    LaunchedEffect(active) {
        val links = document.getElementById("nav-links") ?: return@LaunchedEffect
        val current = links.querySelector(".on") as? HTMLElement
        links.scrollLeft = ((current?.offsetLeft ?: 0) - 40).toDouble()
    }

    Div({ classes("nav") }) {
        Nav({ classes("wrap") }) {
            InternalLink("/", "brand", onNavigate = {
                if (document.getElementById("top") != null) scrollToId("top") else router.navigateTo("/")
            }) {
                Span({ classes("brand-mark"); attr("aria-hidden", "true") }) { Text("MS") }
                Text(Site.NAME)
            }
            Div({ id("nav-links"); classes("nav-links") }) {
                Section.entries.forEach { section ->
                    val on = section == active
                    SectionLink(section, "nl", if (on) "on" else "off") { Text(section.label) }
                }
            }
            Btn(
                "icon-btn", "big",
                label = if (Theme.isDark) "Switch to light theme" else "Switch to dark theme",
                onClick = Theme::toggle,
            ) {
                if (Theme.isDark) Icons.Sun() else Icons.Moon()
            }
        }
    }
}

/** The last section whose top has passed the upper third of the viewport; none on a project page. */
@Composable
private fun rememberActiveSection(): Section? {
    var active by remember { mutableStateOf<Section?>(null) }
    DisposableEffect(Unit) {
        val update: (Event?) -> Unit = {
            val root = document.documentElement
            val atBottom = root != null && window.innerHeight + window.scrollY >= root.scrollHeight - 2
            active = if (atBottom && window.scrollY > 0) {
                Section.entries.last().takeIf { document.getElementById(it.id) != null }
            } else {
                Section.entries.lastOrNull {
                    val top = document.getElementById(it.id)?.getBoundingClientRect()?.top
                    top != null && top <= window.innerHeight * 0.35
                }
            }
        }
        update(null)
        window.addEventListener("scroll", update)
        window.addEventListener("resize", update)
        onDispose {
            window.removeEventListener("scroll", update)
            window.removeEventListener("resize", update)
        }
    }
    return active
}
