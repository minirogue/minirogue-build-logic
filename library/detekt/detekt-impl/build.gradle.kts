plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    implementation(libs.detekt.gradlePlugin)
    implementation(projects.library.common.commonApi)
}
