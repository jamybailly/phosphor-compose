package com.jamybailly.phosphor.showcase

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.use
import kotlin.test.Test
import kotlin.test.assertNotEquals

/** The top-right button switches the theme: the background colour changes after a click. */
class ThemeToggleTest {
    @OptIn(ExperimentalComposeUiApi::class)
    @Test
    fun clickSwitchesTheme() {
        ImageComposeScene(width = 1100, height = 800).use { scene ->
            scene.setContent { ShowcaseApp() }
            val before = scene.render(0).peekPixels()!!.getColor(4, 796)
            val button = Offset(1100f - 16f - 24f, 16f + 24f)
            scene.sendPointerEvent(PointerEventType.Move, button)
            scene.sendPointerEvent(PointerEventType.Press, button)
            scene.sendPointerEvent(PointerEventType.Release, button)
            val after = scene.render(1_000_000_000).peekPixels()!!.getColor(4, 796)
            assertNotEquals(before, after, "background colour should change")
        }
    }
}
