plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)

    implementation(projects.library.common.commonApi)
    implementation(projects.library.androidApi)
}
