import org.gradle.kotlin.dsl.implementation

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    // Add this line ⬇️
    id("kotlin-kapt")

    id("kotlin-parcelize")
}

android {
    namespace = "com.ominfo.comicflare"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ominfo.comicflare"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    // Core navigation for Compose
    implementation(libs.androidx.navigation.compose.v284)
    implementation(libs.androidx.navigation.compose)
    // Animated navigation (Accompanist)
    implementation(libs.accompanist.navigation.animation)
    implementation(libs.androidx.constraintlayout.compose)
    implementation(libs.androidx.compose.foundation.layout)
    implementation(libs.androidx.compose.foundation)

    // Retrofit core
    implementation("com.squareup.retrofit2:retrofit:2.11.0")

    // Gson converter
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // OkHttp (HTTP client)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // OkHttp Logging Interceptor
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    implementation(platform("androidx.compose:compose-bom:2024.10.01"))

    implementation("androidx.compose.material:material-icons-extended:1.5.4")

    implementation ("androidx.compose.ui:ui")
    implementation ("androidx.compose.ui:ui-text")
    implementation ("androidx.compose.ui:ui-tooling")
    implementation ("androidx.compose.material3:material3")

    implementation(libs.androidx.compose.material3.lint)
    implementation(libs.androidx.compose.ui.text)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.material3)

    val room_version = "2.6.1"

    implementation("androidx.room:room-runtime:$room_version")
    kapt("androidx.room:room-compiler:$room_version")

    // Kotlin Extensions + Coroutines support
    implementation("androidx.room:room-ktx:$room_version")

    implementation(platform("androidx.compose:compose-bom:2024.10.00"))

    implementation("com.google.code.gson:gson:2.10.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")

    implementation("io.coil-kt:coil-compose:2.6.0")

    debugImplementation("androidx.compose.ui:ui-tooling")

    // Optional: Testing
    testImplementation("androidx.room:room-testing:$room_version")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}