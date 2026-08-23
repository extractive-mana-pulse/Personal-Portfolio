import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link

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
        index {
            faviconPath.set("/icons/favicon.svg")
            description.set("Mukhammadamin Salokhiddinov — Android engineer working in Kotlin and Compose.")

            head.add {
                link(rel = "preconnect", href = "https://fonts.googleapis.com")
                link(rel = "preconnect", href = "https://fonts.gstatic.com") {
                    attributes["crossorigin"] = ""
                }
                // Industry design system typography: Barlow (body) + Barlow Condensed (headings).
                link(
                    href = "https://fonts.googleapis.com/css2?family=Barlow:wght@400;500;700&family=Barlow+Condensed:wght@400;600&display=swap",
                    rel = "stylesheet"
                )
                // `basePath` is Kobweb's own accessor for site.basePath in conf.yaml
                // (trailing slash included). Kobweb prefixes the paths it owns — the
                // favicon and script — but not links added here by hand.
                link(rel = "stylesheet", href = "${basePath}styles/industry.css")
            }
        }

        export {
            // A static export can only enumerate concrete routes, so the
            // `/work/{slug}` pages have to be named. Without this a deep link
            // to a project 404s at the host before the app ever boots.
            // Keep in sync with `projects` in data/Projects.kt.
            listOf(
                "book-app",
                "rich-text-editor",
                "collapsible-chat-thread",
                "qr-craft",
                "notemark",
                "lazy-pizza",
                "all-in-one",
            ).forEach { slug -> addExtraRoute("/work/$slug") }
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
            implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation(project(":worker"))
        }
    }
}