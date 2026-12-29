package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.components.StatusBar
import com.example.webcv.data.Demo
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

/** The snackbar of a demo app: one message at a time, gone after a moment. */
class Toaster {
    var message by mutableStateOf<String?>(null)
        private set
    private var timer = 0

    fun show(text: String) {
        message = text
        window.clearTimeout(timer)
        timer = window.setTimeout({ message = null }, 1800)
    }
}

/** A small working imitation of the project's app, in a phone. Restart rebuilds it from scratch. */
@Composable
fun DemoPhone(demo: Demo, title: String, note: String) {
    var run by remember { mutableStateOf(0) }

    Div({ classes("demo-head") }) {
        Span {
            Span({ classes("pulse", "green") })
            Text("Try it here")
        }
        Btn("restart", onClick = { run++ }) { Text("Restart") }
    }
    key(run) {
        val toaster = remember { Toaster() }
        Div({ classes("phone", "demo"); attr("role", "group"); attr("aria-label", "Interactive demo of $title") }) {
            Div({ classes("screen", demo.name.lowercase()) }) {
                Div({ attr("aria-hidden", "true") }) { StatusBar() }
                when (demo) {
                    Demo.QrCraft -> QrCraftDemo(toaster)
                    Demo.RichText -> RichTextDemo()
                    Demo.ChatThread -> ChatThreadDemo()
                    Demo.LazyPizza -> LazyPizzaDemo(toaster)
                    Demo.AllInOne -> AllInOneDemo(toaster)
                }
                Div({ classes("toasts"); attr("role", "status") }) {
                    toaster.message?.let { Span({ classes("toast") }) { Text(it) } }
                }
                Div({ classes("homebar") })
            }
        }
    }
    P({ classes("demo-note") }) { Text(note) }
}

@Composable
internal fun DemoField(text: String, hint: String, label: String = hint, onEnter: () -> Unit = {}, onChange: (String) -> Unit) {
    Input(InputType.Text) {
        classes("d-field")
        attr("placeholder", hint)
        attr("aria-label", label)
        value(text)
        onInput { onChange(it.value) }
        onKeyDown { if (it.key == "Enter") onEnter() }
    }
}

@Composable
internal fun BackButton(onClick: () -> Unit) = Btn("d-back", label = "Back", onClick = onClick) { Text("←") }
