plugins {
        alias(libs.plugins.minirogue.build.logic)
    alias(libs.plugins.gradle.publish)
}

minirogue {
//    registerPlugin("selfPlugin","self","io.github.minirogue.plugin.SelfPlugin")
}

dependencies {
    implementation(libs.kotlin.gradlePlugin)
    implementation(projects.library.universalConfig.impl)
    implementation(projects.library.common.api)
    implementation(projects.library.jvm.impl)
}

gradlePlugin {
    plugins {
        register("selfPlugin") {
            id = "io.github.minirogue.plugins.self"
            implementationClass = "io.github.minirogue.plugin.SelfPlugin"
        }
    }
}
