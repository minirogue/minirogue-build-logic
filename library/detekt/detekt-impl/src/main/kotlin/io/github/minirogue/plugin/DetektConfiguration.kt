package io.github.minirogue.plugin

import dev.detekt.gradle.Detekt
import dev.detekt.gradle.extensions.DetektExtension
import dev.detekt.gradle.plugin.DetektPlugin
import ext.addToMinirogueCheck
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

    if (rootProject.tasks.none { it.name == CREATE_DETEKT_CONFIG_TASK }) {
        // Creates single instance of this task in root project, then all projects' detekt tasks can
        //   depend on the single config file produced by this single task
        rootProject.tasks.register(
            CREATE_DETEKT_CONFIG_TASK,
            CreateDetektConfigTask::class.java,
        ) {
            group = MINIROGUE_TASK_GROUP
            description = "Creates a common detekt configuration file defined by convention plugin"
        }
    }
    tasks.withType(Detekt::class.java) {
        dependsOn(rootProject.tasks.getByName(CREATE_DETEKT_CONFIG_TASK))
    }
    tasks.named { it == "detekt" }.addToMinirogueCheck()

    extensions.configure(DetektExtension::class.java) {
        source.setFrom(
            "src/main",
            "src/androidMain", "src/androidUnitTest", "src/androidInstrumentedTest",
            "src/commonMain", "src/commonTest",
            "src/jvmMain", "src/jvmTest",
            "src/iosMain", "src/iosTest",
        )
        config.setFrom(
            files(rootProject.tasks.getByName(CREATE_DETEKT_CONFIG_TASK)),
        )
        buildUponDefaultConfig.set(true)
        autoCorrect.set(true)
    }
}
