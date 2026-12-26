plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    compileOnly(libs.compose.compilerGradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.compose.hotReloadGradlePlugin)

    implementation(projects.library.common.commonApi)
}
