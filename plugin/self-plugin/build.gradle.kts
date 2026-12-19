plugins {
    alias(libs.plugins.minirogue.build.logic)
}

minirogue {
    registerPlugin("selfPlugin", "self", "io.github.minirogue.plugin.SelfPlugin")
}

dependencies {
    compileOnly(libs.kotlin.gradlePlugin)

    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.common.commonApi)
    implementation(projects.library.jvm.jvmImpl)
    implementation(projects.library.metro.metroImpl)
}
