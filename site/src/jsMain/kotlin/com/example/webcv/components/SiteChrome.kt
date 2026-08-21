package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.data.Contact
import com.example.webcv.data.Routes
import com.example.webcv.i18n.Language
import com.example.webcv.i18n.LocalLanguageController
import com.example.webcv.i18n.Strings
import com.example.webcv.i18n.strings
import com.example.webcv.ui.Icons
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Footer
import org.jetbrains.compose.web.dom.Header
import org.jetbrains.compose.web.dom.Main
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

/** Which top-level route is showing, so the header can mark it current. */
enum class NavItem(val route: String) {
    Work(Routes.WORK),
    Resume(Routes.RESUME),
    Writing(Routes.WRITING),
    Contact(Routes.CONTACT);

    fun label(s: Strings) = when (this) {
        Work -> s.navWork
        Resume -> s.navResume
        Writing -> s.navWriting
        Contact -> s.navContact
    }
}

/**
 * Header, page body and footer. Every route renders through this, so the shell
 * is identical across the seven screens the design specifies.
 */
@Composable
fun PageScaffold(
    active: NavItem?,
    title: String,
    content: @Composable () -> Unit,
) {
    LaunchedEffect(title) { document.title = title }

    Div(attrs = { classes("site") }) {
        SiteHeader(active)
        Main(attrs = { classes("shell") }) { content() }
        SiteFooter()
    }
}

@Composable
private fun SiteHeader(active: NavItem?) {
    val s = strings
    var menuOpen by remember { mutableStateOf(false) }

    // A route change closes the drawer; without this it would stay open over
    // the page the reader just navigated to.
    LaunchedEffect(active) { menuOpen = false }

    Header(attrs = { classes("hdr") }) {
        AppLink(Routes.HOME, "hdr-brand") {
            Span(attrs = { classes("hdr-mark") }) { Text(s.brandMark) }
            Span(attrs = { classes("hdr-name-full") }) { Text(s.brandFull) }
            Span(attrs = { classes("hdr-name-short") }) { Text(s.brandShort) }
        }

        Nav(attrs = { classes("hdr-desktop") }) {
            NavItem.entries.forEach { item ->
                AppLink(item.route, "nav-l", current = item == active) { Text(item.label(s)) }
            }
            LanguagePicker()
            AppLink(Routes.CONTACT, "btn", "btn-primary") { Text(s.hireMe) }
        }

        Div(attrs = { classes("hdr-mobile") }) {
            Btn(
                "btn-secondary", "btn-44",
                ariaLabel = if (menuOpen) s.closeMenu else s.openMenu,
                onClick = { menuOpen = !menuOpen },
            ) {
                if (menuOpen) Icons.Close() else Icons.Menu()
            }
        }
    }

    if (menuOpen) {
        Nav(attrs = { classes("drawer") }) {
            NavItem.entries.forEach { item ->
                AppLink(item.route, "drawer-l", current = item == active) { Text(item.label(s)) }
            }
            Div(attrs = { classes("drawer-foot") }) {
                LanguagePicker()
                AppLink(Routes.CONTACT, "btn", "btn-primary", "btn-block", "btn-touch") { Text(s.hireMe) }
            }
        }
    }
}

@Composable
private fun LanguagePicker() {
    val controller = LocalLanguageController.current
    val s = strings
    Div(attrs = {
        classes("seg", "lang")
        attr("role", "group")
        attr("aria-label", s.languageLabel)
    }) {
        Language.entries.forEach { language ->
            val selected = language == controller.language
            org.jetbrains.compose.web.dom.Button(attrs = {
                classes("seg-opt")
                attr("type", "button")
                attr("aria-pressed", selected.toString())
                attr("lang", language.code)
                onClick { controller.select(language) }
            }) { Text(language.label) }
        }
    }
}

@Composable
private fun SiteFooter() {
    val s = strings
    // The design is dated 2026; read the real year so the notice never goes stale.
    val year = remember { runCatching { js("new Date().getFullYear()") as Int }.getOrDefault(2026) }

    Footer(attrs = { classes("ftr") }) {
        Span(attrs = { classes("ftr-copy") }) { Text(s.copyright(year)) }
        Div(attrs = { classes("ftr-links") }) {
            ExtLink(Contact.GITHUB) { Text(s.linkGithub) }
            ExtLink(Contact.LINKEDIN) { Text(s.linkLinkedin) }
            ExtLink(Contact.MEDIUM) { Text(s.linkMedium) }
            ExtLink(Contact.MAILTO) { Text(s.linkEmail) }
        }
    }
}

/** Scrolls to the top after an in-app navigation, the way a real page load would. */
@Composable
fun ScrollToTop(key: Any?) {
    LaunchedEffect(key) { runCatching { window.scrollTo(0.0, 0.0) } }
}
