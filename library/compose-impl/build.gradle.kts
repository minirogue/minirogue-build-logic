plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    // TODO
    implementation(libs.compose.compilerGradlePlugin)
    implementation(libs.compose.gradlePlugin)
    implementation(libs.compose.hotReloadGradlePlugin)

    implementation(projects.library.common.commonApi)
}
