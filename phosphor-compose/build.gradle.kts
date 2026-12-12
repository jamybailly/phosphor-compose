import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.compiler)
    // Unpacks Skiko's wasm runtime for the browser tests; adds no dependency to the published library.
    alias(libs.plugins.compose)
    alias(libs.plugins.maven.publish)
}

kotlin {
    jvmToolchain(25)
    explicitApi()
    jvm()
    iosArm64()
    iosSimulatorArm64()
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        // Compose UI needs Skiko, which only loads in a browser: the tests run in headless Chrome (CHROME_BIN or the
        // installed Chrome), through Karma.
        browser { testTask { useKarma { useChromeHeadless() } } }
        // Required by the Compose plugin to bundle the browser tests with Skiko (CMP-4906); the klib is published as before.
        binaries.executable()
    }
    android {
        namespace = "com.jamybailly.phosphor"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 23
    }
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.ui)
        }
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}

tasks.withType<Test>().configureEach { useJUnitPlatform() }

// Maven Central (Central Portal). Coordinates: GROUP and VERSION_NAME in gradle.properties, POM_ARTIFACT_ID in this module's. Signing and credentials come from environment variables in CI only
// (ORG_GRADLE_PROJECT_mavenCentralUsername/Password, ORG_GRADLE_PROJECT_signingInMemoryKey/KeyPassword); see PUBLISHING.md.
mavenPublishing {
    publishToMavenCentral(automaticRelease = false)
    if (providers.gradleProperty("signingInMemoryKey").isPresent) signAllPublications()
    pom {
        name.set("phosphor-compose")
        description.set(
            "Unofficial Phosphor Icons ${providers.gradleProperty("PHOSPHOR_VERSION").get()} for Compose Multiplatform: " +
                "every icon in six weights as ImageVector, for Android, iOS, desktop and web.",
        )
        inceptionYear.set("2026")
        url.set("https://github.com/jamybailly/phosphor-compose")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/license/mit")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("jamybailly")
                name.set("Jamy Bailly")
                url.set("https://github.com/jamybailly")
            }
        }
        scm {
            url.set("https://github.com/jamybailly/phosphor-compose")
            connection.set("scm:git:https://github.com/jamybailly/phosphor-compose.git")
            developerConnection.set("scm:git:ssh://git@github.com/jamybailly/phosphor-compose.git")
        }
    }
}

// The library ships a klib; the wasm executable only exists for the browser tests. Skip the production web bundle,
// which would need Binaryen on the machine.
tasks
    .named {
        it == "wasmJsBrowserDistribution" ||
            it == "wasmJsBrowserProductionWebpack" ||
            it == "wasmJsProductionExecutableCompileSync" ||
            it.startsWith("compileProductionExecutableKotlinWasmJs")
    }.configureEach { enabled = false }
