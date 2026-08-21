package com.example.webcv.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Kicker
import com.example.webcv.components.NavItem
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ProjectCard
import com.example.webcv.components.ScrollToTop
import com.example.webcv.data.Routes
import com.example.webcv.data.WorkFilter
import com.example.webcv.data.projects
import com.example.webcv.data.projectsFor
import com.example.webcv.i18n.strings
import com.varabyte.kobweb.core.Page
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Page
@Composable
fun WorkPage() {
    val s = strings
    var filter by remember { mutableStateOf(WorkFilter.All) }
    val shown = projectsFor(filter)
    ScrollToTop(Routes.WORK)

    PageScaffold(active = NavItem.Work, title = "${s.workTitle} — ${s.brandFull}") {
        Div(attrs = { classes("page-head") }) {
            Div {
                Kicker(s.workKicker(projects.size))
                H1 { Text(s.workTitle) }
                P(attrs = { classes("page-lede") }) { Text(s.workLede) }
            }
            Div(attrs = {
                classes("filter")
                attr("role", "group")
                attr("aria-label", s.workTitle)
            }) {
                Div(attrs = { classes("seg") }) {
                    WorkFilter.entries.forEach { option ->
                        val selected = option == filter
                        Button(attrs = {
                            classes("seg-opt")
                            attr("type", "button")
                            attr("aria-pressed", selected.toString())
                            onClick { filter = option }
                        }) {
                            // The four options only fit at 390 if two of them abbreviate.
                            Span(attrs = { classes("opt-long") }) { Text(option.label(s)) }
                            Span(attrs = { classes("opt-short") }) { Text(option.shortLabel(s)) }
                        }
                    }
                }
            }
        }

        Section(attrs = { classes("sec", "sec-tight") }) {
            if (shown.isEmpty()) {
                P(attrs = { classes("text-muted") }) { Text(s.workEmpty) }
            } else {
                Div(attrs = { classes("grid-work") }) {
                    shown.forEach { ProjectCard(it) }
                }
            }
        }
    }
}
