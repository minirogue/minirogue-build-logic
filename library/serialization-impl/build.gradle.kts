plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    // TODO compileonly
    implementation(libs.serialization.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)

    implementation(projects.library.common.commonApi)
}
