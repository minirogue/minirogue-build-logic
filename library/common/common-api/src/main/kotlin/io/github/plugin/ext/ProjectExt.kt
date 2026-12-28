package io.github.plugin.ext

import io.github.plugin.task.CI_CHECK_TASK
import io.github.plugin.task.configureNamed
import org.gradle.api.Project
import org.gradle.api.Task
import org.gradle.api.tasks.TaskCollection
import java.time.Instant
import java.time.ZoneOffset

@Suppress("MagicNumber")
public fun getDateAsVersionName(): String {
    val now = Instant.now().atOffset(ZoneOffset.UTC)
    return "${now.year % 100}.${now.monthValue}.${now.dayOfMonth}"
}

private val Project.modulePath
    get() = path.split(":").drop(1).filter { it != "public" }

public fun Project.generateProjectNamespace(): String = "io.github.minirogue." +
    rootProject.name.lowercase().replace("-", ".") +
    modulePath.joinToString(separator = ".", prefix = ".")
        .replace("-", ".")
        .trimEnd { it == ".".first() }

public fun Project.generateResourcePrefix(): String = modulePath.first { it != "feature" && it != "library" }
    .replace("-", "_") + "_"

public fun Project.isMultiplatform(): Boolean = plugins.hasPlugin(
    "org.jetbrains.kotlin.multiplatform",
)

context(project: Project)
public fun <T : Task> TaskCollection<T>.addToCIChecks() {
    project.tasks.configureNamed(CI_CHECK_TASK) {
        dependsOn(elements)
    }
}
