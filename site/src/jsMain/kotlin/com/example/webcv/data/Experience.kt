package com.example.webcv.data

data class Job(
    val role: String,
    val org: String,
    val period: String,
    val text: String,
    val logo: Logo,
    val hasLetter: Boolean = false,
)

data class JobGroup(val title: String, val note: String, val jobs: List<Job>)

data class Degree(val period: String, val title: String, val text: String)

data class Certificate(
    val title: String,
    val issuer: String,
    val date: String,
    val logo: String,
    val facts: List<Pair<String, String>>,
    val image: String? = null,
    val skills: List<String> = emptyList(),
    val verifyUrl: String? = null,
)

val jobGroups = listOf(
    JobGroup(
        "Teaching", "Current university roles",
        listOf(
            Job(
                "Mobile engineering lecturer", "Millat Umidi University", "Since Sep 2026",
                "Teach mobile application development with a practical, industry-aligned focus, and arranged access to PL Coding’s professional material for students.",
                Logo("millat-umidi.png"),
            ),
            Job(
                "Mobile engineering lecturer", "Turin Polytechnic University in Tashkent", "Since Sep 2025",
                "Teach mobile software development to software engineering students, with professional learning material through a partnership with PL Coding.",
                Logo("ttpu.png"),
            ),
        ),
    ),
    JobGroup(
        "Contract engineering", "Scoped engagements, delivered end to end",
        listOf(
            Job(
                "Software engineer", "MASTERBEK LLC", "Contract · 2026",
                "Re-architected a health-monitoring app into modular clean architecture for 50,000+ users at peak, fixed critical security issues and made it up to 60% faster.",
                Logo("masterbek.png", background = "#1E3A8A"),
                hasLetter = true,
            ),
            Job(
                "Software engineer", "Korean Dental Clinic", "Contract · 2026",
                "Designed and built a cross-platform payroll system with fingerprint attendance on desktop and Android and fully automatic salary calculation.",
                Logo("korean-dental-clinic.png"),
            ),
            Job(
                "Full-stack developer", "Mintaccess.uz", "Contract · 2026",
                "Delivered an eSIM marketplace for 180+ countries: customer platform, admin panel, payments and provider integration with automated delivery.",
                Logo("mint.png"),
            ),
            Job(
                "Product designer", "Maxus Cloud Play", "Contract · 2026",
                "Defined the architecture and app skeleton for a game launcher and its web platform, and designed the core UI in Figma.",
                Logo("maxus-cloud.png"),
            ),
            Job(
                "Android developer and analyst", "LongHorn Logistics", "Contract · 2024",
                "Started on native Android, then automated internal processes and analysed software workflows to reduce human error.",
                Logo(mono = "LH", background = "#2A2540"),
            ),
        ),
    ),
    JobGroup(
        "Where it started", "First production team",
        listOf(
            Job(
                "Android developer, intern to code reviewer", "U-Development Team", "2023 — 2024",
                "Promoted from intern to code reviewer on Green Light ELD, a multi-module cross-platform app on the App Store and Google Play, reviewing for performance, memory and architecture.",
                Logo("u-development.png"),
            ),
        ),
    ),
)

/** The Masterbek recommendation, scanned in three languages. */
object Letter {
    const val QUOTE =
        "He picked up our tooling and conventions quickly, took ownership of the tasks assigned to him, and consistently delivered work to a professional standard."
    const val AUTHOR = "Bekhruz Otaev, Founder and CEO"
    const val SUBTITLE = "$AUTHOR, MASTERBEK LLC · 23 June 2026"
    val scans = listOf("English" to "letter-en.jpg", "O‘zbek" to "letter-uz.jpg", "Русский" to "letter-ru.jpg")
}

val degrees = listOf(
    Degree(
        "2024 — 2026", "MSc, Information and Communication Engineering · GPA 4.67",
        "Turin Polytechnic University in Tashkent. Software talking to ELD327 devices over OBD-II, and E-Drive, a cross-platform app that uses AI for data analysis.",
    ),
    Degree(
        "2020 — 2024", "BSc, Software Engineering · GPA 4.4",
        "Turin Polytechnic University in Tashkent. Among the top students by grades and project quality for 2–3 years of the program.",
    ),
)

val certificates = listOf(
    Certificate(
        "Senior App Development", "PL Coding", "Nov 2026", "pl-coding.png",
        facts = listOf("Issued" to "November 20, 2026", "Signed by" to "Philipp Lackner"),
        image = "cert-pl-coding.jpg",
        skills = listOf("Offline-first apps", "Authentication", "Background tasks", "Remote API communication", "Local databases", "Building custom UI"),
    ),
    Certificate(
        "Claude Code in Action", "Anthropic", "Mar 2026", "anthropic.png",
        facts = listOf("Issued" to "March 17, 2026", "Certificate" to "vk8mwp8pmbxs"),
        image = "cert-claude-code.jpg",
        verifyUrl = "https://verify.skilljar.com/c/vk8mwp8pmbxs",
    ),
    Certificate(
        "Google Play Store Listing", "Google Play Academy", "Feb 2026", "google.png",
        facts = listOf("Issued" to "February 21, 2026", "Valid through" to "February 21, 2029", "Certificate" to "175093305"),
        image = "cert-google-play.jpg",
    ),
    Certificate(
        "Android Developer", "TestDome", "Feb 2026", "testdome.png",
        facts = listOf("Issued" to "February 2026"),
        verifyUrl = "https://www.testdome.com/certificates/63c16d3c5443462bb711f7933d1084ab",
    ),
    Certificate(
        "Problem Solving (Basic)", "HackerRank", "Feb 2026", "hackerrank.png",
        facts = listOf("Issued" to "February 2026", "Credential" to "0566F49BAB2C"),
    ),
)
