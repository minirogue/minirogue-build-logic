package io.github.minirogue.plugin.ext

import com.google.devtools.ksp.gradle.KspGradleSubplugin
import org.gradle.api.Project
import org.gradle.api.plugins.PluginManager
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension

internal fun Project.kspAll(dependencyNotation: Any) {
    kotlinExtension.sourceSets.apply {
        for (platform in Platform.entries) {
            if (any { it.name == platform.mainSource }) {
                dependencies.add(
                    platform.kspConfigurationName,
                    dependencyNotation,
                )
            }
        }
    }
}

internal fun PluginManager.applyKsp() {
    apply(KspGradleSubplugin::class.java)
}

internal enum class Platform(val mainSource: String, val kspConfigurationName: String) {
    JVM(mainSource = "jvmMain", "kspJvm"),
    Android(mainSource = "androidMain", "kspAndroid"),
    IOSArm64(mainSource = "iosArm64Main", "kspIosArm64"),
    IOSSimulator(mainSource = "iosSimulatorArm64Main", "kspIosSimulatorArm64"),
}
