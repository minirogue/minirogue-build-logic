package io.github.minirogue.plugin.configuration

import configuration.configureCreateSrc
import io.github.minirogue.plugin.configureDetekt
import io.github.minirogue.plugin.task.SourceType
import io.github.plugin.ext.isMultiplatform
import io.github.plugin.task.CI_CHECK_DESCRIPTION
import io.github.plugin.task.CI_CHECK_TASK
import io.github.plugin.task.MINIROGUE_CHECK_TASK
import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.HasConfigurableKotlinCompilerOptions

public data class UniversalConfiguration(
    @Deprecated("I wasn't really using this")
    val useGradleCheckerTask: Boolean = true,
    val addScriptsTaskConfiguration: AddScriptsTaskConfiguration,
)

public fun Project.applyUniversalConfigurations(universalConfiguration: UniversalConfiguration) {
    createCustomAggregateTasks()
    configureDetekt()
    configureCreateSrc(
        if (isMultiplatform()) SourceType.CommonMultiplatform else SourceType.SinglePlatform,
    )
    configureAddScriptsTask(universalConfiguration.addScriptsTaskConfiguration)
    extensions.configure(HasConfigurableKotlinCompilerOptions::class.java) {
        compilerOptions {
            freeCompilerArgs.add("-Xexpect-actual-classes")
        }
    }
}

private fun Project.createCustomAggregateTasks() {
    tasks.register(CI_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = CI_CHECK_DESCRIPTION
    }
    tasks.register(MINIROGUE_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = "(deprecated) runs $CI_CHECK_TASK"
        dependsOn(CI_CHECK_TASK)
    }
}
