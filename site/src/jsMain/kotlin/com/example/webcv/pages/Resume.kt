package com.example.webcv.pages

import androidx.compose.runtime.Composable
import com.example.webcv.components.Btn
import com.example.webcv.components.Corners
import com.example.webcv.components.Kicker
import com.example.webcv.components.NavItem
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ScrollToTop
import com.example.webcv.components.TagChip
import com.example.webcv.data.Routes
import com.example.webcv.data.TimelineEntry
import com.example.webcv.data.education
import com.example.webcv.data.experience
import com.example.webcv.data.toolset
import com.example.webcv.i18n.Strings
import com.example.webcv.i18n.strings
import com.varabyte.kobweb.core.Page
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Aside
import org.jetbrains.compose.web.dom.Br
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Page
@Composable
fun ResumePage() {
    val s = strings
    ScrollToTop(Routes.RESUME)

    PageScaffold(active = NavItem.Resume, title = "${s.resumeTitle} — ${s.brandFull}") {
        Div(attrs = { classes("page-head", "rule-b") }) {
            Div {
                Kicker(s.resumeUpdated)
                H1 { Text(s.resumeTitle) }
            }
            // No PDF is checked in, so this hands the page to the browser's own
            // print-to-PDF rather than linking at a file that does not exist.
            Btn("btn-primary", "btn-lg", onClick = { runCatching { window.print() } }) {
                Text(s.resumeDownloadPdf)
            }
        }

        Section(attrs = { classes("rs-block", "rule-b") }) {
            H2 { Text(s.resumeExperience) }
            Timeline(experience, s)
            Aside(attrs = { classes("blueprint", "rs-aside") }) {
                Corners()
                H3(attrs = { attr("style", "font-size:13px;letter-spacing:0.1em;text-transform:uppercase;margin:0 0 16px;color:var(--muted-60)") }) {
                    Text(s.resumeToolset)
                }
                Div(attrs = { attr("style", "display:flex;flex-wrap:wrap;gap:7px") }) {
                    toolset.forEach { (name, tone) -> TagChip(name, tone) }
                }
                Div(attrs = { attr("style", "height:1px;background:var(--color-divider);margin:22px 0") })
                H3(attrs = { attr("style", "font-size:13px;letter-spacing:0.1em;text-transform:uppercase;margin:0 0 12px;color:var(--muted-60)") }) {
                    Text(s.resumeLanguages)
                }
                Div(attrs = { attr("style", "font-size:13.5px;line-height:1.9;color:var(--muted-72)") }) {
                    Text(s.resumeLanguageUzbek); Br()
                    Text(s.resumeLanguageRussian); Br()
                    Text(s.resumeLanguageEnglish)
                }
            }
        }

        Section(attrs = { classes("rs-block") }) {
            H2 { Text(s.resumeEducation) }
            Timeline(education, s)
            Div()
        }
    }
}

@Composable
private fun Timeline(entries: List<TimelineEntry>, s: Strings) {
    Div(attrs = { classes("rs-line") }) {
        entries.forEach { entry ->
            Div(attrs = { classes("rs-item") }) {
                Span(attrs = { classes("rs-dot", if (entry.current) "on" else "off") })
                Div(attrs = { classes("rs-head") }) {
                    H3 { Text(entry.title(s)) }
                    Div(attrs = { classes("rs-when", "tnum") }) { Text(entry.period(s)) }
                }
                P(attrs = { classes("rs-desc") }) { Text(entry.body(s)) }
            }
        }
    }
}
