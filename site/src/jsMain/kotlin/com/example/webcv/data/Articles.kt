package com.example.webcv.data

import com.example.webcv.i18n.Strings

data class Article(
    val year: Int,
    /** 1-based, so it can index [Strings.month] directly. */
    val monthIndex: Int,
    val minutes: Int,
    val url: String,
    val title: (Strings) -> String,
    val body: (Strings) -> String,
) {
    fun dateLabel(s: Strings) = "${s.month(monthIndex)} $year"
}

val articles: List<Article> = listOf(
    Article(
        year = 2026,
        monthIndex = 3,
        minutes = 8,
        url = Contact.MEDIUM,
        title = { it.articleThreadsTitle },
        body = { it.articleThreadsBody },
    ),
    Article(
        year = 2026,
        monthIndex = 1,
        minutes = 11,
        url = Contact.MEDIUM,
        title = { it.articleColdStartTitle },
        body = { it.articleColdStartBody },
    ),
    Article(
        year = 2025,
        monthIndex = 11,
        minutes = 9,
        url = Contact.MEDIUM,
        title = { it.articleSourceSetTitle },
        body = { it.articleSourceSetBody },
    ),
)
