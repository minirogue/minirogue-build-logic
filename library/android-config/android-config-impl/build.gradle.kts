plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {

    // TODO compileOnly
    implementation(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)

    implementation(projects.library.common.commonApi)
    implementation(projects.library.androidApi)
}
