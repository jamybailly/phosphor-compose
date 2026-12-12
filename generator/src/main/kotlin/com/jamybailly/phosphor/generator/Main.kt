package com.jamybailly.phosphor.generator

import java.io.File

/**
 * Usage: `generator <assets dir of @phosphor-icons/core> <phosphor version> <library generated dir> <showcase generated dir>`.
 * Wipes and rewrites both generated directories.
 */
fun main(args: Array<String>) {
    require(args.size == 4) { "usage: generator <assets> <version> <library out> <showcase out>" }
    generate(assets = File(args[0]), version = args[1], libraryOut = File(args[2]), showcaseOut = File(args[3]))
}

fun generate(
    assets: File,
    version: String,
    libraryOut: File,
    showcaseOut: File,
) {
    val names =
        File(assets, Weight.Regular.folder).listFiles { f -> f.extension == "svg" }!!.map { it.nameWithoutExtension }.sorted()
    require(names.isNotEmpty()) { "no icon in ${assets.path}" }
    libraryOut.deleteRecursively()
    showcaseOut.deleteRecursively()
    val kotlinNames = names.map(::kotlinName)
    require(kotlinNames.toSet().size == kotlinNames.size) { "two icons map to the same Kotlin name" }
    for (weight in Weight.entries) {
        val dir = File(libraryOut, weight.packageName.replace('.', '/')).apply { mkdirs() }
        names.zip(kotlinNames).forEach { (kebab, name) ->
            val svg = File(assets, "${weight.folder}/$kebab${weight.suffix}.svg")
            require(svg.isFile) { "missing ${svg.path}" }
            val paths = parsePhosphorSvg("${weight.folder}/$kebab", svg.readText())
            File(dir, "$name.kt").writeText(iconSource(weight, name, paths, version))
        }
    }
    File(showcaseOut, "com/jamybailly/phosphor/showcase")
        .apply { mkdirs() }
        .resolve("Catalog.kt")
        .writeText(catalogSource(kotlinNames, version))
    println("Generated ${names.size} icons x ${Weight.entries.size} weights from Phosphor $version")
}
