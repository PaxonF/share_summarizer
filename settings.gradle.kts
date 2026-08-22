pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
        maven { 
            url = uri("https://jitpack.io") 
            content {
                includeGroup("com.github.mikepenz")
                includeGroup("com.mikepenz")
                includeGroup("com.github.jeziellago")
            }
        }
    }
}

rootProject.name = "sumifAI"
include(":app")