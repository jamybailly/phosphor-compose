// Init script for scripts/update-verification-metadata.sh: also resolves the Compose desktop, Skiko, Kotlin/Native and aapt2 artefacts of every
// desktop OS, so the checksums cover the Linux CI runner and Windows, not only the Mac that generates them.
allprojects {
    if (path != ":showcase:desktop") return@allprojects
    tasks.register("resolveAllDesktopOs") {
        doLast {
            val used =
                configurations
                    .getByName("runtimeClasspath")
                    .incoming.resolutionResult.allComponents
                    .mapNotNull { it.moduleVersion }
            // Every version in the graph, for each OS: the desktop modules and Skiko runtimes can differ in version.
            val compose = used.filter { it.group == "org.jetbrains.compose.desktop" && it.name.startsWith("desktop-jvm-") }.map { it.version }.toSet()
            val skiko = used.filter { it.group == "org.jetbrains.skiko" && it.name.startsWith("skiko-awt-runtime-") }.map { it.version }.toSet()
            check(compose.isNotEmpty() && skiko.isNotEmpty()) { "no Compose desktop or Skiko runtime in :showcase:desktop" }
            val oses = listOf("linux-x64", "linux-arm64", "windows-x64", "windows-arm64", "macos-x64", "macos-arm64")
            val all =
                oses.flatMap { os ->
                    compose.map { project.dependencies.create("org.jetbrains.compose.desktop:desktop-jvm-$os:$it") } +
                        skiko.map { project.dependencies.create("org.jetbrains.skiko:skiko-awt-runtime-$os:$it") }
                }
            // One detached configuration per artefact: together, Gradle would keep only the highest Skiko version.
            all.forEach { configurations.detachedConfiguration(it).resolve() }
        }
    }
}

// The Kotlin/Native compiler is downloaded on every host, iOS targets or not: record each host's archive.
allprojects {
    if (path != ":phosphor-compose") return@allprojects
    tasks.register("resolveAllNativeHosts") {
        doLast {
            val kotlin =
                rootProject
                    .file("gradle/libs.versions.toml")
                    .readLines()
                    .first { it.startsWith("kotlin = ") }
                    .substringAfter('"')
                    .substringBefore('"')
            val hosts = mapOf("linux-x86_64" to "tar.gz", "macos-aarch64" to "tar.gz", "windows-x86_64" to "zip")
            hosts.forEach { (host, ext) ->
                configurations
                    .detachedConfiguration(project.dependencies.create("org.jetbrains.kotlin:kotlin-native-prebuilt:$kotlin:$host@$ext"))
                    .resolve()
            }
        }
    }
}

// AGP downloads aapt2 for the host OS only; the script passes the version it found in the first pass.
allprojects {
    if (path != ":showcase:android") return@allprojects
    tasks.register("resolveAllAapt2") {
        val version = providers.gradleProperty("aapt2Version")
        doLast {
            listOf("linux", "windows", "osx").forEach {
                configurations
                    .detachedConfiguration(project.dependencies.create("com.android.tools.build:aapt2:${version.get()}:$it"))
                    .resolve()
            }
        }
    }
}
