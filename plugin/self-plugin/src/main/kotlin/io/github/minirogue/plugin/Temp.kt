package io.github.minirogue.plugin

import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.jetbrains.kotlin.gradle.dsl.HasConfigurableKotlinCompilerOptions

// This file is just a temporary place for repeated functions that will be extracted to their own modules
internal const val MINIROGUE_TASK_GROUP = "Minirogue"
internal const val MINIROGUE_CHECK_TASK = "minirogueCheck"
internal const val CI_CHECK_TASK = "ciChecks"

internal data class UniversalConfiguration(
    val useGradleCheckerTask: Boolean = true,
    val addScriptsTaskConfiguration: AddScriptsTaskConfiguration,
)
internal data class AddScriptsTaskConfiguration(val configuredScriptsDirectory: DirectoryProperty)

internal fun Project.applyUniversalConfigurations(universalConfiguration: UniversalConfiguration) {
    tasks.register(MINIROGUE_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = "Runs standard non-test checks for this module, e.g. detekt, lint, etc."
    }
    tasks.register(CI_CHECK_TASK) {
        group = MINIROGUE_TASK_GROUP
        description = "Runs all standard CI checks"
        dependsOn(MINIROGUE_CHECK_TASK)
    }

    extensions.configure(HasConfigurableKotlinCompilerOptions::class.java) {
        compilerOptions {
            freeCompilerArgs.add("-Xexpect-actual-classes")
        }
    }
}

internal fun Project.configureJvm() {
    extensions.configure(JavaPluginExtension::class.java) {
        toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
    }
}
