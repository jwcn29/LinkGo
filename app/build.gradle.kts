plugins {
    alias(libs.plugins.android.application)
    id("com.google.gms.google-services") // ✅ Firebase plugin
}

android {
    namespace = "com.linkgo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.linkgo"
        minSdk = 24
        targetSdk = 35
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
        // ✅ Compatibilidad con Java 11
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true // ✅ Para evitar findViewById y usar binding fácilmente
    }
}

dependencies {
    // 🔹 Librerías básicas Android
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // 🔥 Firebase (Autenticación + Base de datos + Analytics)
    implementation(platform("com.google.firebase:firebase-bom:34.3.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-database")
    implementation("com.google.firebase:firebase-analytics")

    // 🔹 Credenciales de Google (para login)
    implementation(libs.credentials)
    implementation(libs.credentials.play.services.auth)
    implementation(libs.googleid)

    // 🌍 Google Maps y Servicios de Ubicación
    implementation("com.google.android.gms:play-services-maps:18.2.0")
    implementation("com.google.android.gms:play-services-location:21.2.0")

    // 🔹 Otras utilidades (si más adelante agregas imágenes o animaciones)
    implementation("com.squareup.picasso:picasso:2.8")
    implementation("com.airbnb.android:lottie:6.1.0")

    // 🧪 Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
