plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.morphapk.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.morphapk.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 4
        versionName = "1.3"
    }

    // Release signing with a fixed keystore (passed as Gradle properties from
    // GitHub repo secrets). A fixed key makes every release build carry the
    // same signature, so Google Play accepts the AAB/APK as an update to the
    // same app and users keep their accounts and data — no uninstall needed
    // between versions. When the properties are absent (e.g. a local debug
    // build) the release build simply stays unsigned.
    //
    // CI contract: the workflow decodes the release keystore to
    // morph-apk-app/release.keystore and passes the keystore credentials as
    // Gradle properties (-PRELEASE_STORE_PASSWORD, -PRELEASE_KEY_ALIAS,
    // -PRELEASE_KEY_PASSWORD). If RELEASE_STORE_FILE is not passed, fall back
    // to that decoded keystore so the release build is signed whenever the
    // keystore is present. Without a signing config, AGP still exits 0 but
    // writes app-release-unsigned.apk instead of app-release.apk, and the
    // upload/publish steps (which expect app-release.apk) fail.
    val releaseStoreFile = (project.findProperty("RELEASE_STORE_FILE") as? String)
        ?: if (file("../release.keystore").exists()) "../release.keystore" else null
    if (releaseStoreFile != null) {
        signingConfigs {
            create("release") {
                storeFile = file(releaseStoreFile)
                storePassword = project.findProperty("RELEASE_STORE_PASSWORD") as? String
                keyAlias = project.findProperty("RELEASE_KEY_ALIAS") as? String
                keyPassword = project.findProperty("RELEASE_KEY_PASSWORD") as? String
            }
        }
    }

    buildTypes {
        release {
            // R8 on: strips unused code/resources so the APK is smaller and
            // installs faster. The un-shrunk build carried a 5.6 MB
            // classes.dex (whole AppCompat/Kotlin stdlib), which made
            // Android's install-time dex compile take minutes on a budget
            // phone. R8 keeps only the code the app actually uses.
            isMinifyEnabled = true
            isShrinkResources = true
            if (releaseStoreFile != null) {
                signingConfig = signingConfigs.getByName("release")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
    // Splash screen (Android 12 SplashScreen API, backported).
    implementation("androidx.core:core-splashscreen:1.0.1")
    // Pull-to-refresh for fresh posts.
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
}
