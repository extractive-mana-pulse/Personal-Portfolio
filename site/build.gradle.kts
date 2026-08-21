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
                link(rel = "stylesheet", href = "/styles/industry.css")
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
            implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation(project(":worker"))
        }
    }
}