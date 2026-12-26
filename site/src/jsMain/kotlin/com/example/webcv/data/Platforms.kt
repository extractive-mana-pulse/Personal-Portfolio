package com.example.webcv.data

/** A Kotlin Multiplatform target, as picked in the hero and the demo. */
enum class Platform(
    val id: String,
    val label: String,
    val sourceSet: String,
    val file: String,
    val engine: String,
    val why: String,
) {
    Android(
        "android", "Android", "androidMain", "HttpEngine.android.kt", "OkHttp",
        "Android gets OkHttp and Material 3: a top bar, cards and a floating button for a new note.",
    ),
    Ios(
        "ios", "iOS", "iosMain", "HttpEngine.ios.kt", "Darwin",
        "iOS gets the Darwin engine on NSURLSession, and the list follows iOS conventions: large title, search and grouped rows.",
    ),
    Desktop(
        "desktop", "Desktop", "desktopMain", "HttpEngine.desktop.kt", "CIO",
        "Desktop gets a resizable window with a list and the open note side by side, the layout I used for the clinic payroll app.",
    ),
    Web(
        "web", "Web", "jsMain", "HttpEngine.js.kt", "Js",
        "Web runs the same Kotlin in the browser, with a grid that fits a wide screen.",
    ),
}

/** Sample content for the NoteMark screens in the demo. */
data class Note(val title: String, val date: String, val preview: String)

val demoNotes = listOf(
    Note("Lecture 12: Kobweb", "Today", "Routing, layouts and a live demo of this site."),
    Note("Sync queue", "Edited offline", "Queue edits in Room, push when back online."),
    Note("Token refresh", "Yesterday", "Refresh only after a 401, then retry once."),
    Note("Release checklist", "Mon", "Version bump, changelog, signed build."),
    Note("Room migration", "Sun", "Add syncState column with a default."),
    Note("Exam rubric", "Dec 20", "Architecture 40, UI 30, tests 30."),
)

const val OPEN_NOTE_TEXT =
    "Routing, layouts and a live demo of this site. Start from an empty project, add a page, then show how the same Compose state works in the browser."
