package com.example.webcv.pages.projects

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import com.example.webcv.components.ProjectDetail
import com.example.webcv.components.Shell
import com.example.webcv.data.Site
import com.example.webcv.data.projectPages
import com.example.webcv.pages.NotFoundContent
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.rememberPageContext
import kotlinx.browser.document

@Page("{project}")
@Composable
fun ProjectRoute() {
    val slug = rememberPageContext().route.params["project"]
    val project = projectPages.firstOrNull { it.slug == slug } ?: return NotFoundContent()

    LaunchedEffect(project) { document.title = "${project.title} · ${Site.NAME}" }

    // Keyed so that nothing, a half-filled pizza cart included, carries over to the next project.
    key(project) {
        Shell { onOpen, onContact -> ProjectDetail(project, onOpen, onContact) }
    }
}
