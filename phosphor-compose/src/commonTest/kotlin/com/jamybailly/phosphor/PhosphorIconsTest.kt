package com.jamybailly.phosphor

import androidx.compose.ui.graphics.vector.VectorPath
import com.jamybailly.phosphor.duotone.Star
import com.jamybailly.phosphor.regular.Star
import com.jamybailly.phosphor.regular.X
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class PhosphorIconsTest {
    @Test
    fun regularIconIsOneOpaquePathOnThePhosphorGrid() {
        val icon = PhosphorIcons.Regular.Star
        assertEquals(256f, icon.viewportWidth)
        assertEquals(256f, icon.viewportHeight)
        assertEquals("Phosphor.Regular.Star", icon.name)
        val paths = icon.root.filterIsInstance<VectorPath>()
        assertEquals(listOf(1f), paths.map { it.fillAlpha })
    }

    @Test
    fun duotoneIconKeepsItsTranslucentBackground() {
        val paths =
            PhosphorIcons.Duotone.Star.root
                .filterIsInstance<VectorPath>()
        assertEquals(listOf(0.2f, 1f), paths.map { it.fillAlpha })
    }

    @Test
    fun iconsAreBuiltOnceAndCached() {
        assertSame(PhosphorIcons.Regular.X, PhosphorIcons.Regular.X)
    }
}
