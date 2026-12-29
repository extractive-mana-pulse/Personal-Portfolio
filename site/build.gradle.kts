import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link
import kotlinx.html.meta
import kotlinx.html.script
import kotlinx.html.unsafe

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
}

group = "com.example.webcv"
version = "1.0-SNAPSHOT"

kobweb {
    app {
        export {
            // The project pages share one dynamic route, which the export cannot enumerate.
            // Keep in sync with the slugs in data/ProjectPages.kt.
            listOf(
                "green-light-eld", "maxus-cloud-play", "qrcraft", "rich-text-editor",
                "collapsible-chat-thread", "lazy-pizza", "all-in-one", "e-drive",
            ).forEach { addExtraRoute("/projects/$it", "projects/$it.html") }
        }
        index {
            faviconPath.set("/icons/favicon.svg")
            // Local on purpose: a script-level val cannot be stored in the configuration cache.
            val siteDescription =
                "Kotlin Multiplatform developer in Tashkent. I build apps that run on Android, iOS, desktop and the web from one Kotlin codebase."
            description.set(siteDescription)

            head.add {
                // Restores a saved light theme before first paint, so the page never flashes dark.
                script {
                    unsafe { +"try{if(localStorage.getItem('theme')==='light')document.documentElement.classList.add('light')}catch(e){}" }
                }
                link(rel = "preconnect", href = "https://fonts.googleapis.com")
                link(rel = "preconnect", href = "https://fonts.gstatic.com") {
                    attributes["crossorigin"] = ""
                }
                link(
                    href = "https://fonts.googleapis.com/css2?family=IBM+Plex+Mono:wght@400;500&family=IBM+Plex+Sans:wght@400;500;600;700&display=swap",
                    rel = "stylesheet"
                )
                // `basePath` is Kobweb's own accessor for site.basePath in conf.yaml
                // (trailing slash included). Kobweb prefixes the paths it owns — the
                // favicon and script — but not links added here by hand.
                link(rel = "stylesheet", href = "${basePath}styles/site.css")

                // Link previews need absolute URLs.
                val siteUrl = "https://extractive-mana-pulse.github.io/Personal-Portfolio/"
                mapOf(
                    "og:type" to "website",
                    "og:url" to siteUrl,
                    "og:title" to "Mukhammadamin Salokhiddinov · Kotlin Multiplatform developer",
                    "og:description" to siteDescription,
                    "og:image" to "${siteUrl}img/portrait.jpg",
                ).forEach { (property, value) ->
                    meta(content = value) { attributes["property"] = property }
                }
            }
        }
    }
}

kotlin {
    configAsKobwebApplication("webcv")

    sourceSets {
        jsMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.html.core)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
            implementation(libs.kobwebx.markdown)
            implementation(project(":worker"))
        }
    }
}