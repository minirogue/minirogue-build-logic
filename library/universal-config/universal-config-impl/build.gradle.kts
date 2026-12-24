plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
    // TODO fix impl -> impl
    compileOnly(libs.kotlin.gradlePlugin)
    implementation(projects.library.common.commonApi)
    implementation(projects.library.detekt.detektImpl)
}
