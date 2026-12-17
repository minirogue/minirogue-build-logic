plugins {
    alias(libs.plugins.minirogue.build.logic)
}

group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()


minirogue {
    registerPlugin("selfPlugin", "self", "io.github.minirogue.plugin.SelfPlugin")
}

dependencies {
    implementation(libs.kotlin.gradlePlugin)
    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.common.commonApi)
    implementation(projects.library.jvm.jvmImpl)
}
