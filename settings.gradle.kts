rootProject.name = "{{PROJECT_NAME}}"

pluginManagement {
    repositories {
        // 阿里云
        maven("https://maven.aliyun.com/repository/public")
        maven("https://maven.aliyun.com/repository/gradle-plugin")
        // 腾讯云
        maven("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
        maven("https://mirrors.cloud.tencent.com/nexus/repository/gradle-plugins/")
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
        // 阿里云
        maven("https://maven.aliyun.com/repository/public")
        // 腾讯云
        maven("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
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
