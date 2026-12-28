plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    implementation(libs.compose.compilerGradlePlugin)
    implementation(libs.compose.gradlePlugin)
    implementation(libs.compose.hotReloadGradlePlugin)

    implementation(projects.library.common.commonApi)
}
