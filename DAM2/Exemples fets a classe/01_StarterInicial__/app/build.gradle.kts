plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    // Serialització: necessària per a les rutes de navegació amb @Serializable
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "cat.institutmontilivi.guerrers"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "cat.institutmontilivi.guerrers"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // Navegació entre pantalles
    implementation(libs.androidx.navigation.compose)
    // Serialització (rutes de navegació i lectura de JSON)
    implementation(libs.kotlinx.serialization.json)
    // Totes les icones de Material Design
    implementation(libs.androidx.compose.material.icons.extended)
    // Mida de la finestra, per adaptar la navegació (barra inferior, rail, calaix)
    implementation(libs.androidx.compose.adaptive)
    // Càrrega d'imatges des d'Internet
    implementation(libs.coil.compose)
    // Sense aquesta, Coil 3 no pot descarregar imatges des d'una URL
    implementation(libs.coil.network.okhttp)

    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}