plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

kotlin { jvmToolchain(25) }

application { mainClass.set("com.jamybailly.phosphor.generator.MainKt") }

dependencies { testImplementation(kotlin("test")) }

tasks.test { useJUnitPlatform() }
