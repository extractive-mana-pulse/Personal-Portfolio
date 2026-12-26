package com.example.webcv.components

import androidx.compose.runtime.Composable
import com.example.webcv.data.Job
import com.example.webcv.data.Letter
import com.example.webcv.data.Logo
import com.example.webcv.data.Section
import com.example.webcv.data.Usage
import com.example.webcv.data.certificates
import com.example.webcv.data.degrees
import com.example.webcv.data.jobGroups
import com.example.webcv.ui.Icons
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.H4
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Section
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Experience(onOpen: (Document) -> Unit, onAsk: () -> Unit, onUsage: (Usage) -> Unit) {
    Section({ id(Section.Experience.id); classes("experience", "section", "wrap") }) {
        Div({ classes("section-head") }) {
            H2 { Text("Experience") }
            Span { Text("Teaching, contract engineering and where it started.") }
        }
        jobGroups.forEach { group ->
            Div({ classes("group") }) {
                Div({ classes("group-head") }) {
                    H3 { Text(group.title) }
                    Text(group.note)
                }
                Div({ classes("group-items") }) {
                    group.jobs.forEach { JobRow(it, onOpenLetter = { onOpen(Document.Recommendation) }) }
                }
            }
        }
        Div({ classes("split") }) {
            Div {
                H3({ classes("sub") }) { Text("Education") }
                degrees.forEach {
                    Div({ classes("edu") }) {
                        Span({ classes("when") }) { Text(it.period) }
                        B { Text(it.title) }
                        P { Text(it.text) }
                    }
                }
            }
            Div {
                H3({ classes("sub") }) { Text("Certificates") }
                certificates.forEachIndexed { index, cert ->
                    Btn("cert", label = "Open the ${cert.title} certificate", onClick = { onOpen(Document.Cert(index)) }) {
                        LogoTile(Logo(cert.logo))
                        Span({ classes("cert-name") }) {
                            Text(cert.title)
                            Small { Text(cert.issuer) }
                        }
                        Mono(cert.date)
                        Span({ classes("go") }) { Icons.Expand() }
                    }
                }
            }
        }
        Tools(onAsk, onUsage)
    }
}

@Composable
private fun JobRow(job: Job, onOpenLetter: () -> Unit) {
    Div({ classes("job") }) {
        LogoTile(job.logo)
        Div({ classes("job-body") }) {
            Div({ classes("job-head") }) {
                H4 {
                    Text("${job.role} ")
                    Span { Text("· ${job.org}") }
                }
                Span({ classes("when") }) { Text(job.period) }
            }
            P { Text(job.text) }
            if (job.hasLetter) {
                Btn("quote", "lift", onClick = onOpenLetter) {
                    Icons.Quote()
                    Span {
                        Tag("q") { Text(Letter.QUOTE) }
                        Small {
                            Text("${Letter.AUTHOR} · ")
                            B { Text("Read the full letter") }
                        }
                    }
                }
            }
        }
    }
}
