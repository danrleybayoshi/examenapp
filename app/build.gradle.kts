plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.examenapp.movieapp" // ¡IMPORTANTE! Ajusté el namespace para que incluya 'movieapp'
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.examenapp.movieapp" // ¡IMPORTANTE! Ajusté el applicationId para que incluya 'movieapp'
        minSdk = 28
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

    // AÑADIR/ASEGURAR ESTO PARA EL VIEW BINDING
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    // --- DEPENDENCIAS EXISTENTES (Usando libs.) ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // --- DEPENDENCIAS NECESARIAS (Retrofit, Coroutines, Picasso, RecyclerView) ---
    // Si no existen alias en tu libs.versions.toml, las añadimos con la sintaxis directa:

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1")

    // Retrofit & Gson (for API calls)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Picasso (for image loading)
    implementation("com.squareup.picasso:picasso:2.71828")

    // RecyclerView (Aseguramos la última versión estable)
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Test dependencies
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
