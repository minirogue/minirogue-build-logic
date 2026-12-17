plugins {
    alias(libs.plugins.minirogue.build.logic)
}

minirogue {
    registerPlugin("settings", "settings", "io.github.minirogue.plugin.SettingsConventionPlugin")
}

group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()


dependencies {
    implementation(libs.develocity.gradlePlugin)
    implementation(libs.foojayResolver.gradlePlugin)
}
