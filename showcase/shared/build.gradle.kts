// Showcase UI shared by the desktop, Android and iOS apps. Never published.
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
    // Static framework embedded by the Xcode project in showcase/ios.
    listOf(iosArm64(), iosSimulatorArm64()).forEach {
        it.binaries.framework {
            baseName = "ShowcaseShared"
            isStatic = true
        }
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":phosphor-compose"))
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
        }
    }
}
