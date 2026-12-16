
plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies{
    // TODO fix impl -> impl
    implementation(projects.library.detekt.impl)
    implementation(projects.library.common.api)
    implementation(libs.kotlin.gradlePlugin)
}
