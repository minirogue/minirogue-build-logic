plugins {
    alias(libs.plugins.minirogue.build.logic)
}

dependencies {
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
    implementation(projects.library.common.api)
    implementation(projects.library.detekt.impl)
    implementation(projects.library.jvm.impl)
    implementation(projects.library.universalConfig.impl)

    compileOnly(libs.serialization.core)
    compileOnly(libs.compose.material3)

    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    testImplementation(gradleTestKit())
    testImplementation(libs.truth)
    testImplementation(platform("org.junit:junit-bom:6.1.3"))

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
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
