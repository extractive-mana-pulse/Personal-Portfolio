package com.example.webcv.data

/** Somewhere a tool was used: either an outside link, or a [section] of this page (and case study). */
data class Usage(
    val label: String,
    val logo: Logo,
    val href: String? = null,
    val section: Section = Section.Projects,
    val caseStudy: Int? = null,
)

data class Tool(
    val name: String,
    val logo: Logo,
    val note: String? = null,
    val usedIn: List<Usage> = emptyList(),
)

data class ToolGroup(val title: String, val tools: List<Tool>)

const val DEFAULT_TOOL = "Kotlin Multiplatform"

private val noteMark = Usage("NoteMark", Logo("notemark.png", inset = true, background = "#7F52FF"), "${Site.GITHUB}/NoteMark")
private val qrCraft = Usage("QrCraft", Logo("qr-craft.png"), "${Site.GITHUB}/Qr-Craft")
private val lazyPizza = Usage("Lazy Pizza", Logo("lazy-pizza.png"), "${Site.GITHUB}/LazyPizza")
private val allInOne = Usage("All In One", Logo(mono = "A1", background = "#7F52FF"), "${Site.GITHUB}/All-In-One")
private val richText = Usage("Rich Text Editor", Logo("rich-text-editor.png"), "${Site.GITHUB}/RichTextEditor")
private val clinic = Usage("Clinic payroll", Logo("korean-dental-clinic.png"), caseStudy = 0)
private val health = Usage("Health monitoring", Logo("masterbek.png", background = "#1E3A8A"), caseStudy = 1)
private val maxus = Usage("Maxus Cloud Play", Logo("maxus-cloud.png"), MAXUS_FIGMA)
private val eDrive = Usage("E-Drive", Logo(mono = "ED", background = "#A10DB8"))
private val claudeCert = Usage("Claude Code in Action", Logo("anthropic.png"), section = Section.Experience)

private fun icon(file: String) = Logo(file, inset = true)

val toolGroups = listOf(
    ToolGroup(
        "Languages and platforms",
        listOf(
            Tool("Kotlin", Logo("kotlin.png"), "Every project on this page is Kotlin first, from the Android apps to the desktop payroll client.", listOf(noteMark, qrCraft, lazyPizza, clinic)),
            Tool(DEFAULT_TOOL, Logo("kotlin.png"), "One codebase for the clinic payroll app on desktop and Android, and for E-Drive across platforms.", listOf(clinic, eDrive)),
            Tool("Java", Logo("java.png"), "Where I started: a desktop e-shop app at university."),
            Tool("Android SDK", icon("android.svg"), "Camera and ML Kit barcode scanning in QrCraft, home screen widgets with Glance in All In One.", listOf(qrCraft, allInOne)),
            Tool("Kobweb", Logo("kobweb.png"), "Compose for the web. This site is built with it."),
        ),
    ),
    ToolGroup(
        "UI and design",
        listOf(
            Tool("Jetpack Compose", icon("compose.svg"), "All my current Android UI, including custom components like the rich text editor and the collapsible chat thread.", listOf(noteMark, qrCraft, lazyPizza, richText)),
            Tool("Material 3", icon("material.svg"), "The theme base for my Compose apps.", listOf(noteMark, lazyPizza, allInOne)),
            Tool("XML layouts", Logo("xml.png"), "View-based screens alongside Compose in All In One.", listOf(allInOne)),
            Tool("Figma", Logo("figma.png"), "I designed the Maxus Cloud Play launcher and web UI in Figma.", listOf(maxus)),
            Tool("Coil", icon("coil.svg"), "Image loading in QrCraft, Lazy Pizza and All In One, with SVG and OkHttp support.", listOf(qrCraft, lazyPizza, allInOne)),
            Tool("Glide", Logo("glide.png")),
        ),
    ),
    ToolGroup(
        "Data and networking",
        listOf(
            Tool("Ktor", icon("ktor.svg"), note = "Network client in NoteMark and Lazy Pizza, with auth and token refresh in NoteMark.", usedIn = listOf(noteMark, lazyPizza)),
            Tool("Retrofit", icon("square.svg"), "REST client in All In One, with Gson converters.", listOf(allInOne)),
            Tool("OkHttp", icon("square.svg"), "Logging interceptor in All In One, and the engine under Ktor in Lazy Pizza.", listOf(allInOne, lazyPizza)),
            Tool("REST", Logo("rest.png"), note = "NoteMark talks to a REST API that I host for my students.", usedIn = listOf(noteMark)),
            Tool("Apollo GraphQL", icon("apollo.svg")),
            Tool("Room", icon("android.svg"), note = "Local database and single source of truth in NoteMark, QrCraft, Lazy Pizza and All In One.", usedIn = listOf(noteMark, qrCraft, lazyPizza, allInOne)),
            Tool("SQLite", icon("sqlite.svg")),
            Tool("PostgreSQL", icon("postgres.svg")),
            Tool("Firebase", icon("firebase.svg"), "Auth, Firestore and Storage in All In One, Firestore in Lazy Pizza.", listOf(allInOne, lazyPizza)),
        ),
    ),
    ToolGroup(
        "Architecture",
        listOf(
            Tool("Clean architecture", icon("android.svg"), note = "Data, domain and presentation layers in every feature module, and the basis of the health app re-architecture.", usedIn = listOf(health, noteMark, lazyPizza)),
            Tool("Offline-first", icon("offline.png"), note = "NoteMark keeps working offline: Room first, edits queued for sync.", usedIn = listOf(noteMark)),
            Tool("Modularization", icon("android.svg"), note = "Feature modules with Gradle convention plugins in every repo; All In One has over 40 modules.", usedIn = listOf(health, allInOne, lazyPizza)),
            Tool("Hilt", icon("android.svg"), note = "Dependency injection in NoteMark and All In One.", usedIn = listOf(noteMark, allInOne)),
            Tool("Koin", Logo("koin.png"), note = "Lighter dependency injection in QrCraft and Lazy Pizza.", usedIn = listOf(qrCraft, lazyPizza)),
            Tool("Coroutines", Logo("kotlin.png"), note = "Async work and Flow in every Kotlin project here.", usedIn = listOf(noteMark, qrCraft, lazyPizza)),
        ),
    ),
    ToolGroup(
        "Workflow and delivery",
        listOf(
            Tool("Git", icon("git.svg"), "Every project here lives in Git.", listOf(noteMark, lazyPizza)),
            Tool("GitHub", icon("github.svg"), "My open-source work is public on GitHub.", listOf(noteMark, qrCraft, lazyPizza, allInOne)),
            Tool("GitLab", icon("gitlab.svg")),
            Tool("CI/CD", icon("github-actions.svg"), "Lazy Pizza builds an APK and a GitHub release on every version tag.", listOf(lazyPizza)),
            Tool("Docker", icon("docker.svg")),
            Tool("Agile", Logo("agile.png")),
        ),
    ),
    ToolGroup(
        "Payments and AI",
        listOf(
            Tool("Payme", Logo("payme.png")),
            Tool("Click", Logo("click.png")),
            Tool("Claude", icon("claude.svg"), "Certified in Claude Code in Action.", listOf(claudeCert)),
            Tool("Codex", icon("openai.svg")),
        ),
    ),
)
