package io.github.minirogue.plugin.configuration

import io.github.plugin.ext.isMultiplatform
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension
import org.jetbrains.kotlinx.serialization.gradle.SerializationGradleSubplugin
import versions.SERIALIZATION_VERSION

public fun Project.configureSerialization() {
    with(pluginManager) {
        apply(SerializationGradleSubplugin::class.java)
    }
    if (isMultiplatform()) {
        kotlinExtension.sourceSets.named { it == "commonMain" }.configureEach {
            dependencies {
                implementation(
                    "org.jetbrains.kotlinx:kotlinx-serialization-core:$SERIALIZATION_VERSION",
                )
                implementation(
                    "org.jetbrains.kotlinx:kotlinx-serialization-json:$SERIALIZATION_VERSION",
                )
            }
        }
    } else {
        with(dependencies) {
            add(
                "implementation",
                "org.jetbrains.kotlinx:kotlinx-serialization-core:$SERIALIZATION_VERSION",
            )
            add(
                "implementation",
                "org.jetbrains.kotlinx:kotlinx-serialization-json:$SERIALIZATION_VERSION",
            )
        }
    }
}
