plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.paxonf.sharesummarizer"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.paxonf.sharesummarizer"
        minSdk = 26 // Material 3 recommends API 21+, some features might need higher
        targetSdk = 36
        versionCode = (project.findProperty("versionCode") as String?)?.toIntOrNull() ?: 9
        versionName = (project.findProperty("versionName") as String?)?.takeIf { it.isNotBlank() } ?: "1.9-alpha"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    val keystoreFilePath = (project.findProperty("KEYSTORE_FILE") as String?)
        ?: System.getenv("KEYSTORE_FILE")

    signingConfigs {
        if (!keystoreFilePath.isNullOrBlank()) {
            val keystoreFile = file(keystoreFilePath)
            if (!keystoreFile.exists()) {
                throw GradleException("KEYSTORE_FILE points to a non-existent file: $keystoreFilePath")
            }
            create("release") {
                storeFile = keystoreFile
                storePassword = (project.findProperty("KEYSTORE_PASSWORD") as String?)
                    ?: System.getenv("KEYSTORE_PASSWORD")
                keyAlias = (project.findProperty("KEY_ALIAS") as String?)
                    ?: System.getenv("KEY_ALIAS")
                keyPassword = (project.findProperty("KEY_PASSWORD") as String?)
                    ?: System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (!keystoreFilePath.isNullOrBlank()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
        freeCompilerArgs += listOf("-Xskip-metadata-version-check")
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    lint {
        baseline = file("lint-baseline.xml")
        disable += "InvalidPackage"
        disable += "CoroutineCreationDuringComposition"
        abortOnError = false
    }
}

dependencies {
    // Core dependencies for API and JSON processing
    implementation("org.json:json:20250107")
    implementation("com.squareup.okhttp3:okhttp:4.12.0") 
    
    // JetBrains Markdown library
    implementation("org.jetbrains:markdown:0.5.0")
    
    // Compose UI dependencies - use a recent stable BOM version that includes SliderState
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material") // For icons
    implementation("androidx.compose.material:material-icons-extended:1.6.8") // Added for more icons like ArrowDropUp

    // Android core dependencies
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.core:core-splashscreen:1.0.1") // Added for splash screen
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")

    // For ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

    // For Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    constraints {
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    }

    // Testing dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.12.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    // Added Readability4J and Jsoup dependencies
    implementation("org.jsoup:jsoup:1.15.3")
    implementation("net.dankito.readability4j:readability4j:1.0.8")

    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("com.github.jeziellago:compose-markdown:0.4.0")
}