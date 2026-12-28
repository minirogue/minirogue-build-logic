plugins {
    alias(libs.plugins.minirogue.build.logic)
}
minirogue {
    registerPlugin(pluginName = "jvmApp",
        pluginIdEnding = "jvm.app",
        implementationClass = "io.github.minirogue.plugin.JvmAppConventionPlugin")
}

dependencies {
    implementation(projects.library.jvm.jvmImpl)
    implementation(projects.library.metro.metroImpl)
    implementation(projects.library.composeImpl)
    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.common.commonApi)
    implementation(projects.library.serializationImpl)
}
