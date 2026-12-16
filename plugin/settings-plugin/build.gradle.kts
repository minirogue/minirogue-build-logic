plugins {
    alias(libs.plugins.minirogue.build.logic)
//    `kotlin-dsl`
//    `maven-publish`
    alias(libs.plugins.gradle.publish)
}

group = "io.github.minirogue"
version = findProperty("minirogue.version") as String



java {
    sourceCompatibility = JavaVersion.toVersion(libs.versions.java.get())
    targetCompatibility = JavaVersion.toVersion(libs.versions.java.get())
}

tasks.test {
    useJUnitPlatform()
}



dependencies {
    implementation(libs.develocity.gradlePlugin)
    implementation(libs.foojayResolver.gradlePlugin)

}

gradlePlugin {
    plugins {
        register("settings") {
            id = "io.github.minirogue.plugins.settings"
            implementationClass = "io.github.minirogue.plugin.SettingsConventionPlugin"
        }
    }
}

tasks.named("ciChecks") {
    description = "Run all checks for CI"
    dependsOn("build")
    dependsOn("publishToMavenLocal")
}
