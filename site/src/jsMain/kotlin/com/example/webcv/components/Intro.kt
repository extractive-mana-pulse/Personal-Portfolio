package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.data.Platform
import com.example.webcv.data.Section
import com.example.webcv.data.Site
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Header
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Hero(platform: Platform, onPick: (Platform) -> Unit, onContact: () -> Unit) {
    Header({ id("top"); classes("hero", "wrap") }) {
        Div({ classes("hero-copy") }) {
            // On paper the page is a résumé, so it needs a name and address at the top.
            P({ classes("print-only") }) { Text("${Site.NAME} · ${Site.EMAIL} · ${Site.LINKEDIN} · ${Site.GITHUB}") }
            P({ classes("kicker") }) {
                Span({ classes("pulse") })
                Text("Kotlin Multiplatform developer · Tashkent")
            }
            H1 { Text("I build apps that run on Android, iOS, desktop and the web from one Kotlin codebase.") }
            P({ classes("hero-lede") }) {
                Text("Production apps, code reviews and architecture work, and two university courses where I teach students to build the same way.")
            }
            Div({ classes("row") }) {
                SectionLink(Section.Projects, "btn", "primary") { Text("See my projects") }
                Btn("btn", onClick = onContact) { Text("Start a conversation") }
            }
        }
        Div({ classes("hero-side") }) {
            Div({ classes("orbit"); attr("role", "group"); attr("aria-label", "Pick a target platform") }) {
                Div({ classes("ring") })
                listOf("a", "b", "c").forEach { Div({ classes("wave", it) }) }
                Platform.entries.forEach {
                    Div({ classes("spoke", it.id, if (it == platform) "on" else "off") }) { I() }
                }
                Div({ classes("core") }) {
                    Mono("commonMain")
                    Span { Text("shared Kotlin") }
                }
                Platform.entries.forEach {
                    Btn("target", it.id, pressed = it == platform, onClick = { onPick(it) }) { Text(it.sourceSet) }
                }
            }
            P { Text("Pick a target. The demo further down follows it.") }
        }
    }
}

@Composable
fun Numbers() {
    Div({ classes("wrap") }) {
        Div({ classes("stats") }) {
            Stat("50,000+", "users at peak load after re-architecting a health-monitoring app")
            Stat("Up to 60%", "faster from targeted refactoring and modularization")
            Stat("180+", "countries covered by the eSIM marketplace I built full-stack")
        }
    }
}

@Composable
private fun Stat(value: String, label: String) = Div({ classes("stat") }) {
    B { Text(value) }
    Text(label)
}

@Composable
fun About() {
    Section({ id(Section.About.id); classes("about", "wrap") }) {
        Div({ classes("portrait") }) {
            Img(image("portrait.jpg"), "Portrait of ${Site.NAME} in a dark suit and blue tie")
            Span { Text("Tashkent, UZ") }
        }
        Div({ classes("about-copy") }) {
            H2 { Text("About me") }
            P({ classes("lead") }) {
                Text("Senior cross-platform engineer specializing in Kotlin Multiplatform (KMP). I build scalable, high-quality mobile apps with modern architecture, ship them to production, review code, and teach real-world development at two universities in Tashkent. I want to bring new ideas to mobile engineering and use them on problems that matter.")
            }
            P { Text("I care about the parts users never see: offline-first data, clean module boundaries and code that a team can keep changing for years.") }
            Tag("dl") {
                Fact("Teaching", "TTPU and Millat Umidi University")
                Fact("Education", "BSc and MSc, Turin Polytechnic University in Tashkent")
                Fact("Focus", "Kotlin Multiplatform, Jetpack Compose, clean architecture")
            }
        }
    }
}

@Composable
fun Fact(term: String, value: String) {
    Tag("dt") { Text(term) }
    Tag("dd") { Text(value) }
}
