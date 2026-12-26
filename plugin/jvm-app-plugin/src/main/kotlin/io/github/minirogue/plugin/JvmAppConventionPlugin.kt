package io.github.minirogue.plugin

import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.UniversalConfiguration
import io.github.minirogue.plugin.configuration.applyUniversalConfigurations
import io.github.minirogue.plugin.configuration.configureCompose
import io.github.minirogue.plugin.configuration.configureSerialization
import io.github.minirogue.plugin.metro.MetroConfigurable
import io.github.minirogue.plugin.metro.MetroConfiguration
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.plugins.JavaApplication

public class JvmAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.jetbrains.kotlin.jvm")
            }

            val jvmAppExtension = extensions.create(
                "minirogue",
                MinirogueJvmAppExtension::class.java,
                target,
            )

            applyUniversalConfigurations(jvmAppExtension.universalConfiguration)
            configureJvm()
            tasks.named { it == CI_CHECK_TASK }.configureEach {
                dependsOn("assemble")
                dependsOn("test")
            }
        }
    }
}

public open class MinirogueJvmAppExtension(private val project: Project) :
    MetroConfigurable by MetroConfiguration(project) {
    // TODO replace with by-task DSL
    public val scriptsDirectory: DirectoryProperty = project.objects.directoryProperty()

    internal val universalConfiguration = UniversalConfiguration(
        useGradleCheckerTask = false,
        addScriptsTaskConfiguration = AddScriptsTaskConfiguration(
            scriptsDirectory,
        ),
    )

    public fun composeApp(mainClass: String, useHotReload: Boolean = false): Unit = project.configureCompose(
        desktopMainClass = mainClass,
        useHotReload = useHotReload,
    )

    public fun jvmApp(mainClass: String): Unit = with(project) {
        pluginManager.apply("application")
        extensions.getByType(JavaApplication::class.java).apply {
            getMainClass().set(mainClass)
        }
    }

    public fun serialization(): Unit = project.configureSerialization()
}
