package com.example.webcv.i18n

object EnStrings : Strings {

    override val navHome = "Home"
    override val navWork = "Work"
    override val navResume = "Résumé"
    override val navWriting = "Writing"
    override val navContact = "Contact"
    override val hireMe = "Hire me"
    override val openMenu = "Open menu"
    override val closeMenu = "Close menu"
    override val languageLabel = "Language"

    override fun copyright(year: Int) = "© $year Mukhammadamin Salokhiddinov"
    override val linkEmail = "Email"

    override val homeKicker = "Android Engineer · Kotlin Multiplatform"
    override val homeKickerShort = "Android Engineer · KMP"
    override val homeLede =
        "Five years building Android in production. I work in Kotlin and Compose — shipping apps, " +
            "reviewing code on multi-module products, and publishing the components I needed and couldn't find."
    override val homeViewWork = "View selected work"
    override val homeViewResume = "View résumé"
    override val statExperience = "Experience"
    override val statExperienceValue = "5+ years"
    override val statStack = "Stack"
    override val statStackValue = "Kotlin · Compose"
    override val statBasedIn = "Based in"
    override val statBasedInValue = "Tashkent, UZ"
    override val statBasedInValueShort = "Tashkent"
    override val statStatus = "Status"
    override val statStatusValue = "Open to work"
    override val bulletBuilding = "Currently building technically challenging projects in Kotlin and Compose."
    override val bulletCollaborate = "Open to collaborating with other developers on meaningful work."
    override val bulletQuestionsPrefix = "Questions welcome — "
    override val bulletQuestionsLink = "reach me through the contact form"
    override val selectedWork = "Selected work"
    override fun allProjects(count: Int) = "All $count projects"
    override val allProjectsShort = "See all"

    override fun workKicker(count: Int) = "$count projects · 2024 — 2026"
    override val workTitle = "Selected work"
    override val workLede =
        "Shipped apps, published libraries, and one multiplatform experiment. Every entry links to source."
    override val filterAll = "All"
    override val filterApps = "Apps"
    override val filterLibraries = "Libraries"
    override val filterLibrariesShort = "Libs"
    override val filterMultiplatform = "Multiplatform"
    override val filterMultiplatformShort = "KMP"
    override val workEmpty = "Nothing in this category yet."

    override val projectSource = "Source"
    override val projectLiveBuild = "Live build"
    override val projectWhatItIs = "What it is"
    override val projectNotes = "Notes"
    override val projectSpecification = "Specification"
    override val specType = "Type"
    override val specTargets = "Targets"
    override val specLanguage = "Language"
    override val specUi = "UI"
    override val specNetwork = "Network"
    override val specStorage = "Storage"
    override val specYear = "Year"
    override val specStatus = "Status"
    override val statusActive = "Active"
    override val previous = "Previous"
    override val next = "Next"
    override val linkRepository = "Repository"
    override val linkGist = "Gist"

    override val resumeUpdated = "Updated August 2026"
    override val resumeTitle = "Résumé"
    override val resumeDownloadPdf = "Download PDF"
    override val resumeExperience = "Experience"
    override val resumeEducation = "Education"
    override val resumeToolset = "Toolset"
    override val resumeLanguages = "Languages"
    override val resumeLanguageUzbek = "Uzbek — native"
    override val resumeLanguageRussian = "Russian — fluent"
    override val resumeLanguageEnglish = "English — professional"
    override val periodPresent = "present"
    override val periodOneMonth = "1 month"

