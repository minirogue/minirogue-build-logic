package io.github.minirogue.plugin

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.gradle.AppPlugin
import io.github.minirogue.plugin.android.configuration.configureAndroidApp
import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.UniversalConfiguration
import io.github.minirogue.plugin.configuration.applyUniversalConfigurations
import io.github.minirogue.plugin.metro.MetroConfigurable
import io.github.minirogue.plugin.metro.MetroConfiguration
import io.github.plugin.ext.generateProjectNamespace
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty

public class TestAppPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply(AppPlugin::class.java)
            }
            val testAppExtension = extensions.create(
                "minirogue",
                MinirogueTestAppExtension::class.java,
                target,
            )

            applyUniversalConfigurations(
                testAppExtension.universalConfiguration,
            )
            configureAndroidApp()
            testAppExtension.metro()

            extensions.configure(ApplicationExtension::class.java) {
                defaultConfig {
                    applicationId = "com.${target.rootProject.name}.test.app"
                }
                namespace = generateProjectNamespace()
            }
        }
    }
}

public open class MinirogueTestAppExtension(private val project: Project) :
    MetroConfigurable by MetroConfiguration(project) {
    // TODO replace with by-task DSL
    public val scriptsDirectory: DirectoryProperty = project.objects.directoryProperty()

    internal val universalConfiguration = UniversalConfiguration(
        useGradleCheckerTask = false,
        addScriptsTaskConfiguration = AddScriptsTaskConfiguration(
            scriptsDirectory,
        ),
    )
}
