package com.example.webcv.data

import com.example.webcv.i18n.Strings

/** The segmented filter on `/work`. */
enum class WorkFilter {
    All, Apps, Libraries, Multiplatform;

    fun label(s: Strings) = when (this) {
        All -> s.filterAll
        Apps -> s.filterApps
        Libraries -> s.filterLibraries
        Multiplatform -> s.filterMultiplatform
    }

    /** The 390 layout has room for four options only if two of them shorten. */
    fun shortLabel(s: Strings) = when (this) {
        Libraries -> s.filterLibrariesShort
        Multiplatform -> s.filterMultiplatformShort
        else -> label(s)
    }
}

/** Platform chips under a card title. `cls` picks the tag colour role. */
enum class PlatformTag(private val cls: String) {
    Android("tag-accent"),
    IOS("tag-accent-2"),
    Desktop("tag-neutral"),
    Library("tag-neutral");

    val tagClass get() = cls

    fun label(s: Strings) = when (this) {
        Android -> "Android"
        IOS -> "iOS"
        Desktop -> s.tagDesktop
        Library -> s.tagLibrary
    }
}

enum class SourceKind {
    Repository, Gist;

    fun label(s: Strings) = if (this == Repository) s.linkRepository else s.linkGist
}

/** How a card renders its artwork: photos and screenshots crop, logos don't. */
enum class ImageFit { Cover, Contain }

data class SpecRow(val label: String, val value: String, val asTag: Boolean = false)

data class Project(
    val slug: String,
    /** A product name — the same in every language, so it is not a resource. */
    val title: String,
    val image: String,
    val imageFit: ImageFit,
    val year: String,
    val sourceUrl: String,
    val sourceKind: SourceKind,
    val liveUrl: String?,
    val filters: Set<WorkFilter>,
    val platforms: List<PlatformTag>,
    val kicker: (Strings) -> String,
    val summary: (Strings) -> String,
    val aboutOne: (Strings) -> String,
    val aboutTwo: (Strings) -> String,
    val notes: (Strings) -> List<String>,
    val spec: (Strings) -> List<SpecRow>,
) {
    val route get() = "/work/$slug"
}

private fun androidAppSpec(
    year: String,
    ui: String = "Jetpack Compose",
    network: String? = "Ktor",
    storage: String? = "Room",
): (Strings) -> List<SpecRow> = { s ->
    buildList {
        add(SpecRow(s.specType, s.specAndroidApp))
        add(SpecRow(s.specTargets, s.specTargetsAndroidOnly))
        add(SpecRow(s.specLanguage, "Kotlin"))
        add(SpecRow(s.specUi, ui))
        network?.let { add(SpecRow(s.specNetwork, it)) }
        storage?.let { add(SpecRow(s.specStorage, it)) }
        add(SpecRow(s.specYear, year))
        add(SpecRow(s.specStatus, s.statusActive, asTag = true))
    }
}

/**
 * Ordered exactly as the design's `/work` grid: the multiplatform app first,
 * then the two published libraries, then the shipped apps.
 */
