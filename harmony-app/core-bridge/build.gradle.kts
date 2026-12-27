plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.ohosTarget)
}

kotlin {
    ohosArm64()
    ohosX64()

    sourceSets {
        commonMain.dependencies {

        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

moduleSyncOhosTarget {
    sourceProjectPath = "../../core"
    cinterop {
        enabled = true
        packageName = "{{PROJECT_ID}}.core"
    }
}