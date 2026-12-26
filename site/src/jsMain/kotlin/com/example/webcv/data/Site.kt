package com.example.webcv.data

/** Identity and outbound links, in one place. */
object Site {
    const val NAME = "Mukhammadamin Salokhiddinov"
    const val TITLE = "$NAME · Kotlin Multiplatform developer"
    const val EMAIL = "mukhammadaminsalokhiddinov@gmail.com"
    const val MAILTO = "mailto:$EMAIL"
    const val GITHUB = "https://github.com/extractive-mana-pulse"
    const val LINKEDIN = "https://www.linkedin.com/in/mukhammadamin-s/"
    const val MEDIUM = "https://medium.com/@invoker1441"
}

/** The page's sections, in scroll order. [id] is both the element id and the URL fragment. */
enum class Section(val id: String, val label: String) {
    About("about", "About"),
    Projects("projects", "Projects"),
    Platforms("platforms", "Multiplatform"),
    Experience("experience", "Experience"),
    Contact("contact", "Contact"),
}

/**
 * A square logo. [image] is a file under `/img`; without one the tile shows [mono].
 * [inset] is for line icons that need air around them, as opposed to full-bleed app icons.
 */
data class Logo(
    val image: String? = null,
    val inset: Boolean = false,
    val mono: String = "",
    val background: String = "#FFFFFF",
)

data class Link(val label: String, val href: String, val logo: Logo)
