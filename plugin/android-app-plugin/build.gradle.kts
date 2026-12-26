plugins {
    alias(libs.plugins.minirogue.build.logic)
}
minirogue {
    registerPlugin(
        pluginName = "androidApp",
        pluginIdEnding = "android.app",
        implementationClass = "io.github.minirogue.plugin.AndroidAppConventionPlugin"
    )
}

dependencies {
    // TODO make compile-only
    implementation(libs.android.gradlePlugin)

    implementation(projects.library.metro.metroImpl)
    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.androidConfig.androidConfigImpl)
    implementation(projects.library.composeImpl)
}
