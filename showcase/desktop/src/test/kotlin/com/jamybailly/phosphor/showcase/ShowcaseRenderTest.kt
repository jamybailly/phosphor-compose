package com.jamybailly.phosphor.showcase

import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.use
import org.jetbrains.skia.EncodedImageFormat
import java.io.File
import kotlin.test.Test
import kotlin.test.assertTrue

/** Renders the showcase off screen, so a build checks that every icon of the first screen draws. Image in build/showcase.png. */
class ShowcaseRenderTest {
    @Test
    fun showcaseRenders() {
        val image =
            ImageComposeScene(width = 1100, height = 800).use { scene ->
                scene.setContent { ShowcaseApp() }
                scene.render()
            }
        val png = image.encodeToData(EncodedImageFormat.PNG)!!.bytes
        File("build/showcase.png").writeBytes(png)
        assertTrue(png.isNotEmpty())
    }
}
