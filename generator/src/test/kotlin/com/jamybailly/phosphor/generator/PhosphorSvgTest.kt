package com.jamybailly.phosphor.generator

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class PhosphorSvgTest {
    private fun fixture(name: String) = javaClass.getResource("/fixtures/$name")!!.readText()

    @Test
    fun `regular icon has one opaque path equal to the svg`() {
        val svg = fixture("star.svg")
        val paths = parsePhosphorSvg("star", svg)
        assertEquals(1, paths.size)
        assertEquals(1f, paths[0].alpha)
        assertTrue(svg.contains("d=\"${paths[0].data}\""))
    }

    @Test
    fun `duotone icon keeps the background opacity and path order`() {
        val paths = parsePhosphorSvg("star-duotone", fixture("star-duotone.svg"))
        assertEquals(listOf(0.2f, 1f), paths.map { it.alpha })
    }

    @Test
    fun `anything else than phosphor paths is rejected`() {
        val header = """<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 256 256" fill="currentColor">"""
        assertFailsWith<IllegalStateException> { parsePhosphorSvg("x", "$header<script>alert(1)</script></svg>") }
        assertFailsWith<IllegalStateException> { parsePhosphorSvg("x", "$header<path d=\"M0 0\" onload=\"x\"/></svg>") }
        assertFailsWith<IllegalStateException> { parsePhosphorSvg("x", "<svg viewBox=\"0 0 24 24\"><path d=\"M0 0\"/></svg>") }
        assertFailsWith<IllegalArgumentException> { parsePhosphorSvg("x", "$header</svg>") }
    }

    @Test
    fun `kebab names become pascal case kotlin names`() {
        assertEquals("ArrowClockwise", kotlinName("arrow-clockwise"))
        assertEquals("X", kotlinName("x"))
        assertFailsWith<IllegalArgumentException> { kotlinName("../evil") }
    }

    @Test
    fun `generated source declares the property and every path`() {
        val paths = parsePhosphorSvg("star-duotone", fixture("star-duotone.svg"))
        val source = iconSource(Weight.Duotone, "Star", paths, "2.1.1")
        assertTrue(source.contains("public val PhosphorIcons.Duotone.Star: ImageVector"))
        paths.forEach { assertTrue(source.contains("\"${it.data}\" to ${it.alpha}f")) }
    }
}
