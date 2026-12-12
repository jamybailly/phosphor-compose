// Desktop showcase: ./gradlew :showcase:desktop:run. Never published.
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
}

kotlin { jvmToolchain(25) }

dependencies {
    implementation(project(":showcase:shared"))
    implementation(compose.desktop.currentOs)
}

compose.desktop {
    application {
        mainClass = "com.jamybailly.phosphor.showcase.MainKt"
        nativeDistributions {
            packageName = "Phosphor"
            macOS { iconFile.set(rootProject.file("showcase/branding/app-icon.icns")) }
            windows { iconFile.set(rootProject.file("showcase/branding/app-icon.ico")) }
            linux { iconFile.set(rootProject.file("showcase/branding/app-icon-desktop.png")) }
        }
    }
}

dependencies { testImplementation(kotlin("test")) }

tasks.test { useJUnitPlatform() }
