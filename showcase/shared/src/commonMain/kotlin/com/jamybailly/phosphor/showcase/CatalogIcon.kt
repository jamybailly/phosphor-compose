package com.jamybailly.phosphor.showcase

import androidx.compose.ui.graphics.vector.ImageVector

/** The six Phosphor weights, in the order the showcase lists them. */
enum class Weight { Thin, Light, Regular, Bold, Fill, Duotone }

/** One icon of the catalog: its Kotlin name and its image in each weight. */
class CatalogIcon(
    val name: String,
    val image: (Weight) -> ImageVector,
)
