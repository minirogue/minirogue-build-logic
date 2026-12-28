package io.github.minirogue.plugin

import com.gradle.develocity.agent.gradle.DevelocityPlugin
import configuration.configureGitHubConfigTask
import io.github.minirogue.plugin.configuration.AddScriptsTaskConfiguration
import io.github.minirogue.plugin.configuration.configureAddScriptsTask
import io.github.minirogue.plugin.configuration.configureRootClean
import io.github.plugin.task.CI_CHECK_DESCRIPTION
import io.github.plugin.task.CI_CHECK_TASK
import io.github.plugin.task.MINIROGUE_TASK_GROUP
import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings
import org.gradle.kotlin.dsl.develocity
import org.gradle.toolchains.foojay.FoojayToolchainsConventionPlugin

public class SettingsConventionPlugin : Plugin<Settings> {
    override fun apply(target: Settings): Unit = with(target) {
        with(plugins) {
            apply(FoojayToolchainsConventionPlugin::class.java)
            apply(DevelocityPlugin::class.java)
        }
        dependencyResolutionManagement {
            repositories {
                google()
                mavenCentral()
            }
        }

        develocity {
            buildScan {
                termsOfUseUrl.set("https://gradle.com/help/legal-terms-of-use")
                termsOfUseAgree.set("yes")
                publishing.onlyIf { true }
            }
        }

        enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

        gradle.rootProject {
            tasks.register(CI_CHECK_TASK) {
                group = MINIROGUE_TASK_GROUP
                description = CI_CHECK_DESCRIPTION
            }
            configureRootClean()
            configureGitHubConfigTask()
            configureAddScriptsTask(
                AddScriptsTaskConfiguration(
                    objects.directoryProperty().apply {
                        set(
                            layout.projectDirectory.dir("scripts"),
                        )
                    },
                ),
            )
        }
    }
}
