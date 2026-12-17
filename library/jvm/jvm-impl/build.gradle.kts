plugins {
    alias(libs.plugins.minirogue.build.logic)
}
group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()


dependencies {
    implementation(projects.library.common.commonApi)
}
