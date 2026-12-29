package com.example.webcv.components.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.webcv.components.Btn
import com.example.webcv.components.Mono
import com.example.webcv.components.copyToClipboard
import org.jetbrains.compose.web.dom.B
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Small
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private enum class Area(
    val label: String, val subtitle: String, val background: String, val color: String, val glyph: String,
    val rows: List<Pair<String, String>>,
) {
    LeetCode(
        "Leetcode", "Interview problems", "#FFD8E4", "#31111D", "</>",
        listOf("Problems by difficulty" to "Easy, medium and hard interview problems, each with an explanation and an optimal solution. Open the app to practise."),
    ),
    Codelabs(
        "Codelabs", "Learn Jetpack Compose", "#EADDFF", "#21005D", "{ }",
        listOf(
            "Master Modern UI with Compose" to "Build stunning article screens in half the time with Jetpack Compose's revolutionary approach",
            "Perfect Quadrants, Perfect UI" to "Unlock the secret to pixel-perfect layouts using Compose's powerful composition techniques",
            "Build a Tip Calculator That Impresses" to "Create an elegant, functional app that your friends will actually want to use at dinner",
            "Craft Your Digital Art Gallery" to "Transform your phone into a museum-quality exhibition space with this stunning art showcase app",
            "Interactive Lemonade Experience" to "From tree to glass: Create a delightful animated app that brings the joy of lemonade-making to life",
            "Productivity Powerhouse: Task Manager" to "Build the task manager app you've always wanted with clean UI, animations, and zero clutter",
        ),
    ),
    Blogs(
        "Blogs", "Android news", "#C4EED0", "#072711", "Aa",
        listOf("Android ecosystem news" to "Recent posts on trends and updates in Android development, loaded in the app."),
    ),
    Git(
        "Github commands", "Copy and go", "#D3E3FD", "#041E49", "\$_",
        listOf(
            "git init" to "Initialize a new Git repository.",
            "git clone <repository-url>" to "Clone an existing repository from a remote server.",
            "git add <file>" to "Stage changes to a file for the next commit.",
            "git commit -m \"commit message\"" to "Commit staged changes with a descriptive message.",
            "git status" to "Show the status of changes in the working directory.",
            "git push origin <branch>" to "Push local changes to the remote repository on the specified branch.",
            "git pull" to "Fetch and merge changes from the remote repository to the local branch.",
            "git branch" to "List all branches in the repository.",
            "git checkout <branch>" to "Switch to the specified branch.",
            "git merge <branch>" to "Merge changes from the specified branch into the current branch.",
            "git log" to "Show the commit history.",
            "git diff" to "Show changes between the working directory and the index.",
            "git stash" to "Save uncommitted changes temporarily.",
            "git remote -v" to "Show the remote repositories associated with the local repository.",
        ),
    ),
}

@Composable
internal fun AllInOneDemo(toaster: Toaster) {
    var area by remember { mutableStateOf<Area?>(null) }

    Div({ classes("d-app") }) {
        Div({ classes("d-scroll") }) {
            when (val open = area) {
                null -> {
                    Div({ classes("o-hello") }) {
                        Small { Text("Welcome back") }
                        B { Text("All In One") }
                    }
                    Div({ classes("o-areas") }) {
                        Area.entries.forEach {
                            Tile(it) { area = it }
                        }
                    }
                }
                else -> {
                    Div({ classes("d-top", "o-top") }) {
                        BackButton { area = null }
                        B { Text(open.label) }
                    }
                    open.rows.forEach { (title, text) -> Row(open, title, text, toaster) }
                }
            }
        }
    }
}

@Composable
private fun Tile(area: Area, onOpen: () -> Unit) = Div({ attr("style", "background:${area.background};color:${area.color}") }) {
    Btn(onClick = onOpen) {
        Mono(area.glyph)
        Span {
            B { Text(area.label) }
            Small { Text(area.subtitle) }
        }
    }
}

@Composable
private fun Row(area: Area, title: String, text: String, toaster: Toaster) {
    when (area) {
        Area.Git -> Btn("o-row", onClick = { copyToClipboard(title) { toaster.show("Copied: $title") } }) {
            Mono(title)
            Small { Text(text) }
        }
        Area.Codelabs -> Btn("o-row", onClick = { toaster.show("Opens the codelab in the app") }) {
            B { Text(title) }
            Small { Text(text) }
        }
        else -> Div({ classes("o-row") }) {
            B { Text(title) }
            Small { Text(text) }
        }
    }
}
