package com.jamybailly.phosphor.generator

private const val ICONS_PER_PART = 100

/** Kotlin source of one icon in one weight: an extension property on `PhosphorIcons.<Weight>`, built once and cached. */
fun iconSource(
    weight: Weight,
    name: String,
    paths: List<SvgPath>,
    phosphorVersion: String,
): String {
    val args = paths.joinToString(",\n") { "        \"${it.data}\" to ${it.alpha}f" }
    return """
        |// Generated from @phosphor-icons/core $phosphorVersion (MIT, (c) Phosphor Icons). Do not edit.
        |package ${weight.packageName}
        |
        |import androidx.compose.ui.graphics.vector.ImageVector
        |import com.jamybailly.phosphor.PhosphorIcons
        |import com.jamybailly.phosphor.phosphorIcon
        |
        |public val PhosphorIcons.${weight.objectName}.$name: ImageVector
        |    get() = cache ?: phosphorIcon(
        |        "${weight.objectName}.$name",
        |$args,
        |    ).also { cache = it }
        |
        |private var cache: ImageVector? = null
        |
        """.trimMargin()
}

/** Showcase catalog: every icon with an accessor per weight, split in parts so no JVM method grows too large. */
fun catalogSource(
    names: List<String>,
    phosphorVersion: String,
): String {
    val parts = names.chunked(ICONS_PER_PART)
    val imports = Weight.entries.joinToString("\n") { "import ${it.packageName}.*" }
    val partFunctions =
        parts.withIndex().joinToString("\n") { (index, chunk) ->
            val entries =
                chunk.joinToString(",\n") { name ->
                    val branches =
                        Weight.entries.joinToString(
                            "\n",
                        ) { "            Weight.${it.name} -> PhosphorIcons.${it.objectName}.$name" }
                    "    CatalogIcon(\"$name\") { weight ->\n        when (weight) {\n$branches\n        }\n    }"
                }
            "private fun part$index(): List<CatalogIcon> = listOf(\n$entries,\n)\n"
        }
    return """
        |// Generated from @phosphor-icons/core $phosphorVersion (MIT, (c) Phosphor Icons). Do not edit.
        |package com.jamybailly.phosphor.showcase
        |
        |import com.jamybailly.phosphor.PhosphorIcons
        |$imports
        |
        |internal val catalog: List<CatalogIcon> by lazy {
        |    ${parts.indices.joinToString(" + ") { "part$it()" }}
        |}
        |
        |$partFunctions
        """.trimMargin()
}
