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
    application { mainClass = "com.jamybailly.phosphor.showcase.MainKt" }
}

dependencies { testImplementation(kotlin("test")) }

tasks.test { useJUnitPlatform() }
