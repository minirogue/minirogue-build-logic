plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    compileOnly(libs.serialization.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)

    implementation(projects.library.common.commonApi)
}
