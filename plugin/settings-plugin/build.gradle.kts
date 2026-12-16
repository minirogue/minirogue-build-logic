plugins {
    alias(libs.plugins.minirogue.build.logic)
}


dependencies {
    implementation(libs.develocity.gradlePlugin)
    implementation(libs.foojayResolver.gradlePlugin)
}

// TODO add configuration to SelfPlugin for registering plugins
gradlePlugin {
    plugins {
        register("settings") {
            id = "io.github.minirogue.plugins.settings"
            implementationClass = "io.github.minirogue.plugin.SettingsConventionPlugin"
        }
    }
}
