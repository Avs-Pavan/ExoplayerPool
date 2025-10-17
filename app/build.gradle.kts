// File: `app/build.gradle.kts`
    import org.gradle.kotlin.dsl.implementation

    plugins {
        alias(libs.plugins.android.application)
        alias(libs.plugins.kotlin.android)
        alias(libs.plugins.kotlin.compose)
        id("org.jetbrains.kotlin.kapt")
    }

    android {
        namespace = "com.leo.exoplayerpool"
        compileSdk = 36

        defaultConfig {
            applicationId = "com.leo.exoplayerpool"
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
            viewBinding = true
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
        implementation(libs.androidx.recyclerview)
        implementation(libs.androidx.appcompat)
        implementation(libs.androidx.constraintlayout)

        val mediaVersion = "1.0.0-beta02"
        implementation("androidx.media3:media3-exoplayer:$mediaVersion")
        implementation("androidx.media3:media3-ui:$mediaVersion")
        implementation("androidx.media3:media3-exoplayer-dash:$mediaVersion")

        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.2")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.2")
        implementation("androidx.activity:activity-ktx:1.5.1")

        implementation("com.google.dagger:dagger:2.43.2")
        kapt("com.google.dagger:dagger-compiler:2.43.2")

        implementation("com.jakewharton.timber:timber:5.0.1")

        testImplementation(libs.junit)
        androidTestImplementation(libs.androidx.junit)
        androidTestImplementation(libs.androidx.espresso.core)
        androidTestImplementation(platform(libs.androidx.compose.bom))
        androidTestImplementation(libs.androidx.compose.ui.test.junit4)
        debugImplementation(libs.androidx.compose.ui.tooling)
        debugImplementation(libs.androidx.compose.ui.test.manifest)
    }