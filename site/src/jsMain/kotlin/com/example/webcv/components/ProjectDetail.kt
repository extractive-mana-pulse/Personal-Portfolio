package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.components.demos.DemoPhone
import com.example.webcv.data.ProjectPage
import com.example.webcv.data.Section
import com.example.webcv.data.projectPages
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.Aside
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Nav
import org.jetbrains.compose.web.dom.Ol
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Ul

@Composable
fun ProjectDetail(project: ProjectPage, onOpen: (Document) -> Unit, onContact: () -> Unit) {
    Div({ id("top"); classes("project", "wrap") }) {
        Div({ classes("crumbs") }) {
            SectionLink(Section.Projects, "back", "lift") {
                Icons.Previous()
                Text("All work")
            }
            Span { Text("More of my work") }
            Span({ attr("aria-hidden", "true") }) { Text("/") }
            Span({ classes("here") }) { Text(project.title) }
        }
        ProjectHead(project)
        Div({ classes("p-cols") }) {
            Div({ classes("p-main") }) { ProjectStory(project, onOpen) }
            Aside({ classes("p-side") }) {
                if (project.demo != null) DemoPhone(project.demo, project.title, project.demoNote)
                else Glance(project.glance, onContact)
            }
        }
        Nav({ classes("p-nav"); attr("aria-label", "More projects") }) {
            val index = projectPages.indexOf(project)
            Neighbour("Previous project", projectPages[(index + projectPages.size - 1) % projectPages.size])
            Neighbour("Next project", projectPages[(index + 1) % projectPages.size])
        }
    }
}

@Composable
private fun ProjectHead(project: ProjectPage) = Div({ classes("p-head") }) {
    Div({ classes("p-title") }) {
        Div({ classes("p-id") }) {
            LogoTile(project.logo)
            Mono(project.kind)
        }
        H1 { Text(project.title) }
        P { Text(project.tagline) }
        if (project.links.isNotEmpty()) Div({ classes("row") }) { project.links.forEach { LinkChip(it) } }
    }
    Tag("dl") { project.facts.forEach { (term, value) -> Fact(term, value) } }
}

@Composable
private fun ProjectStory(project: ProjectPage, onOpen: (Document) -> Unit) {
    Part("Overview") { project.about.forEach { P({ classes("prose") }) { Text(it) } } }
    Part(project.featuresTitle) {
        Ul({ classes("features") }) {
            project.features.forEach { (name, detail) ->
                Li {
                    B { Text(name) }
                    Text(detail)
                }
            }
        }
    }
    Part("How it's built") {
        Div({ classes("chips", "stack") }) { project.stack.forEach { Mono(it) } }
        project.architecture?.let { P { Text(it) } }
    }
    if (project.shots.isNotEmpty()) {
        Part("Screens from the app", hint = "Tap to enlarge") {
            Div({ classes("shots") }) {
                project.shots.forEachIndexed { index, shot ->
                    Btn(
                        "shot", "lift", if (shot.wide) "wide" else "tall",
                        onClick = { onOpen(Document.Screenshot(project, index)) },
                    ) {
                        Img(image(shot.image), "") { attr("loading", "lazy") }
                        Span { Text(shot.caption) }
                    }
                }
            }
        }
    }
    project.video?.let {
        ExternalLink(it.href, "video", "lift") {
            Span({ classes("play") }) { Icons.Play() }
            Span {
                B { Text("Watch the screen recording") }
                Small { Text(it.label) }
            }
        }
    }
    if (project.learned.isNotEmpty()) {
        Section({ classes("learned") }) {
            H2 { Text("What I took away") }
            project.learned.forEach { P { Text(it) } }
        }
    }
}

@Composable
private fun Part(title: String, hint: String? = null, content: @Composable () -> Unit) {
    Section({ classes("part") }) {
        Div({ classes("section-head") }) {
            H2 { Text(title) }
            hint?.let { Span { Text(it) } }
        }
        content()
    }
}

/** Beside projects that have nothing to try: work under contract, reviews and design. */
@Composable
private fun Glance(points: List<String>, onContact: () -> Unit) = Div({ classes("glance") }) {
    B { Text("At a glance") }
    Ol {
        points.forEachIndexed { index, point ->
            Li {
                Mono("0${index + 1}")
                Text(point)
            }
        }
    }
    Btn("btn", onClick = onContact) { Text("Ask me about this project") }
}

@Composable
private fun Neighbour(label: String, project: ProjectPage) = ProjectLink(project, "neighbour", "lift") {
    Small { Text(label) }
    Text(project.title)
}
