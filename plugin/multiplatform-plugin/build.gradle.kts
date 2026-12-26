plugins {
    alias(libs.plugins.minirogue.build.logic)
}
minirogue {
    registerPlugin(
        pluginName = "multiplatformLibrary",
        pluginIdEnding = "multiplatform.library",
        implementationClass = "io.github.minirogue.plugin.KotlinMultiplatformLibraryConventionPlugin"
    )
}

dependencies {
    //TODO compileOnly
    compileOnly(libs.kotlin.gradlePlugin)
    implementation(libs.android.gradlePlugin)
    implementation(libs.room.gradlePlugin)
    implementation(libs.ksp.gradlePlugin)

    implementation(projects.library.common.commonApi)
    implementation(projects.library.universalConfig.universalConfigImpl)
    implementation(projects.library.jvm.jvmImpl)
    implementation(projects.library.metro.metroImpl)
    implementation (projects.library.composeImpl)
    implementation(projects.library.serializationImpl)
    implementation(projects.library.androidApi)
}
