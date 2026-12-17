package io.github.minirogue.plugin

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
    // TODO restore configurations
//    configureGitHubConfigTask()
//    configureCreateSrc(
//        if (isMultiplatform()) SourceType.CommonMultiplatform else SourceType.SinglePlatform,
//    )
    configureAddScriptsTask(universalConfiguration.addScriptsTaskConfiguration)
    extensions.configure(HasConfigurableKotlinCompilerOptions::class.java) {
        compilerOptions {
            freeCompilerArgs.add("-Xexpect-actual-classes")
        }
    }
}

private fun Project.createCustomAggregateTasks() {
    tasks.register(MINIROGUE_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = "Runs standard non-test checks for this module, e.g. detekt, lint, etc."
    }
    tasks.register(CI_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = "Runs all standard CI checks"
        dependsOn(MINIROGUE_CHECK_TASK)
    }
}
