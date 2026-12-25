import org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.ohos.target)
}

kotlin {
    listOf({{OHOS_TARGETS}}).forEach { ohosTarget ->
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
}