package com.example.webcv.pages

import androidx.compose.runtime.Composable
import com.example.webcv.components.ExtLink
import com.example.webcv.components.Kicker
import com.example.webcv.components.NavItem
import com.example.webcv.components.PageScaffold
import com.example.webcv.components.ScrollToTop
import com.example.webcv.data.Contact
import com.example.webcv.data.Routes
import com.example.webcv.data.articles
import com.example.webcv.i18n.strings
import com.varabyte.kobweb.core.Page
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Page
@Composable
fun WritingPage() {
    val s = strings
    ScrollToTop(Routes.WRITING)

    PageScaffold(active = NavItem.Writing, title = "${s.writingTitle} — ${s.brandFull}") {
        Div(attrs = { classes("page-head") }) {
            Div {
                Kicker(s.writingKicker)
                H1 { Text(s.writingTitle) }
                P(attrs = { classes("page-lede") }) { Text(s.writingLede) }
            }
            ExtLink(Contact.MEDIUM, "btn", "btn-secondary", "btn-lg") { Text(s.writingFollow) }
        }

        Section(attrs = { classes("px") }) {
            articles.forEach { article ->
                ExtLink(article.url, "art") {
                    Span(attrs = { classes("art-when") }) {
                        Text(article.dateLabel(s))
                        // At 390 the read time joins the date instead of taking a column.
                        Span(attrs = { classes("opt-short") }) { Text(" · ${s.minuteRead(article.minutes)}") }
                    }
                    Span {
                        Span(attrs = { classes("art-title") }) { Text(article.title(s)) }
                        Span(attrs = { classes("art-sub") }) { Text(article.body(s)) }
                    }
                    Span(attrs = { classes("art-read") }) { Text(s.minuteRead(article.minutes)) }
                }
            }
        }

        Div(attrs = { attr("style", "padding:24px var(--gutter) 48px") }) {
            ExtLink(Contact.MEDIUM, "btn", "btn-secondary", "btn-touch") { Text(s.writingOlder) }
        }
    }
}
