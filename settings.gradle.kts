rootProject.name = "{{PROJECT_NAME}}"

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

includeBuild("harmony-app")

include(":kmp-app:androidApp")
include(":kmp-app:desktopApp")
include(":kmp-app:shared")
include(":kmp-app:webApp")
include(":core")
include(":server:ktor-app")
include(":server:spring-boot-app")
