import org.gradle.kotlin.dsl.`kotlin-dsl`
import org.gradle.kotlin.dsl.`maven-publish`
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import java.io.File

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
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    testImplementation(gradleTestKit())
    testImplementation(libs.truth)
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation(libs.android.gradlePlugin)
    implementation(libs.compose.compilerGradlePlugin)
    implementation(libs.compose.gradlePlugin)
    implementation(libs.compose.hotReloadGradlePlugin)
    implementation(libs.develocity.gradlePlugin)
    implementation(libs.foojayResolver.gradlePlugin)
    implementation(libs.kotlin.gradlePlugin)
    implementation(libs.ksp.gradlePlugin)
    implementation(libs.metro.gradlePlugin)
    implementation(libs.room.gradlePlugin)
    implementation(libs.serialization.gradlePlugin)
implementation(projects.library.detekt.impl)
    implementation(projects.library.common.api)
    implementation(projects.library.universalConfig.impl)

    compileOnly(libs.serialization.core)
    compileOnly(libs.compose.material3)

}

gradlePlugin {
    plugins {
        register("multiplatformLibrary") {
            id = "io.github.minirogue.plugins.multiplatform.library"
            implementationClass = "plugin.KotlinMultiplatformLibraryConventionPlugin"
        }
        register("testApp") {
            id = "io.github.minirogue.plugins.test.app"
            implementationClass = "plugin.TestAppPlugin"
        }
        register("androidApp") {
            id = "io.github.minirogue.plugins.android.app"
            implementationClass = "plugin.AndroidAppConventionPlugin"
        }
        register("jvmApp") {
            id = "io.github.minirogue.plugins.jvm.app"
            implementationClass = "plugin.JvmAppConventionPlugin"
        }
    }
}

tasks.named("ciChecks") {
    description = "Run all checks for CI"
    dependsOn("build")
    dependsOn("publishToMavenLocal")
}
