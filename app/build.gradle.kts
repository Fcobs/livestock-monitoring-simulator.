plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}
android {
    // --- CORRECCIÓN PRINCIPAL ---
    // Cambia "com.ejemplo" a un nombre de paquete único y válido.
    // Este debe coincidir con el nombre que elegiste al crear el nuevo proyecto.
    namespace = "com.riosj.monitoreoporcino" // ¡Usa = en lugar de ;!
    compileSdk = 36 // ¡Usa = en lugar de ;!

    defaultConfig {
        // El applicationId también debe ser único y sin "ejemplo".
        applicationId = "com.riosj.monitoreoporcino" // ¡Usa = en lugar de ;!
        minSdk = 26 // ¡Usa = en lugar de ;!
        targetSdk = 36 // ¡Usa = en lugar de ;!
        versionCode = 1 // ¡Usa = en lugar de ;!
        versionName = "1.0" // ¡Usa = en lugar de ;!

        // Esto no es un error, pero es una buena práctica añadirlo para los tests.
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" // ¡Usa = en lugar de ;!
    }

    buildTypes {
        release {
            isMinifyEnabled = false // ¡Usa = en lugar de ;!
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    // --- MEJORA ---
    // Este bloque ya no es necesario en proyectos modernos. Gradle lo gestiona por ti.
    // compileOptions {
    //     sourceCompatibility = JavaVersion.VERSION_1_8
    //     targetCompatibility = JavaVersion.VERSION_1_8
    // }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    // --- MEJORA ---
    // Habilitar "View Binding" es la forma moderna y segura de acceder
    // a las vistas (botones, textos, etc.) sin usar findViewById.
    buildFeatures {
        viewBinding = true
    }
}
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.cardview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}