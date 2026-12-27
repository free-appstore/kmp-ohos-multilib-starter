import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType

plugins {
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinMultiplatform)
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

        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        ohosMain.dependencies {
            api(libs.compose.multiplatform.export)
        }
    }
}

moduleSyncOhosTarget {
    sourceProjectPath = "../../core"
    packageName = "{{PROJECT_ID}}.core"
}