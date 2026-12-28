package io.github.minirogue.plugin

import com.android.build.gradle.AppPlugin
import io.github.minirogue.plugin.android.configuration.configureAndroidApp
import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.UniversalConfiguration
import io.github.minirogue.plugin.configuration.applyUniversalConfigurations
import io.github.minirogue.plugin.configuration.configureCompose
import io.github.minirogue.plugin.metro.MetroConfigurable
import io.github.minirogue.plugin.metro.MetroConfiguration
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty

public class AndroidAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply(AppPlugin::class.java)
            }

            val extension = extensions.create(
                "minirogue",
                MinirogueAndroidAppExtension::class.java,
                target,
            )

            applyUniversalConfigurations(extension.universalConfiguration)
            configureAndroidApp()
        }
    }
}

public open class MinirogueAndroidAppExtension(private val project: Project) :
    MetroConfigurable by MetroConfiguration(project) {
    // TODO replace with by-task DSL
    public val scriptsDirectory: DirectoryProperty = project.objects.directoryProperty()

    internal val universalConfiguration = UniversalConfiguration(
        useGradleCheckerTask = false,
        addScriptsTaskConfiguration = AddScriptsTaskConfiguration(
            scriptsDirectory,
        ),
    )

    public fun kotlinCompose(): Unit = project.configureCompose()
}
