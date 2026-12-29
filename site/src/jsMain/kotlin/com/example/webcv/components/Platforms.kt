package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import com.example.webcv.data.Note
import com.example.webcv.data.OPEN_NOTE_TEXT
import com.example.webcv.data.Platform
import com.example.webcv.data.Section
import com.example.webcv.data.demoNotes
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Em
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Pre
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Platforms(platform: Platform, onPick: (Platform) -> Unit) {
    Section({ id(Section.Platforms.id); classes("platforms", "section", "wrap") }) {
        Div({ classes("platforms-copy") }) {
            H2 { Text("Write it once, ship it four times") }
            P { Text("Domain logic, data and UI state live in commonMain. Each target adds only what the platform needs. Pick a target: the networking code and the notes screen change with it.") }
            Div({ classes("switch"); attr("role", "group"); attr("aria-label", "Target platform") }) {
                Platform.entries.forEach {
                    Btn(pressed = it == platform, onClick = { onPick(it) }) { Text(it.label) }
                }
            }
            Code(platform)
            P({ classes("why"); attr("aria-live", "polite") }) { Text(platform.why) }
        }
        // A picture of an app, not one to operate: screen readers get the text beside it.
        Div({ classes("stage"); attr("aria-hidden", "true") }) {
            key(platform) {
                when (platform) {
                    Platform.Android -> AndroidPhone()
                    Platform.Ios -> IPhone()
                    Platform.Desktop -> DesktopWindow()
                    Platform.Web -> BrowserWindow()
                }
            }
        }
    }
}

@Composable
private fun Code(platform: Platform) {
    Div({ classes("code") }) {
        Div({ classes("code-tabs") }) {
            Span { Text("HttpEngine.kt") }
            Span({ classes("on") }) { Text(platform.file) }
        }
        Pre({ attr("tabindex", "0"); attr("aria-label", "Shared networking code") }) {
            Token("c", "// shared/src/commonMain\n")
            Token("k", "expect fun")
            Text(" httpEngine(): HttpClientEngine\n\n")
            Token("k", "val")
            Text(" client = HttpClient(httpEngine()) {\n    install(ContentNegotiation) { json() }\n    install(Auth) { bearer { refreshTokens { refresh() } } }\n}\n\n")
            Token("c", "// shared/src/${platform.sourceSet}\n")
            Token("k", "actual fun")
            Text(" httpEngine() = ")
            Token("v", platform.engine)
            Text(".create()")
        }
    }
}

@Composable
private fun Token(kind: String, text: String) = Span({ classes(kind) }) { Text(text) }

@Composable
internal fun StatusBar() = Div({ classes("status") }) {
    Span { Text("18:24") }
    Span({ classes("cam") })
    Span({ classes("sig") }) {
        Icons.Signal()
        Icons.Battery()
    }
}

@Composable
private fun AndroidPhone() = Div({ classes("device", "phone") }) {
    Div({ classes("screen") }) {
        StatusBar()
        Div({ classes("a-bar") }) {
            Text("NoteMark")
            Span { Text("MS") }
        }
        Div({ classes("a-list") }) {
            demoNotes.take(4).forEach { NoteCard(it, "a-note") }
        }
        Div({ classes("a-new") }) { Icons.Plus() }
        Div({ classes("homebar") })
    }
}

@Composable
private fun NoteCard(note: Note, style: String) = Div({ classes(style) }) {
    Small { Text(note.date) }
    B { Text(note.title) }
    Span { Text(note.preview) }
}

@Composable
private fun IPhone() = Div({ classes("device", "phone", "ios") }) {
    Div({ classes("screen") }) {
        StatusBar()
        Div({ classes("i-head") }) {
            B { Text("Notes") }
            Span {
                Icons.Search()
                Text("Search")
            }
        }
        Div({ classes("i-list") }) {
            demoNotes.take(4).forEach { note ->
                Div({ classes("i-row") }) {
                    B { Text(note.title) }
                    Span {
                        Em { Text(note.date) }
                        Text("  ${note.preview}")
                    }
                }
            }
        }
        Div({ classes("i-foot") }) {
            Span { Text("${demoNotes.size} Notes") }
            Icons.Compose()
        }
        Div({ classes("homebar") })
    }
}

@Composable
private fun DesktopWindow() = Div({ classes("device", "window") }) {
    Div({ classes("w-title") }) {
        B {
            Img(image("notemark.png"), "")
            Text("NoteMark")
        }
        listOf("–", "□", "✕").forEach { I { Text(it) } }
    }
    Div({ classes("w-body") }) {
        Div({ classes("w-side") }) {
            Div({ classes("w-search") }) { Text("Search notes") }
            demoNotes.forEachIndexed { index, note ->
                Div({ classes("w-row", if (index == 0) "on" else "off") }) {
                    B { Text(note.title) }
                    Text(note.date)
                }
            }
        }
        Div({ classes("w-note") }) {
            Small { Text("${demoNotes.first().date} · Saved locally, sync pending") }
            B { Text(demoNotes.first().title) }
            Text(OPEN_NOTE_TEXT)
        }
    }
}

@Composable
private fun BrowserWindow() = Div({ classes("device", "window", "web") }) {
    Div({ classes("b-tabs") }) {
        Span({ classes("b-dots") }) { repeat(3) { I() } }
        Span({ classes("b-tab") }) {
            Img(image("notemark.png"), "")
            Text("NoteMark")
        }
    }
    Div({ classes("b-url") }) {
        Text("← → ↻")
        Mono("localhost:8080/notes")
    }
    Div({ classes("b-app") }) {
        B { Text("NoteMark") }
        Span {
            Tag("strong") { Text("Notes") }
            Text("Settings")
        }
    }
    Div({ classes("b-grid") }) { demoNotes.forEach { NoteCard(it, "b-note") } }
}
