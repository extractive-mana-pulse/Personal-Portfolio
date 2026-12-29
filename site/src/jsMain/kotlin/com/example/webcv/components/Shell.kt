package com.example.webcv.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Main

/** What every page shares: the navigation bar, the document viewer and the contact sheet. */
@Composable
fun Shell(content: @Composable (onOpen: (Document) -> Unit, onContact: () -> Unit) -> Unit) {
    var viewing by remember { mutableStateOf<Document?>(null) }
    var writing by remember { mutableStateOf(false) }

    Div({ classes("pf") }) {
        Div({ if (viewing != null || writing) attr("inert", "") }) {
            NavBar()
            Main { content({ viewing = it }, { writing = true }) }
        }
        viewing?.let { DocumentViewer(it, onShow = { next -> viewing = next }, onClose = { viewing = null }) }
        if (writing) ContactSheet(onClose = { writing = false })
    }
}
