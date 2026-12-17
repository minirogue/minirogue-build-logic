plugins {
    alias(libs.plugins.minirogue.build.logic)
}
minirogue {
    registerPlugin("multiplatformLibrary", "multiplatform.library", "plugin.KotlinMultiplatformLibraryConventionPlugin")
    registerPlugin("testApp", "test.app", "plugin.TestAppPlugin")
    registerPlugin("androidApp", "android.app", "plugin.AndroidAppConventionPlugin")
    registerPlugin("jvmApp", "jvm.app", "plugin.JvmAppConventionPlugin")
}

group = "io.github.minirogue"
version = providers.gradleProperty("minirogue.version").get()
kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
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
    implementation(projects.library.common.commonApi)
    implementation(projects.library.detekt.detektImpl)
    implementation(projects.library.jvm.jvmImpl)
    implementation(projects.library.universalConfig.universalConfigImpl)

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
