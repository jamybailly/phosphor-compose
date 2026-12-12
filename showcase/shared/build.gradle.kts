// Showcase UI shared by the desktop and Android apps. Never published.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    jvmToolchain(25)
    jvm()
    android {
        namespace = "com.jamybailly.phosphor.showcase.shared"
        compileSdk { version = release(37) { minorApiLevel = 2 } }
        minSdk = 26
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":phosphor-compose"))
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
        }
    }
}
