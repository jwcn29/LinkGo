// Configuración del manejo de plugins (Gradle moderno con Kotlin DSL)
pluginManagement {
    repositories {
        google {
            content {
                // 🔹 Incluimos todos los grupos necesarios de Google y AndroidX
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
                includeGroupByRegex("com\\.firebase.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

// 🔹 Configuración de resolución de dependencias globales
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// 🔹 Nombre raíz del proyecto y módulos incluidos
rootProject.name = "LinkGo"
include(":app")
