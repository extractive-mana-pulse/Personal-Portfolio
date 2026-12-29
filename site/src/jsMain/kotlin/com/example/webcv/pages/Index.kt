package com.example.webcv.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.About
import com.example.webcv.components.Contact
import com.example.webcv.components.Experience
import com.example.webcv.components.Hero
import com.example.webcv.components.Numbers
import com.example.webcv.components.Platforms
import com.example.webcv.components.Projects
import com.example.webcv.components.Shell
import com.example.webcv.data.Platform
import com.example.webcv.data.Site
import com.varabyte.kobweb.core.Page
import kotlinx.browser.document
import kotlinx.browser.window

@Page
@Composable
fun HomePage() {
    // The hero and the demo share one target; the tools list can jump to a case study.
    var platform by remember { mutableStateOf(Platform.Android) }
    var caseStudy by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        document.title = Site.TITLE
        // The browser looked for the fragment before the page was composed, so look again.
        // Two frames later, because the router resets the scroll position after composing.
        window.requestAnimationFrame {
            window.requestAnimationFrame {
                val target = document.getElementById(window.location.hash.removePrefix("#"))
                target?.asDynamic()?.scrollIntoView(js("({ behavior: 'instant' })"))
            }
        }
    }

    Shell { onOpen, onContact ->
        Hero(platform, { platform = it }, onContact)
        Numbers()
        About()
        Projects(caseStudy) { caseStudy = it }
        Platforms(platform) { platform = it }
        Experience(
            onOpen = onOpen,
            onAsk = onContact,
            onUsage = { usage -> usage.caseStudy?.let { caseStudy = it } },
        )
        Contact(onContact)
    }
}
