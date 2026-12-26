package com.example.webcv

import androidx.compose.runtime.Composable
import com.example.webcv.pages.NotFoundContent
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.core.App
import com.varabyte.kobweb.core.init.InitKobweb
import com.varabyte.kobweb.core.init.InitKobwebContext
import com.varabyte.kobweb.silk.SilkApp
import com.varabyte.kobweb.silk.init.InitSilk
import com.varabyte.kobweb.silk.init.InitSilkContext
import com.varabyte.kobweb.silk.init.registerStyleBase

/**
 * Silk injects its stylesheet at runtime, after the linked `site.css`, so it
 * would otherwise win the cascade on `body`. Re-declaring the design's ground
 * here puts the tokens in the last stylesheet rather than fighting it.
 */
@InitSilk
fun initStyles(ctx: InitSilkContext) {
    ctx.stylesheet.registerStyleBase("html, body") {
        Modifier.styleModifier {
            property("background-color", "var(--surface)")
            property("color", "var(--on-surface)")
            property("font-family", "var(--sans)")
            property("font-size", "16px")
            property("line-height", "1.5")
            property("margin", "0")
        }
    }
}

/** Anything the router cannot match renders the 404 screen. */
@InitKobweb
fun initRouting(ctx: InitKobwebContext) {
    ctx.router.setErrorHandler { NotFoundContent() }
}

@App
@Composable
fun AppEntry(content: @Composable () -> Unit) {
    SilkApp { content() }
}