    override val writingKicker = "Published on Medium"
    override val writingTitle = "Writing"
    override val writingLede =
        "Notes on Compose, multiplatform architecture, and the parts of Android that resist a tidy answer."
    override val writingFollow = "Follow on Medium"
    override val writingOlder = "Older posts"
    override fun minuteRead(minutes: Int) = "$minutes min read"
    override fun month(index: Int) = listOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )[index - 1]

    override val contactKicker = "Usually replies within two days"
    override val contactTitle = "Get in touch"
    override val contactLede =
        "Contract work, full-time roles, or a question about one of the libraries — all fine."
    override val fieldName = "Full name"
    override val fieldNamePlaceholder = "Your name"
    override val fieldEmail = "Email address"
    override val fieldEmailPlaceholder = "you@company.com"
    override val fieldMessage = "Message"
    override val fieldMessagePlaceholder = "What are you building?"
    override val contactSend = "Send message"
    override val contactMailNote = "Opens your mail client — nothing is stored."
    override val contactInvalidEmail = "Please enter a valid email address"
    override val contactLabelEmail = "Email"
    override val contactLabelLocation = "Location"
    override val contactLabelAvailability = "Availability"
    override val contactLocationValue = "Tashkent, Uzbekistan · GMT+5"
    override val availFullTime = "Full-time roles"
    override val availContract = "Contract, remote"
    override val availRelocation = "Relocation — case by case"

    override val notFoundKicker = "Error 404"
    override val notFoundTitle = "Nothing at this address"
    override val notFoundBody =
        "The page moved, or the link was wrong to begin with. The work is still where you left it."
    override val notFoundBackToWork = "Back to work"
    override val notFoundHome = "Home"

    override val tagLibrary = "Library"
    override val tagDesktop = "Desktop"

    override val kickerMultiplatform = "Kotlin Multiplatform"
    override val kickerComposeLibrary = "Compose library"
    override val kickerUiComponent = "UI component"
    override val kickerAndroidApp = "Android app"

    override val bookAppSummary = "Book search sharing one Kotlin source set across Android, iOS and desktop."
    override val bookAppAboutOne =
        "A book search application built to test how far a single Kotlin source set can go. Android, iOS and " +
            "desktop share the domain layer, the networking, the caching and the view models — only the " +
            "composition root differs per target."
    override val bookAppAboutTwo =
        "The architecture follows the pattern I use in production work: feature modules over a shared core, " +
            "repositories mediating remote and local sources, and a presentation layer built on immutable state."
    override val bookAppNotes = listOf(
        "Ktor client shared across all three targets, with per-platform engines.",
        "Room for the local cache; the same DAO surface everywhere.",
        "Compose Multiplatform for the shared UI, native entry points per platform."
    )

    override val richTextSummary =
        "Rich text editing for Compose: formatting, inline styles, a serialisable document model."
    override val richTextAboutOne =
        "A rich text editor for Jetpack Compose, written because the alternatives either wrapped a WebView or " +
            "gave up on inline styling. Bold, italic, underline, lists and headings all operate on a document " +
            "model rather than on a span-annotated string."
    override val richTextAboutTwo =
        "The document model serialises cleanly, so editor state survives process death and round-trips through " +
            "a backend without losing formatting."
    override val richTextNotes = listOf(
        "Immutable document model — every edit produces a new tree.",
        "Selection and formatting state hoisted out of the composable.",
        "No WebView, no platform text view; pure Compose."
    )

    override val chatThreadSummary =
        "Threaded replies with an animated vertical tree line that collapses in place."
    override val chatThreadAboutOne =
        "A collapsible chat thread component: replies nest under their parent, and the vertical connector line " +
            "animates open and closed with the subtree rather than snapping."
    override val chatThreadAboutTwo =
        "The naive recursive approach measures the tree twice and falls apart past depth four. This one flattens " +
            "the tree into a list with depth metadata, so the lazy list stays cheap at any nesting level."
    override val chatThreadNotes = listOf(
        "Tree flattened into a lazy list with per-item depth.",
        "Connector line drawn in a single Canvas pass.",
        "Collapse animates height and alpha together, no double measure."
    )

    override val qrCraftSummary = "Scans and generates QR codes, with styling controls over the generated output."
    override val qrCraftAboutOne =
        "A QR utility that does both halves of the job: a camera scanner that reads codes in poor light, and a " +
            "generator that gives you control over colour, shape and error-correction level."
    override val qrCraftAboutTwo =
        "Built as a multi-module app so the scanner, the generator and the history store can each be tested on " +
            "their own."
    override val qrCraftNotes = listOf(
        "CameraX preview with an analysis pipeline tuned for low light.",
        "Generated codes are styled through a small declarative spec.",
        "Scan history persisted locally with Room."
    )

    override val noteMarkSummary = "Markdown notes with live rich-text rendering."
    override val noteMarkAboutOne =
        "A note-taking app where the Markdown source and the rendered result are the same view. You type " +
            "syntax, it becomes formatting under the cursor."
    override val noteMarkAboutTwo =
        "Notes sync through a small backend and stay readable offline; the local store is the source of truth " +
            "the UI reads from."
    override val noteMarkNotes = listOf(
        "Offline-first: the local store is what the UI observes.",
        "Markdown parsed incrementally as you type.",
        "Conflict handling on sync keeps the newer edit."
    )

    override val lazyPizzaSummary = "Ordering end to end — menu, cart, checkout."
    override val lazyPizzaAboutOne =
        "A food-ordering app covering the whole flow: browsing a menu, customising an item, managing a cart and " +
            "getting through checkout without losing state on rotation or process death."
    override val lazyPizzaAboutTwo =
        "The cart is the interesting part — pricing rules, per-item options and quantity all resolve in one " +
            "place, so the total is never computed twice in two ways."
    override val lazyPizzaNotes = listOf(
        "Cart state survives process death via SavedStateHandle.",
        "Pricing resolved in a single domain-layer calculator.",
        "Checkout is a multi-step flow over one shared view model."
    )

    override val allInOneSummary = "A modern Android sampler — one app, many patterns."
    override val allInOneAboutOne =
        "A learning app that collects the Android patterns worth having a worked example of: navigation, " +
            "paging, permissions, background work and the parts of Compose that are easier to read than to " +
            "describe."
    override val allInOneAboutTwo =
        "Each area is self-contained, so it doubles as a reference to copy from rather than a monolith to read " +
            "top to bottom."
    override val allInOneNotes = listOf(
        "Each sample is an isolated feature module.",
        "Written against current APIs, not the version from three years ago.",
        "Doubles as the sandbox for anything I want to try before it reaches production."
    )

    override val specMultiplatformApp = "Multiplatform app"
    override val specAndroidApp = "Android app"
    override val specComposeLibrary = "Compose library"
    override val specUiComponent = "UI component"
    override val specTargetsAndroidOnly = "Android"
    override val specTargetsAll = "Android, iOS, Desktop"

    override val jobMasterbekTitle = "Android Developer — Masterbek LLC"
    override val jobMasterbekBody =
        "Improving and maintaining core company projects — locating bottlenecks and reworking existing code for " +
            "performance gains of up to 60%. Established the company's LinkedIn presence and continue to run it."
    override val jobTtpuTitle = "Mobile Development Mentor — TTPU"
    override val jobTtpuBody =
        "Teach mobile software development to software engineering students, built around industry practice " +
            "rather than coursework. Arranged partial free access to PL Coding's paid professional material for " +
            "the cohort."
    override val jobLongHornTitle = "Android Developer — LongHorn Logistics"
    override val jobLongHornBody =
        "Hired for native Android, then extended into internal process automation and software analysis to " +
            "reduce manual error across operations."
    override val jobUDevTitle = "Intern → Code Reviewer — U-Development Team"
    override val jobUDevBody =
        "Green Light ELD, a multi-module cross-platform app live on the App Store and Google Play. Reviewed for " +
            "performance, memory efficiency and architectural consistency."

    override val eduMscTitle = "MSc Telecommunication Engineering & Computer Science"
    override val eduBscTitle = "BSc Software Engineering"
    override val eduUniversity = "Turin Polytechnic University in Tashkent"

    override val articleThreadsTitle = "Collapsible chat threads in Compose"
    override val articleThreadsBody =
        "Drawing a reply tree that animates open and closed without measuring twice, and why the naive " +
            "recursion falls apart at depth four."
    override val articleColdStartTitle = "Cutting 60% off a cold start"
    override val articleColdStartBody =
        "A walkthrough of the profiling pass on a production app — what the trace actually showed, and which " +
            "three changes accounted for most of the win."
    override val articleSourceSetTitle = "One source set, three platforms"
    override val articleSourceSetBody =
        "What genuinely shares across Android, iOS and desktop in a Kotlin Multiplatform app — and the seams " +
            "where you still write platform code."
}
