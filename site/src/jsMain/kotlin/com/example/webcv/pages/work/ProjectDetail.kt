package com.example.webcv.pages.work

import androidx.compose.runtime.Composable
import com.example.webcv.components.AppLink
import com.example.webcv.components.Corners
import com.example.webcv.components.ExtLink
import com.example.webcv.components.Kicker
import com.example.webcv.components.NavItem
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ScrollToTop
import com.example.webcv.components.TagChip
import com.example.webcv.components.sitePath
import com.example.webcv.data.ImageFit
import com.example.webcv.data.Project
import com.example.webcv.data.Routes
import com.example.webcv.data.neighbours
import com.example.webcv.data.projectBySlug
import com.example.webcv.i18n.strings
import com.example.webcv.pages.NotFoundContent
import com.example.webcv.ui.Icons
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.rememberPageContext
import org.jetbrains.compose.web.dom.Aside
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Table
import org.jetbrains.compose.web.dom.Tbody
import org.jetbrains.compose.web.dom.Td
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Tr
import org.jetbrains.compose.web.dom.Ul

@Page("{slug}")
@Composable
fun ProjectDetailPage() {
    val ctx = rememberPageContext()
    val slug = ctx.route.params["slug"]
    val project = projectBySlug(slug)
    ScrollToTop(slug)

    if (project == null) {
        NotFoundContent()
        return
    }
    ProjectDetail(project)
}

@Composable
private fun ProjectDetail(project: Project) {
    val s = strings
    val (previous, next) = project.neighbours()

    PageScaffold(active = NavItem.Work, title = "${project.title} — ${s.brandFull}") {
        Div(attrs = { classes("crumb") }) {
            AppLink(Routes.WORK) { Text(s.navWork) }
            Span { Text("/") }
            Span { Text(project.title) }
        }

        Div(attrs = { classes("pd-head") }) {
            Div {
                Kicker(project.kicker(s))
                H1 { Text(project.title) }
            }
            Div(attrs = { classes("pd-actions") }) {
                ExtLink(project.sourceUrl, "btn", "btn-secondary", "btn-lg") {
                    Icons.Github(16)
                    Text(s.projectSource)
                }
                project.liveUrl?.let { live ->
                    ExtLink(live, "btn", "btn-primary", "btn-lg") { Text(s.projectLiveBuild) }
                }
            }
        }

        Div(attrs = { classes("px") }) {
            Div(attrs = {
                classes("blueprint", "duotone", "pd-hero")
                if (project.imageFit == ImageFit.Contain) classes("contain")
            }) {
                Corners()
                Img(src = sitePath(project.image), alt = project.title)
            }
        }

        Div(attrs = { classes("pd-body") }) {
            Div {
                H2 { Text(s.projectWhatItIs) }
                P { Text(project.aboutOne(s)) }
                P { Text(project.aboutTwo(s)) }

                H2(attrs = { attr("style", "margin-top:36px") }) { Text(s.projectNotes) }
                Ul(attrs = { classes("pd-notes") }) {
                    project.notes(s).forEach { note -> Li { Text(note) } }
                }
            }

            Aside(attrs = { classes("blueprint", "pd-spec") }) {
                Corners()
                H3 { Text(s.projectSpecification) }
                Table(attrs = { classes("table") }) {
                    Tbody {
                        project.spec(s).forEach { row ->
                            Tr {
                                Td(attrs = { classes("k") }) { Text(row.label) }
                                Td(attrs = { if (row.label == s.specYear) classes("tnum") }) {
                                    if (row.asTag) TagChip(row.value, "tag-accent") else Text(row.value)
                                }
                            }
                        }
                    }
                }
            }
        }

        Div(attrs = { classes("pd-nav") }) {
            if (previous != null) {
                AppLink(previous.route, "prev") {
                    Div(attrs = { classes("pd-nav-k") }) { Text(s.previous) }
                    Div(attrs = { classes("pd-nav-t") }) { Text(previous.title) }
                }
            } else {
                // Holds the first column so a lone "Next" still sits on the right.
                Div(attrs = { classes("prev") })
            }
            if (next != null) {
                AppLink(next.route, "next") {
                    Div(attrs = { classes("pd-nav-k") }) { Text(s.next) }
                    Div(attrs = { classes("pd-nav-t") }) { Text(next.title) }
                }
            }
        }
    }
}
