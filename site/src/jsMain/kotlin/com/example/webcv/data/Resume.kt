package com.example.webcv.data

import com.example.webcv.i18n.Strings

/**
 * A timeline row. The first entry of a section is [current], which the design
 * marks with a filled square instead of an outlined one.
 */
data class TimelineEntry(
    val title: (Strings) -> String,
    val period: (Strings) -> String,
    val body: (Strings) -> String,
    val current: Boolean = false,
)

val experience: List<TimelineEntry> = listOf(
    TimelineEntry(
        title = { it.jobMasterbekTitle },
        period = { "2026 — ${it.periodPresent}" },
        body = { it.jobMasterbekBody },
        current = true,
    ),
    TimelineEntry(
        title = { it.jobTtpuTitle },
        period = { "2025 — 2026" },
        body = { it.jobTtpuBody },
    ),
    TimelineEntry(
        title = { it.jobLongHornTitle },
        period = { it.periodOneMonth },
        body = { it.jobLongHornBody },
    ),
    TimelineEntry(
        title = { it.jobUDevTitle },
        period = { "2023 — 2024" },
        body = { it.jobUDevBody },
    ),
)

val education: List<TimelineEntry> = listOf(
    TimelineEntry(
        title = { it.eduMscTitle },
        period = { "2024 — ${it.periodPresent}" },
        body = { it.eduUniversity },
        current = true,
    ),
    TimelineEntry(
        title = { it.eduBscTitle },
        period = { "2020 — 2024" },
        body = { it.eduUniversity },
    ),
)

/** Tool names are proper nouns; only the tone role varies. */
val toolset: List<Pair<String, String>> = listOf(
    "Kotlin" to "tag-accent",
    "Jetpack Compose" to "tag-accent",
    "Kotlin Multiplatform" to "tag-accent",
    "Coroutines" to "tag-neutral",
    "Flow" to "tag-neutral",
    "Ktor" to "tag-neutral",
    "Room" to "tag-neutral",
    "Hilt" to "tag-neutral",
    "Multi-module" to "tag-neutral",
    "Code review" to "tag-neutral",
    "Algorithms" to "tag-neutral",
)
