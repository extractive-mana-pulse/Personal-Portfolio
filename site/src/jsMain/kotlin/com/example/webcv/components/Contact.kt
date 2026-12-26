package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.data.Logo
import com.example.webcv.data.Section
import com.example.webcv.data.Site
import com.example.webcv.ui.Icons
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Footer
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Label
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Ol
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextArea

@Composable
fun Contact(onContact: () -> Unit) {
    Section({ id(Section.Contact.id); classes("contact", "section", "wrap") }) {
        Div({ classes("contact-in") }) {
            Div({ classes("contact-copy") }) {
                Span({ classes("open-to") }) {
                    Span({ classes("pulse", "green") })
                    Text("Open to collaborations")
                }
                H2 { Text("Have an app that needs to run everywhere? Let's talk.") }
                P { Text("Every feature your team writes twice, once for Android and once for iOS, is time you don't get back. Tell me what you're building and I'll tell you how much of it can be shared.") }
                Ol({ classes("steps") }) {
                    listOf(
                        "You send a short note about the project.",
                        "I reply by email with questions or a first plan.",
                        "We pick a time to talk it through.",
                    ).forEachIndexed { index, step ->
                        Li {
                            Mono("0${index + 1}")
                            Text(step)
                        }
                    }
                }
            }
            Div({ classes("row") }) {
                Btn("social", "lift", onClick = onContact) {
                    Span({ classes("tile") }) { Icons.Gmail() }
                    Text("Email")
                }
                Social("GitHub", Site.GITHUB, "github.svg")
                Social("LinkedIn", Site.LINKEDIN, "linkedin.svg")
                Social("Medium", Site.MEDIUM, "medium.svg")
                // There is no PDF to link to: the print stylesheet turns the page into one.
                Btn("social", "plain", "lift", onClick = { window.print() }) { Text("Download CV") }
            }
        }
        Footer({ classes("footer") }) {
            Span { Text("© 2026 ${Site.NAME}, Tashkent") }
            Span { Text("Made with Kobweb") }
        }
    }
}

@Composable
private fun Social(label: String, href: String, icon: String) = ExternalLink(href, "social", "lift") {
    LogoTile(Logo(icon, inset = true))
    Text(label)
}

private enum class Start(val label: String, val summary: String) {
    Asap("As soon as possible", "Starting as soon as possible"),
    Month("In the next month", "Starting in the next month"),
    Exploring("Just exploring", "Just exploring for now"),
}

private const val MIN_MESSAGE = 20
private const val TEMPLATE =
    "Hi Mukhammadamin, I am working on [project]. It needs to run on [platforms], and I could use help with [problem]."
private val EMAIL_PATTERN = Regex("""^[^\s@]+@[^\s@]+\.[^\s@]+$""")

/**
 * The site has no server, so the form composes an email and hands it to the
 * visitor's mail app. The copy says so: nothing is sent until they press send there.
 */
