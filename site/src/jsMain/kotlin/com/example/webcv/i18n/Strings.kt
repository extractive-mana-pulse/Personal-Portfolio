package com.example.webcv.i18n

/**
 * Every user-facing string on the site. One implementation per [Language]; no
 * literal copy lives in a composable, so adding a locale means adding one file.
 *
 * Properties that take an argument are functions — pluralisation and word order
 * differ per language, so the formatting has to happen inside the translation.
 */
interface Strings {

    // ── brand ────────────────────────────────────────────────────────────────
    val brandFull: String get() = "Mukhammadamin Salokhiddinov"
    val brandShort: String get() = "Salokhiddinov"
    val brandMark: String get() = "MS"

    // ── navigation ───────────────────────────────────────────────────────────
    val navHome: String
    val navWork: String
    val navResume: String
    val navWriting: String
    val navContact: String
    val hireMe: String
    val openMenu: String
    val closeMenu: String
    val languageLabel: String

    // ── footer ───────────────────────────────────────────────────────────────
    fun copyright(year: Int): String
    val linkGithub: String get() = "GitHub"
    val linkLinkedin: String get() = "LinkedIn"
    val linkMedium: String get() = "Medium"
    val linkEmail: String

    // ── home ─────────────────────────────────────────────────────────────────
    val homeKicker: String
    val homeKickerShort: String
    val homeLede: String
    val homeViewWork: String
    val homeViewResume: String
    val statExperience: String
    val statExperienceValue: String
    val statStack: String
    val statStackValue: String
    val statBasedIn: String
    val statBasedInValue: String
    val statBasedInValueShort: String
    val statStatus: String
    val statStatusValue: String
    val bulletBuilding: String
    val bulletCollaborate: String
    /** Split so the trailing "contact form" can be a link. */
    val bulletQuestionsPrefix: String
    val bulletQuestionsLink: String
    val selectedWork: String
    fun allProjects(count: Int): String
    val allProjectsShort: String

    // ── work ─────────────────────────────────────────────────────────────────
    fun workKicker(count: Int): String
    val workTitle: String
    val workLede: String
    val filterAll: String
    val filterApps: String
    val filterLibraries: String
    val filterLibrariesShort: String
    val filterMultiplatform: String
    val filterMultiplatformShort: String
    val workEmpty: String

    // ── project detail ───────────────────────────────────────────────────────
    val projectSource: String
    val projectLiveBuild: String
    val projectWhatItIs: String
    val projectNotes: String
    val projectSpecification: String
    val specType: String
    val specTargets: String
    val specLanguage: String
    val specUi: String
    val specNetwork: String
    val specStorage: String
    val specYear: String
    val specStatus: String
    val statusActive: String
    val previous: String
    val next: String
    val linkRepository: String
    val linkGist: String

    // ── résumé ───────────────────────────────────────────────────────────────
    val resumeUpdated: String
    val resumeTitle: String
    val resumeDownloadPdf: String
    val resumeExperience: String
    val resumeEducation: String
    val resumeToolset: String
    val resumeLanguages: String
    val resumeLanguageUzbek: String
    val resumeLanguageRussian: String
    val resumeLanguageEnglish: String
    val periodPresent: String
    val periodOneMonth: String

    // ── writing ──────────────────────────────────────────────────────────────
    val writingKicker: String
    val writingTitle: String
    val writingLede: String
    val writingFollow: String
    val writingOlder: String
    fun minuteRead(minutes: Int): String
    fun month(index: Int): String

    // ── contact ──────────────────────────────────────────────────────────────
    val contactKicker: String
    val contactTitle: String
    val contactLede: String
    val fieldName: String
    val fieldNamePlaceholder: String
    val fieldEmail: String
    val fieldEmailPlaceholder: String
    val fieldMessage: String
    val fieldMessagePlaceholder: String
    val contactSend: String
    val contactMailNote: String
    val contactInvalidEmail: String
    val contactLabelEmail: String
    val contactLabelLocation: String
    val contactLabelAvailability: String
    val contactLocationValue: String
    val availFullTime: String
    val availContract: String
    val availRelocation: String

    // ── 404 ──────────────────────────────────────────────────────────────────
    val notFoundKicker: String
    val notFoundTitle: String
    val notFoundBody: String
    val notFoundBackToWork: String
    val notFoundHome: String

    // ── project kickers ──────────────────────────────────────────────────────
    val tagLibrary: String
    val tagDesktop: String

    val kickerMultiplatform: String
    val kickerComposeLibrary: String
    val kickerUiComponent: String
    val kickerAndroidApp: String

    // ── project copy ─────────────────────────────────────────────────────────
    val bookAppSummary: String
    val bookAppAboutOne: String
    val bookAppAboutTwo: String
    val bookAppNotes: List<String>

    val richTextSummary: String
    val richTextAboutOne: String
    val richTextAboutTwo: String
    val richTextNotes: List<String>

    val chatThreadSummary: String
    val chatThreadAboutOne: String
    val chatThreadAboutTwo: String
    val chatThreadNotes: List<String>

    val qrCraftSummary: String
    val qrCraftAboutOne: String
    val qrCraftAboutTwo: String
    val qrCraftNotes: List<String>

    val noteMarkSummary: String
    val noteMarkAboutOne: String
    val noteMarkAboutTwo: String
    val noteMarkNotes: List<String>

    val lazyPizzaSummary: String
    val lazyPizzaAboutOne: String
    val lazyPizzaAboutTwo: String
    val lazyPizzaNotes: List<String>

    val allInOneSummary: String
    val allInOneAboutOne: String
    val allInOneAboutTwo: String
    val allInOneNotes: List<String>

    // ── spec values that carry meaning rather than a product name ─────────────
    val specMultiplatformApp: String
    val specAndroidApp: String
    val specComposeLibrary: String
    val specUiComponent: String
    val specTargetsAndroidOnly: String
    val specTargetsAll: String

    // ── résumé entries ───────────────────────────────────────────────────────
    val jobMasterbekTitle: String
    val jobMasterbekBody: String
    val jobTtpuTitle: String
    val jobTtpuBody: String
    val jobLongHornTitle: String
    val jobLongHornBody: String
    val jobUDevTitle: String
    val jobUDevBody: String

    val eduMscTitle: String
    val eduBscTitle: String
    val eduUniversity: String

    // ── articles ─────────────────────────────────────────────────────────────
    val articleThreadsTitle: String
    val articleThreadsBody: String
    val articleColdStartTitle: String
    val articleColdStartBody: String
    val articleSourceSetTitle: String
    val articleSourceSetBody: String
}
