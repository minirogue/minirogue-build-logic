package io.github.minirogue.plugin.configuration

import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Project
import org.gradle.api.tasks.Exec

internal const val CLEAR_EMPTY_DIRS_TASK_NAME = "clearEmptyDirs"


internal fun Project.configureRootClean() {
    val clearEmptyDirsTask = tasks.register(
        CLEAR_EMPTY_DIRS_TASK_NAME,
        Exec::class.java,
    ) {
        group = MINIROGUE_TASK_GROUP
        description = "Recursively clears all empty directories"
        commandLine("find", ".", "-type", "d", "-empty", "-delete")
    }
    tasks.named { it == "clean" }.configureEach {
        finalizedBy(clearEmptyDirsTask)
    }
}
