package com.jamybailly.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/** Phosphor draws on a 256 × 256 grid; icons default to 24 dp, the usual Compose icon size. */
private const val VIEWPORT = 256f
private const val DEFAULT_SIZE = 24

/**
 * Builds one icon from its SVG paths (path data to opacity). Black fill: `Icon` and `Image` tint it with their colour.
 * Called by the generated properties, which cache the result.
 */
internal fun phosphorIcon(
    name: String,
    vararg paths: Pair<String, Float>,
): ImageVector =
    ImageVector
        .Builder(
            name = "Phosphor.$name",
            defaultWidth = DEFAULT_SIZE.dp,
            defaultHeight = DEFAULT_SIZE.dp,
            viewportWidth = VIEWPORT,
            viewportHeight = VIEWPORT,
        ).apply {
            for ((data, alpha) in paths) {
                addPath(pathData = addPathNodes(data), fill = SolidColor(Color.Black), fillAlpha = alpha)
            }
        }.build()
