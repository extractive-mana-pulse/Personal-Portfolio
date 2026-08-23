package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.data.ImageFit
import com.example.webcv.data.Project
import com.example.webcv.i18n.strings
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

/**
 * A project tile. The whole card is the link to the detail route, so the meta
 * row stays plain text — an anchor cannot nest inside another anchor.
 *
 * @param showMeta the year/source row, which the design shows on `/work` but
 *   not in the home page's three-up teaser.
 * @param maxTags the teaser trims to two chips so the card stays one line.
 */
@Composable
fun ProjectCard(project: Project, showMeta: Boolean = true, maxTags: Int = Int.MAX_VALUE) {
    val s = strings

    AppLink(project.route, "card", "blueprint", "p-card") {
        Corners()

        Div(attrs = {
            classes("duotone", "p-card-img")
            if (project.imageFit == ImageFit.Contain) classes("contain")
        }) {
            Img(src = sitePath(project.image), alt = project.title)
        }

        Div(attrs = { classes("p-card-body") }) {
            Div(attrs = { classes("card-kicker") }) { Text(project.kicker(s)) }
            Div(attrs = { classes("card-title") }) { Text(project.title) }
            P(attrs = { classes("card-body") }) { Text(project.summary(s)) }

            Div(attrs = { classes("p-tags") }) {
                project.platforms.take(maxTags).forEach { TagChip(it.label(s), it.tagClass) }
            }

            if (showMeta) {
                Div(attrs = { classes("card-meta", "p-card-meta") }) {
                    Span(attrs = { classes("tnum") }) { Text(project.year) }
                    Span(attrs = { classes("p-card-link") }) {
                        Text(project.sourceKind.label(s))
                        Icons.ArrowUpRight(13)
                    }
                }
            }
        }
    }
}
