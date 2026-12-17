plugins {
    `kotlin-dsl`
    `maven-publish`
}

group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()

gradlePlugin {
    plugins {
        register("selfPlugin") {
            id = "io.github.minirogue.plugins.self"
            implementationClass = "io.github.minirogue.plugin.SelfPlugin"
        }
    }
}


dependencies {
    implementation(libs.kotlin.gradlePlugin)
}
