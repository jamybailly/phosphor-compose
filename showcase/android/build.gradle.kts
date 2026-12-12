// Android showcase: ./gradlew :showcase:android:installDebug. Never published.
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

kotlin { jvmToolchain(25) }

android {
    namespace = "com.jamybailly.phosphor.showcase"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig {
        applicationId = "com.jamybailly.phosphor.showcase"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(project(":showcase:shared"))
    implementation(libs.activity.compose)
}
