plugins {
    alias(libs.plugins.minirogue.build.logic)
}

group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()



dependencies {
    // TODO fix impl -> impl
    implementation(projects.library.detekt.detektImpl)
    implementation(projects.library.common.commonApi)
    implementation(libs.kotlin.gradlePlugin)
}
