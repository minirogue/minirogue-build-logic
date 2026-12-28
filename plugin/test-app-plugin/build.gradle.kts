plugins {
    alias(libs.plugins.minirogue.build.logic)
}
minirogue {
    registerPlugin(pluginName = "testApp",
        pluginIdEnding = "test.app",
        implementationClass = "io.github.minirogue.plugin.TestAppPlugin")
}

dependencies {
    // TODO make compileOnly
implementation(libs.android.gradlePlugin)

    implementation(projects.library.metro.metroImpl)
    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.androidConfig.androidConfigImpl)
    implementation(projects.library.common.commonApi)
}
