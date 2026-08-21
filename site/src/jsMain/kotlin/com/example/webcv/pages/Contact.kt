package com.example.webcv.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.components.ExtLink
import com.example.webcv.components.Kicker
import com.example.webcv.components.NavItem
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ScrollToTop
import com.example.webcv.data.Contact
import com.example.webcv.data.Routes
import com.example.webcv.i18n.strings
import com.example.webcv.ui.Icons
import com.varabyte.kobweb.core.Page
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.dom.Aside
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Label
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextArea

private val EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()

@Page
@Composable
fun ContactPage() {
    val s = strings
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var emailTouched by remember { mutableStateOf(false) }

    val emailValid = email.matches(EMAIL_PATTERN)
    val showEmailError = emailTouched && email.isNotBlank() && !emailValid
    val canSend = name.isNotBlank() && emailValid && message.isNotBlank()

    ScrollToTop(Routes.CONTACT)

    PageScaffold(active = NavItem.Contact, title = "${s.contactTitle} — ${s.brandFull}") {
        Div(attrs = { classes("ct") }) {
            Div {
                Kicker(s.contactKicker)
                H1 { Text(s.contactTitle) }
                P(attrs = { classes("ct-lede") }) { Text(s.contactLede) }

                Div(attrs = { classes("ct-row") }) {
                    Div(attrs = { classes("field") }) {
                        Label(forId = "ct-name") { Text(s.fieldName) }
                        Input(InputType.Text) {
                            classes("input")
                            id("ct-name")
                            value(name)
                            attr("placeholder", s.fieldNamePlaceholder)
                            attr("autocomplete", "name")
                            onInput { name = it.value }
                        }
                    }
                    Div(attrs = { classes("field") }) {
                        Label(forId = "ct-mail") { Text(s.fieldEmail) }
                        Input(InputType.Email) {
                            classes("input")
                            if (showEmailError) classes("is-invalid")
                            id("ct-mail")
                            value(email)
                            attr("placeholder", s.fieldEmailPlaceholder)
                            attr("autocomplete", "email")
                            if (showEmailError) attr("aria-invalid", "true")
                            onInput { email = it.value }
                            onBlur { emailTouched = true }
                        }
                        if (showEmailError) {
                            Span(attrs = {
                                attr("role", "alert")
                                attr("style", "display:block;margin-top:6px;font-size:12px;color:#b3261e")
                            }) { Text(s.contactInvalidEmail) }
                        }
                    }
                }

                Div(attrs = { classes("field"); attr("style", "margin-bottom:22px") }) {
                    Label(forId = "ct-msg") { Text(s.fieldMessage) }
                    TextArea {
                        classes("input")
                        id("ct-msg")
                        value(message)
                        attr("rows", "8")
                        attr("placeholder", s.fieldMessagePlaceholder)
                        onInput { message = it.value }
                    }
                }

                Div(attrs = { classes("ct-send") }) {
                    Btn("btn-primary", "btn-lg", enabled = canSend, onClick = {
                        openMailClient(name = name, from = email, body = message)
                    }) {
                        Icons.Send()
                        Text(s.contactSend)
                    }
                    Span(attrs = { classes("ct-note") }) { Text(s.contactMailNote) }
                }
            }

            Aside(attrs = { classes("ct-aside") }) {
                Div(attrs = { classes("ct-cell") }) {
                    Icons.Mail()
                    Div {
                        Div(attrs = { classes("ct-k") }) { Text(s.contactLabelEmail) }
                        ExtLink(Contact.MAILTO, "ct-v") { Text(Contact.EMAIL) }
                    }
                }
                Div(attrs = { classes("ct-cell") }) {
                    Icons.MapPin()
                    Div {
                        Div(attrs = { classes("ct-k") }) { Text(s.contactLabelLocation) }
                        ExtLink(Contact.MAP, "ct-v") { Text(s.contactLocationValue) }
                    }
                }
                Div(attrs = { classes("ct-cell"); attr("style", "display:block") }) {
                    Div(attrs = { classes("ct-k") }) { Text(s.contactLabelAvailability) }
                    Div(attrs = { classes("ct-avail") }) {
                        Span { I(); Text(s.availFullTime) }
                        Span { I(); Text(s.availContract) }
                        Span(attrs = { classes("off") }) { I(); Text(s.availRelocation) }
                    }
                }
                Div(attrs = { classes("ct-social") }) {
                    ExtLink(Contact.GITHUB, ariaLabel = s.linkGithub) { Icons.Github() }
                    ExtLink(Contact.LINKEDIN, ariaLabel = s.linkLinkedin) { Icons.LinkedIn() }
                    ExtLink(Contact.MEDIUM, ariaLabel = s.linkMedium) { Icons.Medium() }
                }
            }
        }
    }
}

/**
 * Hands the draft to the reader's mail client, addressed to the site owner —
 * the sender's own address goes in the body so a reply has somewhere to go.
 */
private fun openMailClient(name: String, from: String, body: String) {
    val encode: (String) -> String = { js("encodeURIComponent")(it) as String }
    val subject = encode("Portfolio enquiry — $name")
    val text = encode("$body\n\n—\n$name\n$from")
    runCatching { window.location.href = "${Contact.MAILTO}?subject=$subject&body=$text" }
}
