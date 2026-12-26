package com.example.webcv.data

/** A project with the full write-up, shown one at a time. */
data class CaseStudy(
    val title: String,
    val logo: Logo,
    val org: String,
    val summary: String,
    val did: List<String>,
    val layers: List<String>,
    val result: String,
    /** Empty means private client work. */
    val links: List<Link> = emptyList(),
)

data class SmallProject(
    val title: String,
    val description: String,
    val logo: Logo,
    val links: List<Link> = emptyList(),
    /** Shown in place of links when there are none. */
    val note: String = "",
)

private fun github(repo: String) = Link("GitHub", "${Site.GITHUB}/$repo", Logo("github.svg", inset = true))

const val MAXUS_FIGMA =
    "https://www.figma.com/design/jxM8oecA1GBfEd86fVvK2i/Maxus-Cloud-%E2%80%94-UI-Design?node-id=73-2"

val caseStudies = listOf(
    CaseStudy(
        title = "Clinic payroll",
        logo = Logo("korean-dental-clinic.png"),
        org = "Korean Dental Clinic · contract",
        summary = "A cross-platform payroll app, built from scratch, that pays staff from their fingerprint check-ins.",
        did = listOf(
            "Integrated the Futronic biometric SDK (x64) on desktop and Android to record attendance by fingerprint.",
            "Calculated every salary automatically from the person’s hourly rate and recorded hours.",
            "Replaced manual timesheet tracking completely.",
        ),
        layers = listOf(
            "Desktop and Android clients",
            "Futronic fingerprint SDK (x64)",
            "Attendance turned into worked hours",
            "Salary from individual hourly rates",
        ),
        result = "No more manual timesheets",
    ),
    CaseStudy(
        title = "Health monitoring",
        logo = Logo("masterbek.png", background = "#1E3A8A"),
        org = "MASTERBEK LLC · contract",
        summary = "Re-architected a health-monitoring app into a modular, clean-architecture system.",
        did = listOf(
            "Split the app into modules along clean-architecture layers.",
            "Engineered it to handle 50,000+ users at peak load.",
            "Resolved critical security vulnerabilities.",
            "Improved performance by up to 60% through targeted refactoring and modularization.",
        ),
        layers = listOf("Feature modules", "Presentation layer", "Domain layer", "Data layer"),
        result = "Up to 60% faster · 50,000+ users at peak",
    ),
    CaseStudy(
        title = "eSIM marketplace",
        logo = Logo("mint.png", background = "#6BD85A"),
        org = "Mintaccess.uz · contract",
        summary = "A full-stack marketplace for buying and managing international mobile data plans.",
        did = listOf(
            "Built the customer platform: plans by country, pricing, checkout and eSIM activation.",
            "Built the admin panel for tariffs, providers, pricing, exchange rates and settings.",
            "Integrated the backend, database, payments and provider services so orders process and deliver automatically.",
        ),
        layers = listOf(
            "Customer web platform",
            "Admin panel",
            "Backend and database",
            "Payment integration",
            "eSIM provider services",
        ),
        result = "180+ countries · automated delivery",
        links = listOf(Link("mintaccess.uz", "https://mintaccess.uz/", Logo("mint.png"))),
    ),
    CaseStudy(
        title = "NoteMark",
        logo = Logo("notemark.png", inset = true, background = "#7F52FF"),
        org = "Open source · in progress",
        summary = "An offline-first notes client, built against the API I host for my students.",
        did = listOf(
            "Room is the single source of truth, so the UI never waits on the network.",
            "The access token refreshes only after a 401.",
            "Edits queue for background sync, so nothing is lost offline.",
        ),
        layers = listOf(
            "Compose UI with MVI",
            "Repository",
            "Room, one database",
            "Network client with token refresh",
            "Background sync queue",
        ),
        result = "Public roadmap on GitHub",
        links = listOf(github("NoteMark")),
    ),
)

val smallProjects = listOf(
    SmallProject(
        "Green Light ELD", "Code review · fleet logging app", Logo("green-light.png"),
        links = listOf(
            Link("App Store", "https://apps.apple.com/us/app/green-light-eld/id6447497093", Logo("appstore.svg", inset = true)),
            Link("Google Play", "https://play.google.com/store/search?q=green%20light%20eld&c=apps&hl=en", Logo("google-play.svg", inset = true)),
            Link("Website", "https://greenlighteld.com/", Logo("green-light.png")),
        ),
    ),
    SmallProject(
        "Maxus Cloud Play", "Figma · game launcher and web UI", Logo("maxus-cloud.png"),
        links = listOf(
            Link("maxsuscloud.uz", "https://maxsuscloud.uz/", Logo("maxus-cloud.png")),
            Link("Figma", MAXUS_FIGMA, Logo("figma.png")),
        ),
    ),
    SmallProject("QrCraft", "Android · QR scanner and generator", Logo("qr-craft.png"), listOf(github("Qr-Craft"))),
    SmallProject("Rich Text Editor", "Android · Compose editor", Logo("rich-text-editor.png"), listOf(github("RichTextEditor"))),
    SmallProject("Collapsible Chat Thread", "Android · Compose component", Logo("chat-thread.jpg"), listOf(github("Collapsible-Chat-Thread"))),
    SmallProject("Lazy Pizza", "Android · food ordering app", Logo("lazy-pizza.png"), listOf(github("LazyPizza"))),
    SmallProject("All In One", "Android · multi-feature app", Logo(mono = "A1", background = "#7F52FF"), listOf(github("All-In-One"))),
    SmallProject("E-Drive", "MSc project · cross-platform, AI analysis", Logo(mono = "ED", background = "#A10DB8"), note = "University project"),
)
