package com.jamybailly.phosphor.generator

/** The six Phosphor weights: folder and file suffix in the npm package, object name in the library. */
enum class Weight(
    val folder: String,
    val suffix: String,
    val objectName: String,
) {
    Thin("thin", "-thin", "Thin"),
    Light("light", "-light", "Light"),
    Regular("regular", "", "Regular"),
    Bold("bold", "-bold", "Bold"),
    Fill("fill", "-fill", "Fill"),
    Duotone("duotone", "-duotone", "Duotone"),
    ;

    val packageName: String get() = "com.jamybailly.phosphor.$folder"
}
