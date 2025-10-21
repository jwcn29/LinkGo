// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    // Plugin de aplicación Android (no se aplica aquí, solo disponible para módulos)
    alias(libs.plugins.android.application) apply false

    // 🔥 Plugin de Google Services (necesario para Firebase)
    id("com.google.gms.google-services") version "4.4.3" apply false
}

// 🧹 Limpieza del directorio build
tasks.register<Delete>("clean") {
    delete(rootProject.buildDir)
}
