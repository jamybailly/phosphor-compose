package com.jamybailly.phosphor.generator

/** One `<path>` of a Phosphor SVG: its path data and its opacity (duotone backgrounds use 0.2). */
data class SvgPath(
    val data: String,
    val alpha: Float,
)

private val SVG_OPEN = Regex("""^<svg xmlns="http://www\.w3\.org/2000/svg" viewBox="0 0 256 256" fill="currentColor">""")
private val PATH = Regex("""<path d="([MmZzLlHhVvCcSsQqTtAa0-9.,\-\s]+)"(?: opacity="([0-9.]+)")?/>""")
private const val SVG_CLOSE = "</svg>"

/**
 * Parses a Phosphor SVG. The npm package is an untrusted input: anything other than the exact shape Phosphor ships (256
 * viewport, `currentColor` fill, `<path d>` with an optional opacity) is rejected instead of being guessed.
 */
fun parsePhosphorSvg(
    name: String,
    svg: String,
): List<SvgPath> {
    val text = svg.trim()
    val open = SVG_OPEN.find(text) ?: error("$name: unexpected <svg> header")
    require(text.endsWith(SVG_CLOSE)) { "$name: missing </svg>" }
    var body = text.substring(open.range.last + 1, text.length - SVG_CLOSE.length)
    val paths = mutableListOf<SvgPath>()
    while (body.isNotEmpty()) {
        val match = PATH.matchAt(body, 0) ?: error("$name: unexpected element: ${body.take(40)}")
        val alpha = match.groupValues[2].ifEmpty { "1" }.toFloat()
        require(alpha in 0f..1f) { "$name: opacity out of range" }
        paths += SvgPath(match.groupValues[1], alpha)
        body = body.substring(match.range.last + 1)
    }
    require(paths.isNotEmpty()) { "$name: no path" }
    return paths
}

/** `arrow-clockwise` → `ArrowClockwise`. */
fun kotlinName(kebab: String): String {
    require(Regex("[a-z][a-z0-9]*(-[a-z0-9]+)*").matches(kebab)) { "unexpected icon name: $kebab" }
    return kebab.split('-').joinToString("") { it.replaceFirstChar(Char::uppercaseChar) }
}
