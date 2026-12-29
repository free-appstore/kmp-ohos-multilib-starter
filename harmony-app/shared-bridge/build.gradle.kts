import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.ohosTarget)
}

kotlin {
    listOf(
        ohosArm64(),
        ohosX64()
    ).forEach { ohosTarget ->
        ohosTarget.binaries.sharedLib {
            baseName = "kn"
            when (buildType) {
                NativeBuildType.RELEASE -> {
                    optimized = true
                    debuggable = false
                }

                NativeBuildType.DEBUG -> {
                    optimized = false
                    debuggable = true
                }
            }
            export(libs.compose.multiplatform.export)
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core-bridge"))
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        ohosMain.dependencies {
            api(libs.compose.multiplatform.export)
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "{{PROJECT_ID}}.shared.resources"
    nameOfResClass = "SharedRes"
    generateResClass = always
}

moduleSyncOhosTarget {
    sourceProjectPath = "../../kmp-app/shared"
    harmonyApp {
        enabled = true
        projectPath = "../harmonyApp"
    }
    cinterop {
        create("resource") {
            defFile("src/ohosMain/cinterop/resource.def")
            includeDirs("src/ohosMain/cinterop/include")
        }
    }
}