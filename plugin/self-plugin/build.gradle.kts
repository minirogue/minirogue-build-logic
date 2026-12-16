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
    implementation(libs.kotlin.gradlePlugin)
    implementation(projects.library.universalConfig.impl)
}

gradlePlugin {
    plugins {
        register("selfPlugin") {
            id = "io.github.minirogue.plugins.self"
            implementationClass = "io.github.minirogue.plugin.SelfPlugin"
        }
    }
}

//tasks.register("ciChecks") {
//    description = "Run all checks for CI"
//    dependsOn("build")
//    dependsOn("publishToMavenLocal")
//}
