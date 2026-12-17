plugins {
    alias(libs.plugins.minirogue.build.logic)
}
group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()
kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}


dependencies {
    implementation(libs.detekt.gradlePlugin)
    implementation(projects.library.common.commonApi)
}
