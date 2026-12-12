package com.jamybailly.phosphor.showcase

import androidx.compose.ui.graphics.vector.ImageVector

/** The six Phosphor weights, in the order the showcase lists them. */
enum class Weight { Thin, Light, Regular, Bold, Fill, Duotone }

/** One icon of the catalog: its Kotlin name and its image in each weight. */
class CatalogIcon(
    val name: String,
    val image: (Weight) -> ImageVector,
)

/** Code to paste in a project to use [icon] in [weight], such as `PhosphorIcons.Regular.Star`. */
fun usageCode(
    icon: CatalogIcon,
    weight: Weight,
): String = "PhosphorIcons.${weight.name}.${icon.name}"
