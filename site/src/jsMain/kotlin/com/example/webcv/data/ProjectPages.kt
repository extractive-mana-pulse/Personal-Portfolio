package com.example.webcv.data

/** A screenshot under `/img`. [wide] ones come from a tablet. */
data class Shot(val caption: String, val image: String, val wide: Boolean = false)

/** The playable phone on a project page. */
enum class Demo { QrCraft, RichText, ChatThread, LazyPizza, AllInOne }

/**
 * A project from "More of my work": a card on the home page and a page of its own.
 * Pages without a [demo] show [glance] in its place.
 */
data class ProjectPage(
    /** The last part of the page's address; also listed for export in build.gradle.kts. */
    val slug: String,
    val title: String,
    /** The one-line description on the card. */
    val card: String,
    val logo: Logo,
    val kind: String,
    val tagline: String,
    val links: List<Link> = emptyList(),
    /** Shown on the card in place of links when there are none. */
    val note: String = "",
    val facts: List<Pair<String, String>>,
    val about: List<String>,
    val featuresTitle: String = "What it does",
    val features: List<Pair<String, String>>,
    val stack: List<String>,
    val architecture: String? = null,
    val shots: List<Shot> = emptyList(),
    val video: Link? = null,
    val learned: List<String> = emptyList(),
    val demo: Demo? = null,
    val demoNote: String = "",
    val glance: List<String> = emptyList(),
) {
    val path get() = "/projects/$slug"
}

private fun recording(readme: String, note: String) = Link(note, "${Site.GITHUB}/$readme", Logo("github.svg", inset = true))

