package com.jamybailly.phosphor.showcase

import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.jetbrains.skia.Image

// Window and dock/taskbar icon when run from Gradle; the packages use the icons in showcase/branding.
private val appIcon =
    Image.makeFromEncoded(object {}.javaClass.getResourceAsStream("/app-icon.png")!!.readBytes()).toComposeImageBitmap()

fun main() =
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Phosphor showcase",
            icon = BitmapPainter(appIcon),
            state = rememberWindowState(width = 1100.dp, height = 800.dp),
        ) { ShowcaseApp() }
    }
