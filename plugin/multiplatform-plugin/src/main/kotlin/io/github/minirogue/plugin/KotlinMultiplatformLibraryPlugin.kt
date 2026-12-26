package io.github.minirogue.plugin

import configuration.configureTest
import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.UniversalConfiguration
import io.github.minirogue.plugin.configuration.applyUniversalConfigurations
import io.github.minirogue.plugin.configuration.configureCompose
import io.github.minirogue.plugin.configuration.configureKotlinMultiplatformAndroid
import io.github.minirogue.plugin.configuration.configureKotlinMultiplatformIOS
import io.github.minirogue.plugin.configuration.configureKotlinMultiplatformJvm
import io.github.minirogue.plugin.configuration.configureRoomMultiplatform
import io.github.minirogue.plugin.configuration.configureSerialization
import io.github.minirogue.plugin.metro.MetroConfigurable
import io.github.minirogue.plugin.metro.MetroConfiguration
import io.github.minirogue.plugin.task.SourceType
import org.gradle.api.Action
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.DirectoryProperty
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

public class KotlinMultiplatformLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.jetbrains.kotlin.multiplatform")
            }

            val kmpExtension = extensions.create(
                "minirogue",
                MinirogueMultiplatformLibraryExtension::class.java,
                target,
            )

            applyUniversalConfigurations(kmpExtension.universalConfiguration)
            configureTest(SourceType.CommonMultiplatform)
        }
    }
}

public open class MinirogueMultiplatformLibraryExtension(private val project: Project) :
    MetroConfigurable by MetroConfiguration(project) {
    // TODO replace with by-task DSL
    public val scriptsDirectory: DirectoryProperty = project.objects.directoryProperty()

    internal val universalConfiguration = UniversalConfiguration(
        useGradleCheckerTask = false,
        addScriptsTaskConfiguration = AddScriptsTaskConfiguration(
            scriptsDirectory,
        ),
    )

    public fun platforms(action: Action<PlatformConfig>) {
        action.execute(PlatformConfig(project))
        project.extensions.configure(KotlinMultiplatformExtension::class.java) {
            applyDefaultHierarchyTemplate() // adds iosMain source set
        }
    }

    public fun kotlinCompose(): Unit = project.configureCompose()
    public fun room(): Unit = project.configureRoomMultiplatform()
    public fun serialization(): Unit = project.configureSerialization()
}

public class PlatformConfig(private val project: Project) {
    public fun android(): Unit = project.configureKotlinMultiplatformAndroid()
    public fun ios(): Unit = project.configureKotlinMultiplatformIOS()
    public fun jvm(): Unit = project.configureKotlinMultiplatformJvm()
}
