import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":kmp-app:shared"))

    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutinesSwing)
    implementation(compose.desktop.currentOs)
    implementation(libs.compose.uiToolingPreview)
}

compose.desktop {
    application {
        mainClass = "{{PROJECT_ID}}.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "{{PROJECT_ID}}.app"
            packageVersion = "1.0.0"
        }
    }
}
