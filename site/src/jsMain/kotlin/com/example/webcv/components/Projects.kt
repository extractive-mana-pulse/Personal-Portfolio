package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.data.CaseStudy
import com.example.webcv.data.Section
import com.example.webcv.data.caseStudies
import com.example.webcv.data.projectPages
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.Li
import org.jetbrains.compose.web.dom.Ol
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.Ul

@Composable
fun Projects(selected: Int, onSelect: (Int) -> Unit) {
    Section({ id(Section.Projects.id); classes("projects", "section", "wrap") }) {
        Div({ classes("section-head") }) {
            H2 { Text("Featured projects") }
            Span { Text("From a clinic's payroll system to open-source Compose libraries.") }
        }
        Div({ classes("tabs"); attr("role", "group"); attr("aria-label", "Projects") }) {
            caseStudies.forEachIndexed { index, case ->
                Btn(pressed = index == selected, onClick = { onSelect(index) }) { Text(case.title) }
            }
        }
        Case(caseStudies[selected])
        // The tabs show one project at a time; the printed résumé lists them all.
        caseStudies.forEach { case ->
            Div({ classes("print-only", "case-print") }) {
                B { Text("${case.title} · ${case.org}") }
                P { Text("${case.summary} ${case.result}.") }
            }
        }
        Div({ classes("more") }) {
            P { Text("More of my work") }
            Div({ classes("cards") }) {
                projectPages.forEach { project ->
                    Div({ classes("card", "lift") }) {
                        Div({ classes("card-top") }) {
                            LogoTile(project.logo)
                            Div {
                                // The link stretches over the whole card; the chips below sit above it.
                                ProjectLink(project, "card-link") { Text(project.title) }
                                Span({ classes("muted") }) { Text(project.card) }
                            }
                        }
                        Div({ classes("row") }) {
                            project.links.forEach { LinkChip(it) }
                            if (project.links.isEmpty()) Span({ classes("muted") }) { Text(project.note) }
                        }
                        Span({ classes("card-go"); attr("aria-hidden", "true") }) {
                            Text(if (project.demo != null) "Open project and try it" else "Open project")
                            Span { Text("→") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Case(case: CaseStudy) {
    Div({ classes("case"); attr("aria-live", "polite") }) {
        Div({ classes("case-main") }) {
            Div({ classes("case-id") }) {
                LogoTile(case.logo, "${case.title} logo")
                Div {
                    B { Text(case.title) }
                    Mono(case.org)
                }
            }
            H3 { Text(case.summary) }
            Ul { case.did.forEach { Li { Text(it) } } }
            Div({ classes("case-foot") }) {
                Span({ classes("result") }) { Text(case.result) }
                case.links.forEach { LinkChip(it) }
                if (case.links.isEmpty()) Span({ classes("muted") }) { Text("Private client work, no public link") }
            }
        }
        Div({ classes("layers") }) {
            P { Text("How it's put together") }
            Ol {
                case.layers.forEachIndexed { index, layer ->
                    Li {
                        Mono((index + 1).toString().padStart(2, '0'))
                        Text(layer)
                    }
                }
            }
        }
    }
}
