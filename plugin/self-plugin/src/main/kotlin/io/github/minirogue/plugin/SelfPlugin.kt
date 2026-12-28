package io.github.minirogue.plugin

import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.UniversalConfiguration
import io.github.minirogue.plugin.configuration.applyUniversalConfigurations
import io.github.minirogue.plugin.metro.MetroConfigurable
import io.github.minirogue.plugin.metro.MetroConfiguration
import io.github.minirogue.plugin.task.GenerateVersionConstantsTask
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.withType
import org.gradle.plugin.devel.GradlePluginDevelopmentExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

public class SelfPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.gradle.kotlin.kotlin-dsl")
                apply("org.gradle.maven-publish")
            }

            group = "io.github.minirogue"
            setVersion()
            addVersionSource()

            val pathComponents = path.split(Project.PATH_SEPARATOR).filter { it.isNotBlank() }
            if (pathComponents.firstOrNull() == "library") {
                extensions.configure<PublishingExtension> {
                    publications {
                        withType<MavenPublication>().configureEach {
                            artifactId = pathComponents.takeLast(2).joinToString(
                                "-",
                            )
                        }
                    }
                }
            }

            extensions.create(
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

            tasks.named { it == CI_CHECK_TASK }.configureEach {
                dependsOn("test")
                dependsOn("build")
                dependsOn("publishToMavenLocal")
            }
            configureJvm()
            tasks.withType<Test> { useJUnitPlatform() }
        }
    }

    private fun Project.addVersionSource() {
        val versionSourcetask = tasks.register<GenerateVersionConstantsTask>(
            "generatePluginVersionSource",
        )
        kotlinExtension.sourceSets.named { it == "main" }.configureEach {
            generatedKotlin.srcDir(
                versionSourcetask.map { it.generatedVersionSourceDir },
            )
        }
        tasks.withType<KotlinCompile>().configureEach {
            dependsOn(
                "generatePluginVersionSource",
            )
        }
    }

    private fun Project.setVersion() {
        val versionSuffix = if (gradle.startParameter.taskNames.any {
                it.contains(
                    "mavenLocal",
                    ignoreCase = true,
                ) || it.contains("ciCheck", ignoreCase = true)
            }
        ) {
            "-local"
        } else {
            ""
        }
        version = providers.gradleProperty("minirogue.version").get() + versionSuffix
    }
}

public open class ConventionExtension(private val project: Project) :
    MetroConfigurable by MetroConfiguration(
        project,
    ) {
    public fun registerPlugin(pluginName: String, pluginIdEnding: String, implementationClass: String): Unit =
        with(project) {
            extensions.configure<GradlePluginDevelopmentExtension> {
                plugins {
                    register(pluginName) {
                        id = "$group.plugins.$pluginIdEnding"
                        this.implementationClass = implementationClass
                    }
                }
            }
        }
}
