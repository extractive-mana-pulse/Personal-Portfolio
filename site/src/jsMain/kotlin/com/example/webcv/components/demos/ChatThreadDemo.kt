package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.I
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private data class ChatMessage(val author: String, val initials: String, val color: String, val time: String, val text: String)

private val opening =
    ChatMessage("Aziz", "AK", "#E8DEF8", "10:02", "Crash on the notes screen after the last build. Anyone seeing it?")

private val firstReplies = listOf(
    ChatMessage("Dilnoza", "DL", "#FFD8E4", "10:05", "Same here. Only on Android 14 so far."),
    ChatMessage("Mukhammadamin", "MS", "#C8E6C9", "10:09", "Found it: the list keys weren’t stable after the Room migration. Fix is up for review."),
    ChatMessage("Aziz", "AK", "#E8DEF8", "10:12", "Approved. Shipping it in 2.4.1."),
)

@Composable
internal fun ChatThreadDemo() {
    var open by remember { mutableStateOf(false) }
    var replies by remember { mutableStateOf(firstReplies) }
    var draft by remember { mutableStateOf("") }
    val send = {
        if (draft.isNotBlank()) {
            replies = replies + ChatMessage("You", "YO", "#D0BCFF", "now", draft.trim())
            draft = ""
            open = true
        }
    }

    Div({ classes("d-app") }) {
        Div({ classes("c-head") }) {
            Span { Text("#") }
            Div {
                B { Text("android-team") }
                Small { Text("Thread · release 2.4") }
            }
        }
        Div({ classes("c-list") }) {
            Message(opening)
            Div({ classes("c-thread") }) {
                Button({
                    classes("c-fold")
                    attr("type", "button")
                    attr("aria-expanded", open.toString())
                    onClick { open = !open }
                }) {
                    firstReplies.take(2).forEach { Avatar(it) }
                    Text(if (open) "Hide replies" else "${replies.size} replies")
                    I { Text("▾") }
                }
                if (open) replies.forEach { Message(it) }
            }
        }
        Div({ classes("c-send") }) {
            DemoField(draft, "Reply in thread", onEnter = send) { draft = it }
            Btn(label = "Send", onClick = send) { Icons.Send() }
        }
    }
}

@Composable
private fun Avatar(message: ChatMessage) =
    Span({ classes("c-avatar"); attr("aria-hidden", "true"); attr("style", "background:${message.color}") }) { Text(message.initials) }

@Composable
private fun Message(message: ChatMessage) = Div({ classes("c-msg", if (message.author == "You") "mine" else "theirs") }) {
    Avatar(message)
    Div {
        B {
            Text("${message.author} ")
            Small { Text(message.time) }
        }
        P { Text(message.text) }
    }
}