@Composable
fun ContactSheet(onClose: () -> Unit) {
    var start by remember { mutableStateOf(Start.Month) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var opened by remember { mutableStateOf(false) }
    var copied by remember { mutableStateOf(false) }

    Modal("sheet", "Write to me", onClose) {
        Div({ classes("s-head") }) {
            Img(image("portrait.jpg"), "")
            Div {
                Text(if (opened) "One last step" else "Write to me")
                Small { Text("Opens a ready-to-send email. Takes about a minute.") }
            }
            Btn("icon-btn", "big", label = "Close", onClick = onClose) { Icons.Close(16) }
        }

        if (opened) {
            Div({ classes("s-done"); attr("role", "status") }) {
                Span({ classes("check") }) { Icons.Check() }
                B { Text("Thanks, ${name.trim().substringBefore(' ')}.") }
                P { Text("Your email is written and waiting in your mail app. Press send there and I will reply to ${email.trim()}.") }
                P { Text("Nothing opened? Copy my address below and write to me directly.") }
                Btn("btn", onClick = { opened = false }) { Text("Back to the form") }
            }
        } else {
            val emailOk = EMAIL_PATTERN.matches(email.trim())
            val length = message.trim().length
            val done = 1 + listOf(name.isNotBlank(), emailOk, length >= MIN_MESSAGE).count { it }
            val left = 4 - done

            Div({ classes("s-form") }) {
                Div {
                    Div({ classes("s-prog") }) {
                        Span { Text(if (left == 0) "All set" else if (left == 1) "1 step left" else "$left steps left") }
                        Mono("${done * 25}%")
                    }
                    Div({
                        classes("bar")
                        attr("role", "progressbar")
                        attr("aria-label", "Request progress")
                        attr("aria-valuemin", "0")
                        attr("aria-valuemax", "4")
                        attr("aria-valuenow", "$done")
                    }) { I({ attr("style", "width:${done * 25}%") }) }
                }
                Div({ attr("role", "group"); attr("aria-label", "When do you want to start?") }) {
                    Span({ classes("q") }) { Text("When do you want to start?") }
                    Div({ classes("chips") }) {
                        Start.entries.forEach {
                            Btn("chip", pressed = it == start, onClick = { start = it }) { Text(it.label) }
                        }
                    }
                }
                Div({ classes("fields") }) {
                    Label(attrs = { classes("field") }) {
                        Text("Your name")
                        Input(InputType.Text) {
                            classes("fld")
                            attr("autocomplete", "name")
                            attr("placeholder", "Jane Doe")
                            value(name)
                            onInput { name = it.value }
                        }
                    }
                    Label(attrs = { classes("field") }) {
                        Text("Email for my reply")
                        Input(InputType.Email) {
                            classes("fld")
                            attr("autocomplete", "email")
                            attr("placeholder", "you@company.com")
                            if (email.isNotBlank() && !emailOk) attr("aria-invalid", "true")
                            value(email)
                            onInput { email = it.value }
                        }
                    }
                }
                Div {
                    Label(attrs = { classes("field") }) {
                        Text("Tell me a bit more")
                        TextArea {
                            classes("fld")
                            attr("rows", "4")
                            attr("placeholder", "What are you building, and where should it run?")
                            value(message)
                            onInput { message = it.value }
                        }
                    }
                    Div({ classes("s-count") }) {
                        Span { Text(if (length >= MIN_MESSAGE) "$length characters" else "${MIN_MESSAGE - length} more characters, please") }
                        if (length == 0) Btn("chip", "dashed", onClick = { message = TEMPLATE }) { Text("Start from a template") }
                    }
                }
                Div({ classes("s-sum") }) {
                    Mono("YOUR REQUEST")
                    Span { Text(start.summary + (if (name.isNotBlank()) ", from ${name.trim()}" else "") + ".") }
                }
                Div({ classes("s-send") }) {
                    Span {
                        Text(
                            when {
                                left == 0 -> "Ready to go."
                                email.isNotBlank() && !emailOk -> "That email looks incomplete."
                                else -> "Name, email and a short note are all I need."
                            }
                        )
                    }
                    Btn("btn", "primary", enabled = left == 0, onClick = {
                        openMailApp(name.trim(), email.trim(), start, message.trim())
                        opened = true
                    }) { Text("Open in my email app") }
                }
            }
        }

        Div({ classes("s-foot") }) {
            Span {
                Text("Prefer email? ")
                A(Site.MAILTO) { Text(Site.EMAIL) }
            }
            Btn(onClick = {
                val clipboard = window.navigator.asDynamic().clipboard
                // Undefined outside a secure context; the address is still there to select.
                if (clipboard != null) clipboard.writeText(Site.EMAIL).then({ _: dynamic -> copied = true }, { _: dynamic -> })
            }) { Text(if (copied) "Copied" else "Copy address") }
        }
    }
}

private external fun encodeURIComponent(value: String): String

private fun openMailApp(name: String, email: String, start: Start, message: String) {
    val subject = encodeURIComponent("Project enquiry from $name")
    val body = encodeURIComponent("$message\n\n${start.summary}.\n\n$name\n$email")
    window.location.href = "${Site.MAILTO}?subject=$subject&body=$body"
}
