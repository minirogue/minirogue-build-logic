plugins {
    alias(libs.plugins.minirogue.build.logic)
}

minirogue {
    registerPlugin("settings", "settings", "io.github.minirogue.plugin.SettingsConventionPlugin")
}

dependencies {
    implementation(libs.develocity.gradlePlugin)
    implementation(libs.foojayResolver.gradlePlugin)
    implementation(projects.library.common.commonApi)
}