val projectPages = listOf(
    ProjectPage(
        slug = "green-light-eld",
        title = "Green Light ELD",
        card = "Code review · fleet logging app",
        logo = Logo("green-light.png"),
        kind = "Code review · fleet logging app",
        tagline = "An electronic logging device app for truck drivers, live on the App Store and Google Play. I joined as an intern and was promoted to code reviewer.",
        links = listOf(
            Link("App Store", "https://apps.apple.com/us/app/green-light-eld/id6447497093", Logo("appstore.svg", inset = true)),
            Link("Google Play", "https://play.google.com/store/search?q=green%20light%20eld&c=apps&hl=en", Logo("google-play.svg", inset = true)),
            Link("Website", "https://greenlighteld.com/", Logo("green-light.png")),
        ),
        facts = listOf(
            "Team" to "U-Development Team",
            "Role" to "Intern, then code reviewer",
            "When" to "2023 to 2024",
            "Platforms" to "Android and iOS",
        ),
        about = listOf(
            "Green Light ELD is a multi-module, cross-platform app that truck drivers use to log their hours. It is live on the App Store and Google Play.",
            "I started as an intern on the Android side and was promoted to code reviewer. My reviews focused on performance, memory use and architecture, to keep the app stable and easy to maintain.",
        ),
        featuresTitle = "What I reviewed for",
        features = listOf(
            "Performance" to "Slow paths and wasted work on the main thread.",
            "Memory" to "Leaks and objects kept alive longer than needed.",
            "Architecture" to "Module boundaries and the direction of dependencies.",
            "Maintainability" to "Code the next person can read and change safely.",
        ),
        stack = listOf("Kotlin", "Android SDK", "Multi-module", "Code review"),
        glance = listOf(
            "Live on the App Store and Google Play",
            "Promoted from intern to code reviewer",
            "Reviews for performance, memory and architecture",
        ),
    ),
    ProjectPage(
        slug = "maxus-cloud-play",
        title = "Maxus Cloud Play",
        card = "Figma · game launcher and web UI",
        logo = Logo("maxus-cloud.png"),
        kind = "Product design · game launcher and web UI",
        tagline = "A cloud gaming launcher and its web platform. I defined the architecture and app skeleton, and designed the core UI in Figma.",
        links = listOf(
            Link("maxsuscloud.uz", "https://maxsuscloud.uz/", Logo("maxus-cloud.png")),
            Link("Figma", MAXUS_FIGMA, Logo("figma.png")),
        ),
        facts = listOf(
            "Client" to "Maxus Cloud Play",
            "Role" to "Product designer",
            "When" to "June 2026",
            "Tools" to "Figma",
        ),
        about = listOf(
            "Maxus Cloud Play needed a game launcher and a web platform to go with it. I defined the architecture and the app skeleton, then designed the core screens in Figma.",
            "The Figma file is open to view, so you can see the screens and components as I left them.",
        ),
        featuresTitle = "What I delivered",
        features = listOf(
            "Architecture" to "How the launcher and the web platform fit together.",
            "App skeleton" to "The structure the team builds the screens into.",
            "Core UI" to "The main screens, designed in Figma.",
            "Handoff" to "A file the developers can build from.",
        ),
        stack = listOf("Figma", "Product design", "Architecture"),
        glance = listOf("Launcher and web platform", "Architecture and app skeleton", "Core UI designed in Figma"),
    ),
    ProjectPage(
        slug = "qrcraft",
        title = "QrCraft",
        card = "Android · QR scanner and generator",
        logo = Logo("qr-craft.png"),
        kind = "Android · PL Coding Campus challenge",
        tagline = "A camera-first QR code app: scan a code in real time, see what it holds, or create your own in six formats.",
        links = listOf(github("Qr-Craft")),
        facts = listOf(
            "Built for" to "Mobile Dev Campus monthly challenge",
            "Platform" to "Android phones and tablets",
            "Year" to "2025",
        ),
        about = listOf(
            "QrCraft is a camera-first QR code scanner built for the Mobile Dev Campus monthly challenge by Philipp Lackner. The goal was a fast, smooth scanning experience with layouts that adapt to phones and larger screens.",
            "It asks for the camera on launch, detects codes in real time with ML Kit, recognises what kind of content a code holds, and lets you create codes for text, links, contacts, phone numbers, locations and Wi-Fi.",
        ),
        features = listOf(
            "Real-time scanning" to "Live camera preview with a scanning frame, and detection with Google ML Kit.",
            "Type recognition" to "The result screen knows a link from a contact or a Wi-Fi network.",
            "Long text" to "Show more and Show less for long content, plus Share and Copy.",
            "Six creators" to "Text, Link, Contact, Phone number, Geolocation and Wi-Fi.",
            "Permission flow" to "Asks on launch, explains in a dialog if denied, confirms with a snackbar.",
            "Adaptive layouts" to "Phone and tablet layouts built to the Figma mockups.",
        ),
        stack = listOf("Jetpack Compose", "MVI", "Multi-module", "Compose Navigation", "Koin", "ML Kit", "Room", "Material 3"),
        architecture = "Feature modules split into data, domain and presentation, with Gradle convention plugins in build-logic.",
        shots = listOf(
            Shot("Camera permission", "qr-shot-permission.jpg"),
            Shot("Scanning", "qr-shot-scan.jpg"),
            Shot("Scan result", "qr-shot-result.jpg"),
            Shot("Create QR", "qr-shot-create.jpg"),
        ),
        video = recording("Qr-Craft#-demo", "The demo video is in the project README on GitHub."),
        learned = listOf(
            "Adaptive layouts for different screen sizes.",
            "Wiring camera APIs to real-time QR detection.",
            "Detecting the type of content so the result screen can help the user.",
        ),
        demo = Demo.QrCraft,
        demoNote = "A small interactive version made for this page. There is no camera here, so pick a sample code to scan.",
    ),
    ProjectPage(
        slug = "rich-text-editor",
        title = "Rich Text Editor",
        card = "Android · Compose editor",
        logo = Logo("rich-text-editor.png"),
        kind = "Android · open-source Compose editor",
        tagline = "A lightweight rich text editor for Android in pure Kotlin, with no third-party libraries and a Material 3 Expressive toolbar.",
        links = listOf(github("RichTextEditor")),
        facts = listOf("Type" to "Open source", "Platform" to "Android, min SDK 21", "Year" to "2026"),
        about = listOf(
            "A rich text editor for Android written in pure Kotlin, with no libraries. It gives real-time formatting from a floating toolbar, a font and size picker, and colour support.",
            "The primary toolbar keeps the common actions in reach. A second row expands for font family, size, strikethrough and a one-tap reset.",
        ),
        features = listOf(
            "Text formatting" to "Bold, Italic and Underline toggles on the toolbar.",
            "Font family" to "Switch fonts from a dropdown picker.",
            "Font size" to "Small, Medium and Large.",
            "Text colour" to "Apply a colour to the selected text.",
            "Strikethrough" to "Mark text as struck through.",
            "Reset" to "Clear every style from the selection in one tap.",
        ),
        stack = listOf("Kotlin", "Jetpack Compose", "Material 3 Expressive", "No third-party libraries"),
        video = recording("RichTextEditor#demo", "The demo video and screenshots are in the project README on GitHub."),
        demo = Demo.RichText,
        demoNote = "This editor works: select some text and use the toolbar. Tap the three dots for fonts, sizes and reset.",
    ),
    ProjectPage(
        slug = "collapsible-chat-thread",
        title = "Collapsible Chat Thread",
        card = "Android · Compose component",
        logo = Logo("chat-thread.jpg"),
        kind = "Android · Compose component",
        tagline = "A Jetpack Compose component that folds the replies of a chat thread into one row and opens them on tap.",
        links = listOf(github("Collapsible-Chat-Thread")),
        facts = listOf("Type" to "UI component", "Platform" to "Android"),
        about = listOf(
            "Long threads push the rest of a conversation off screen. This component folds a thread’s replies into a single row with the repliers’ avatars and a count, and expands them with an animation when tapped.",
        ),
        features = listOf(
            "Fold and expand" to "Replies collapse into one row and open on tap.",
            "Who replied" to "Stacked avatars show who is in the thread.",
            "Animated" to "The thread opens and closes smoothly.",
        ),
        stack = listOf("Kotlin", "Jetpack Compose", "Animation"),
        demo = Demo.ChatThread,
        demoNote = "Tap the replies row to open the thread, and send a reply of your own.",
    ),
    ProjectPage(
        slug = "lazy-pizza",
        title = "Lazy Pizza",
        card = "Android · food ordering app",
        logo = Logo("lazy-pizza.png"),
        kind = "Android · team project, PL Coding Campus",
        tagline = "A pizza delivery app built by three developers from the Mobile Dev Campus community over four milestones.",
        links = listOf(github("LazyPizza")),
        facts = listOf(
            "Team" to "Three developers",
            "Built" to "October 1 to November 29",
            "Backend" to "Firebase and Cloudinary",
        ),
        about = listOf(
            "Lazy Pizza is an online pizza delivery app built for the Mobile Dev Campus monthly challenge, together with @galahseno and @icdominguez. It shipped in four milestones, one every two weeks.",
            "You can browse the menu, add extra toppings, manage a cart, check out with a pickup time and a comment, and see every order you have placed. Orders are stored in Firebase and images are hosted on Cloudinary.",
        ),
        features = listOf(
            "Menu" to "Pizzas, drinks, sauces and ice cream, with search.",
            "Extra toppings" to "Add toppings and see the price update.",
            "Cart" to "Change quantities and get suggested add-ons.",
            "Checkout" to "Pick the earliest time or schedule one, and add a comment.",
            "Order history" to "Every order the user has placed, from Firebase.",
            "Custom navigation" to "A navigation bar and rail built to match the Figma files.",
        ),
        stack = listOf("Jetpack Compose", "MVI", "Multi-module", "Koin", "Ktor", "Room", "Firebase Firestore", "DataStore", "GitHub Actions"),
        architecture = "A GitHub Actions workflow builds an APK and a release for every version tag.",
        shots = listOf(
            Shot("Menu", "pizza-shot-menu.jpg"),
            Shot("Product detail", "pizza-shot-detail.jpg"),
            Shot("Cart", "pizza-shot-cart.jpg"),
            Shot("Checkout", "pizza-shot-checkout.jpg"),
            Shot("Order history", "pizza-shot-history.jpg"),
            Shot("Login", "pizza-shot-login.jpg"),
            Shot("Tablet menu", "pizza-shot-tablet.jpg", wide = true),
        ),
        video = recording("LazyPizza#-demo", "The demo video is in the project README on GitHub."),
        demo = Demo.LazyPizza,
        demoNote = "Browse, add toppings, fill the cart and place an order. Prices come from the app’s screenshots; nothing is really ordered.",
    ),
    ProjectPage(
        slug = "all-in-one",
        title = "All In One",
        card = "Android · multi-feature app",
        logo = Logo(mono = "A1", background = "#7F52FF"),
        kind = "Android · learning platform",
        tagline = "A learning app for Android developers: Compose codelabs, interview problems, PL Coding challenges, blogs and Git commands in one place.",
        links = listOf(github("All-In-One")),
        facts = listOf("Type" to "Personal project", "Platform" to "Android", "Modules" to "Over 40 Gradle modules"),
        about = listOf(
            "All In One is a learning platform for Android developers and people starting with algorithms. It brings Compose learning and interview practice into one app.",
            "It has four main areas: Codelabs, a structured path through Jetpack Compose redesigned from the official material; LeetCode challenges grouped by difficulty with explanations; PL Coding Campus challenges; and blogs on the Android ecosystem.",
        ),
        features = listOf(
            "Codelabs" to "A Compose learning path with a custom interface.",
            "LeetCode" to "Common interview problems by difficulty, with solutions.",
            "PL Coding challenges" to "A preview of what the Campus builds.",
            "Blogs" to "Recent posts from the Android world.",
            "Home screen widgets" to "Built with Jetpack Glance.",
            "Sign in" to "Google sign-in through Credential Manager and Firebase Auth.",
        ),
        stack = listOf("Jetpack Compose", "XML layouts", "Hilt", "Retrofit", "OkHttp", "Room", "Paging", "WorkManager", "Glance", "Firebase", "Lottie"),
        architecture = "Every feature is a module with data, domain and presentation layers, wired together by Gradle convention plugins.",
        video = recording("All-In-One#-demo", "The phone demo video is in the project README on GitHub."),
        demo = Demo.AllInOne,
        demoNote = "Tap Codelabs or Git commands. The titles and commands come from the app’s own data files.",
    ),
    ProjectPage(
        slug = "e-drive",
        title = "E-Drive",
        card = "MSc project · cross-platform, AI analysis",
        logo = Logo(mono = "ED", background = "#A10DB8"),
        kind = "MSc project · cross-platform, AI analysis",
        tagline = "A cross-platform application from my master’s studies that explores AI to analyse data and give useful insights.",
        note = "University project",
        facts = listOf(
            "Where" to "Turin Polytechnic University in Tashkent",
            "Programme" to "MSc, Information and Communication Engineering",
            "When" to "2024 to 2026",
        ),
        about = listOf(
            "E-Drive is one of the industry-oriented projects from my MSc. I designed and developed it as a cross-platform application, and explored AI integration to analyse data and deliver insights.",
            "My MSc work also covered software that talks to hardware through ELD327 devices and the OBD-II protocol, with a focus on cross-platform compatibility and the end-user experience.",
        ),
        featuresTitle = "Focus areas",
        features = listOf(
            "Cross-platform" to "One application across platforms.",
            "AI analysis" to "Using AI to turn data into insights.",
            "Hardware link" to "MSc work with ELD327 devices and OBD-II.",
        ),
        stack = listOf("Kotlin Multiplatform", "AI integration", "OBD-II"),
        glance = listOf("Part of my MSc at TTPU", "Cross-platform application", "AI-driven data analysis"),
    ),
)
