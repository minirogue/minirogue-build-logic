plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    // TODO compileOnly
    implementation(libs.compose.compilerGradlePlugin)
    implementation(libs.compose.gradlePlugin)
    implementation(libs.compose.hotReloadGradlePlugin)

    implementation(projects.library.common.commonApi)
}
