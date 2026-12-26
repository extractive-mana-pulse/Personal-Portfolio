package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.data.DEFAULT_TOOL
import com.example.webcv.data.Tool
import com.example.webcv.data.Usage
import com.example.webcv.data.toolGroups
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Tools(onAsk: () -> Unit, onUsage: (Usage) -> Unit) {
    var selected by remember { mutableStateOf<String?>(DEFAULT_TOOL) }

    Div({ classes("tools") }) {
        Div({ classes("section-head") }) {
            H3({ classes("sub") }) { Text("Tools I use") }
            Span({ classes("hint") }) {
                Span({ classes("pulse") })
                Text("Tap a tool to see where I used it.")
            }
        }
        Div({ classes("tool-grid") }) {
            toolGroups.forEach { group ->
                Div({ classes("tool-group") }) {
                    Div({ classes("tool-title") }) {
                        Text(group.title)
                        Mono(group.tools.size.toString().padStart(2, '0'))
                    }
                    Div({ classes("chips") }) {
                        group.tools.forEach { tool ->
                            val on = tool.name == selected
                            Btn("tchip", pressed = on, onClick = { selected = if (on) null else tool.name }) {
                                ToolLogo(tool)
                                Text(tool.name)
                                if (tool.usedIn.isNotEmpty()) Mono("×${tool.usedIn.size}")
                            }
                        }
                    }
                    group.tools.firstOrNull { it.name == selected }?.let { tool ->
                        // Keyed so the entrance replays when the selection moves within a group.
                        key(tool.name) { ToolDetail(tool, onClose = { selected = null }, onAsk, onUsage) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolLogo(tool: Tool) {
    if (tool.logo != null) LogoTile(tool.logo) else Span({ classes("tile", "blank") })
}

@Composable
private fun ToolDetail(tool: Tool, onClose: () -> Unit, onAsk: () -> Unit, onUsage: (Usage) -> Unit) {
    Div({ classes("tool-detail") }) {
        Div {
            ToolLogo(tool)
            Span { Text(tool.name) }
            Btn("icon-btn", label = "Close details", onClick = onClose) { Icons.Close(12) }
        }
        P { Text(tool.note ?: "I can walk you through how I’ve used ${tool.name}.") }
        if (tool.usedIn.isNotEmpty()) {
            Div({ classes("chips") }) {
                tool.usedIn.forEach { usage ->
                    if (usage.href != null) {
                        ExternalLink(usage.href, "used", "lift") {
                            LogoTile(usage.logo)
                            Text(usage.label)
                        }
                    } else {
                        SectionLink(usage.section, "used", "lift", onNavigate = { onUsage(usage) }) {
                            LogoTile(usage.logo)
                            Text(usage.label)
                        }
                    }
                }
            }
        }
        if (tool.note == null) {
            Btn("ask", onClick = onAsk) { Text("Ask me how I used ${tool.name}") }
        }
    }
}