val projects: List<Project> = listOf(
    Project(
        slug = "book-app",
        title = "Book App",
        // Trimmed copy: the original has a transparency checkerboard baked into its matte.
        image = "/icons/book_logo_trimmed.jpg",
        imageFit = ImageFit.Cover,
        year = "2025",
        sourceUrl = "https://github.com/extractive-mana-pulse/Book-App",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Apps, WorkFilter.Multiplatform),
        platforms = listOf(PlatformTag.Android, PlatformTag.IOS, PlatformTag.Desktop),
        kicker = { it.kickerMultiplatform },
        summary = { it.bookAppSummary },
        aboutOne = { it.bookAppAboutOne },
        aboutTwo = { it.bookAppAboutTwo },
        notes = { it.bookAppNotes },
        spec = { s ->
            listOf(
                SpecRow(s.specType, s.specMultiplatformApp),
                SpecRow(s.specTargets, s.specTargetsAll),
                SpecRow(s.specLanguage, "Kotlin"),
                SpecRow(s.specUi, "Compose Multiplatform"),
                SpecRow(s.specNetwork, "Ktor"),
                SpecRow(s.specStorage, "Room"),
                SpecRow(s.specYear, "2025"),
                SpecRow(s.specStatus, s.statusActive, asTag = true),
            )
        },
    ),
    Project(
        slug = "rich-text-editor",
        title = "Rich Text Editor",
        image = "/icons/rich_text_editor.png",
        imageFit = ImageFit.Cover,
        year = "2025",
        sourceUrl = "https://github.com/extractive-mana-pulse/RichTextEditor",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Libraries),
        platforms = listOf(PlatformTag.Android, PlatformTag.Library),
        kicker = { it.kickerComposeLibrary },
        summary = { it.richTextSummary },
        aboutOne = { it.richTextAboutOne },
        aboutTwo = { it.richTextAboutTwo },
        notes = { it.richTextNotes },
        spec = { s ->
            listOf(
                SpecRow(s.specType, s.specComposeLibrary),
                SpecRow(s.specTargets, s.specTargetsAndroidOnly),
                SpecRow(s.specLanguage, "Kotlin"),
                SpecRow(s.specUi, "Jetpack Compose"),
                SpecRow(s.specYear, "2025"),
                SpecRow(s.specStatus, s.statusActive, asTag = true),
            )
        },
    ),
    Project(
        slug = "collapsible-chat-thread",
        title = "Collapsible Chat Thread",
        image = "/icons/chatThread.jpg",
        imageFit = ImageFit.Cover,
        year = "2024",
        sourceUrl = "https://gist.github.com/extractive-mana-pulse/2afd533ca179dd95175cf2295cadd631",
        sourceKind = SourceKind.Gist,
        liveUrl = null,
        filters = setOf(WorkFilter.Libraries),
        platforms = listOf(PlatformTag.Android, PlatformTag.Library),
        kicker = { it.kickerUiComponent },
        summary = { it.chatThreadSummary },
        aboutOne = { it.chatThreadAboutOne },
        aboutTwo = { it.chatThreadAboutTwo },
        notes = { it.chatThreadNotes },
        spec = { s ->
            listOf(
                SpecRow(s.specType, s.specUiComponent),
                SpecRow(s.specTargets, s.specTargetsAndroidOnly),
                SpecRow(s.specLanguage, "Kotlin"),
                SpecRow(s.specUi, "Jetpack Compose"),
                SpecRow(s.specYear, "2024"),
                SpecRow(s.specStatus, s.statusActive, asTag = true),
            )
        },
    ),
    Project(
        slug = "qr-craft",
        title = "QrCraft",
        image = "/icons/qrCraft.png",
        imageFit = ImageFit.Contain,
        year = "2025",
        sourceUrl = "https://github.com/extractive-mana-pulse/Qr-Craft",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Apps),
        platforms = listOf(PlatformTag.Android),
        kicker = { it.kickerAndroidApp },
        summary = { it.qrCraftSummary },
        aboutOne = { it.qrCraftAboutOne },
        aboutTwo = { it.qrCraftAboutTwo },
        notes = { it.qrCraftNotes },
        spec = androidAppSpec(year = "2025", network = null),
    ),
    Project(
        slug = "notemark",
        title = "NoteMark",
        image = "/icons/notemark.png",
        imageFit = ImageFit.Contain,
        year = "2025",
        sourceUrl = "https://github.com/extractive-mana-pulse/NoteMark",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Apps),
        platforms = listOf(PlatformTag.Android),
        kicker = { it.kickerAndroidApp },
        summary = { it.noteMarkSummary },
        aboutOne = { it.noteMarkAboutOne },
        aboutTwo = { it.noteMarkAboutTwo },
        notes = { it.noteMarkNotes },
        spec = androidAppSpec(year = "2025"),
    ),
    Project(
        slug = "lazy-pizza",
        title = "Lazy Pizza",
        image = "/icons/lazy_pizza.png",
        imageFit = ImageFit.Cover,
        year = "2025",
        sourceUrl = "https://github.com/extractive-mana-pulse/LazyPizza",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Apps),
        platforms = listOf(PlatformTag.Android),
        kicker = { it.kickerAndroidApp },
        summary = { it.lazyPizzaSummary },
        aboutOne = { it.lazyPizzaAboutOne },
        aboutTwo = { it.lazyPizzaAboutTwo },
        notes = { it.lazyPizzaNotes },
        spec = androidAppSpec(year = "2025"),
    ),
    Project(
        slug = "all-in-one",
        title = "All In One",
        image = "/icons/default_ic.png",
        imageFit = ImageFit.Contain,
        year = "2024",
        sourceUrl = "https://github.com/extractive-mana-pulse/All-In-One",
        sourceKind = SourceKind.Repository,
        liveUrl = null,
        filters = setOf(WorkFilter.Apps),
        platforms = listOf(PlatformTag.Android),
        kicker = { it.kickerAndroidApp },
        summary = { it.allInOneSummary },
        aboutOne = { it.allInOneAboutOne },
        aboutTwo = { it.allInOneAboutTwo },
        notes = { it.allInOneNotes },
        spec = androidAppSpec(year = "2024", network = null),
    ),
)

/** The three the home page leads with. */
val featuredProjects: List<Project> = projects.take(3)

fun projectBySlug(slug: String?): Project? = projects.firstOrNull { it.slug == slug }

fun Project.neighbours(): Pair<Project?, Project?> {
    val i = projects.indexOf(this)
    return projects.getOrNull(i - 1) to projects.getOrNull(i + 1)
}

fun projectsFor(filter: WorkFilter): List<Project> =
    if (filter == WorkFilter.All) projects else projects.filter { filter in it.filters }
