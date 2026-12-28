package configuration

import io.github.minirogue.plugin.task.CreateSrcTask
import io.github.minirogue.plugin.task.SourceType
import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Project

internal const val CREATE_SRC_TASK_NAME = "createSrc"
public fun Project.configureCreateSrc(srcType: SourceType) {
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
