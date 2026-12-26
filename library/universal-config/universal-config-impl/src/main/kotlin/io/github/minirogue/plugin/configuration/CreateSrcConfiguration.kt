package configuration

import io.github.minirogue.plugin.task.CreateSrcTask
import io.github.minirogue.plugin.task.SourceType
import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Project
import org.gradle.api.tasks.Exec

internal const val CLEAR_EMPTY_DIRS_TASK_NAME = "clearEmptyDirs"
internal const val CREATE_SRC_TASK_NAME = "createSrc"
public fun Project.configureCreateSrc(srcType: SourceType) {
    val clearEmptyDirsTask = rootProject.tasks.findByName(
        CLEAR_EMPTY_DIRS_TASK_NAME,
    ) ?: rootProject.tasks.register(
        CLEAR_EMPTY_DIRS_TASK_NAME,
        Exec::class.java,
    ) {
        group = MINIROGUE_TASK_GROUP
        description = "Recursively clears all empty directories"
        commandLine("find", ".", "-type", "d", "-empty", "-delete")
    }
    tasks.named { it == "clean" }.configureEach {
        finalizedBy(
            clearEmptyDirsTask,
        )
    }
    val rootTask = tasks.findByName(
        CREATE_SRC_TASK_NAME,
    ) ?: tasks.register(CREATE_SRC_TASK_NAME).get()
    val newTask = tasks.register(
        "$CREATE_SRC_TASK_NAME$srcType",
        CreateSrcTask::class.java,
        srcType,
    )
        .apply {
            configure {
                group = MINIROGUE_TASK_GROUP
                description = "Creates source directories consistent with module structure"
            }
        }
    rootTask.dependsOn(newTask)
}
