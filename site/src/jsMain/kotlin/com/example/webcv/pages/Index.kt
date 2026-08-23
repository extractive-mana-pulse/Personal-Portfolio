package com.example.webcv.pages

import androidx.compose.runtime.Composable
import com.example.webcv.components.AppLink
import com.example.webcv.components.Corners
import com.example.webcv.components.Kicker
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ProjectCard
import com.example.webcv.components.ScrollToTop
import com.example.webcv.components.sitePath
import com.example.webcv.data.Routes
import com.example.webcv.data.featuredProjects
import com.example.webcv.data.projects
import com.example.webcv.i18n.strings
import com.example.webcv.ui.Icons
import com.varabyte.kobweb.core.Page
import org.jetbrains.compose.web.dom.Br
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Page
@Composable
fun HomePage() {
    val s = strings
    ScrollToTop(Routes.HOME)

    PageScaffold(active = null, title = "${s.brandFull} — ${s.homeKicker}") {
        Section(attrs = { classes("hero") }) {
            Div {
                Kicker(s.homeKicker)
                H1 {
                    // The design breaks the name across two lines at full width.
                    Text(s.brandFull.substringBeforeLast(' '))
                    Br()
                    Text(s.brandFull.substringAfterLast(' '))
                }
                P(attrs = { classes("hero-lede") }) { Text(s.homeLede) }
                Div(attrs = { classes("hero-cta") }) {
                    AppLink(Routes.WORK, "btn", "btn-primary", "btn-lg") { Text(s.homeViewWork) }
                    AppLink(Routes.RESUME, "btn", "btn-secondary", "btn-lg") { Text(s.homeViewResume) }
                }
            }
            Div(attrs = { classes("blueprint", "duotone", "hero-portrait") }) {
                Corners()
                Img(src = sitePath("/icons/resume_picture.jpg"), alt = s.brandFull, attrs = {
                    attr("style", "width:100%;height:100%;object-fit:cover")
                })
            }
        }

        Div(attrs = { classes("stats") }) {
            Stat(s.statExperience, s.statExperienceValue, tabular = true)
            Stat(s.statStack, s.statStackValue)
            Stat(s.statBasedIn, s.statBasedInValue)
            Stat(s.statStatus, s.statStatusValue, accent = true)
        }

        Div(attrs = { classes("bullets") }) {
            Bullet({ Icons.Monitor() }) { Text(s.bulletBuilding) }
            Bullet({ Icons.Handshake() }) { Text(s.bulletCollaborate) }
            Bullet({ Icons.Message() }) {
                Text(s.bulletQuestionsPrefix)
                AppLink(Routes.CONTACT) { Text(s.bulletQuestionsLink) }
                Text(".")
            }
        }

        Section(attrs = { classes("sec") }) {
            Div(attrs = { classes("sec-head") }) {
                H2 { Text(s.selectedWork) }
                AppLink(Routes.WORK, attrs = {
                    attr("style", "font-size:14px;display:inline-flex;align-items:center;gap:6px")
                }) {
                    Text(s.allProjects(projects.size))
                    Icons.ArrowUpRight()
                }
            }
            Div(attrs = { classes("grid-work") }) {
                featuredProjects.forEach { ProjectCard(it, showMeta = false, maxTags = 2) }
            }
        }
    }
}

@Composable
private fun Stat(label: String, value: String, tabular: Boolean = false, accent: Boolean = false) {
    Div(attrs = { classes("stat") }) {
        Div(attrs = { classes("stat-k") }) { Text(label) }
        Div(attrs = {
            classes("stat-v")
            if (tabular) classes("tnum")
            if (accent) attr("style", "color:var(--color-accent-700)")
        }) { Text(value) }
    }
}

@Composable
private fun Bullet(icon: @Composable () -> Unit, copy: @Composable () -> Unit) {
    Div(attrs = { classes("bullet") }) {
        Span(attrs = { classes("bullet-ic") }) { icon() }
        Span { copy() }
    }
}
