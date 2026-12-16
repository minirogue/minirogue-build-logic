package io.github.minirogue.plugin

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

public class SelfPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.gradle.kotlin.kotlin-dsl")
                apply("org.gradle.maven-publish")
            }

            val conventionExtension = extensions.create(
                "minirogue",
                ConventionExtension::class.java,
                target,
            )

            extensions.configure<KotlinJvmProjectExtension> {
                explicitApiWarning()
                compilerOptions {
                    freeCompilerArgs.add("-Xcontext-parameters")
                }
            }

            val scriptsDirectory = objects.directoryProperty().apply {
                set(
                    rootProject.layout.projectDirectory.dir("scripts"),
                )
            }
            applyUniversalConfigurations(
                UniversalConfiguration(
                    false,
                    AddScriptsTaskConfiguration(scriptsDirectory),
                ),
            )
//            configureJvm()
//            tasks.named { it == CI_CHECK_TASK } {
//                dependsOn("test")
//            }
        }
    }
}

public open class ConventionExtension(private val project: Project)
