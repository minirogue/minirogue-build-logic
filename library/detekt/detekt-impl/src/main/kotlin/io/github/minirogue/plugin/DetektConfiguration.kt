package io.github.minirogue.plugin

import dev.detekt.gradle.Detekt
import dev.detekt.gradle.extensions.DetektExtension
import dev.detekt.gradle.plugin.DetektPlugin
import io.github.plugin.task.CI_CHECK_TASK
import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Project
import task.CreateDetektConfigTask
import versions.DETEKT_VERSION

private const val CREATE_DETEKT_CONFIG_TASK = "createDetektConfig"

public fun Project.configureDetekt() {
    plugins.apply(DetektPlugin::class.java)
    // Add formatting, which is a wrapper around ktlint
    dependencies.add(
        "detektPlugins",
        "dev.detekt:detekt-rules-ktlint-wrapper:$DETEKT_VERSION",
    )


        tasks.register(
            CREATE_DETEKT_CONFIG_TASK,
            CreateDetektConfigTask::class.java,
        ) {
            group = MINIROGUE_TASK_GROUP
            description = "Creates a common detekt configuration file defined by convention plugin"
        }
    tasks.withType(Detekt::class.java).configureEach {
        dependsOn(tasks.named{ it == CREATE_DETEKT_CONFIG_TASK})
    }

    extensions.configure(DetektExtension::class.java) {
        source.setFrom(
            "src/main",
            "src/androidMain", "src/androidUnitTest", "src/androidInstrumentedTest",
            "src/commonMain", "src/commonTest",
            "src/jvmMain", "src/jvmTest",
            "src/iosMain", "src/iosTest",
        )
        config.setFrom(
            files(tasks.getByName(CREATE_DETEKT_CONFIG_TASK)),
        )
        buildUponDefaultConfig.set(true)
        autoCorrect.set(true)
    }

    tasks.named { it == CI_CHECK_TASK }.configureEach {
        dependsOn("detekt")
    }
}
