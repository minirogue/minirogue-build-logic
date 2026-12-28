package configuration

import io.github.minirogue.plugin.task.SourceType
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension

internal fun Project.configureTest(sourceType: SourceType) {
    when (sourceType) {
        SourceType.SinglePlatform -> logger.warn(
            "test configuration for SourceType.SinglePlatform not implemented",
            IllegalArgumentException(
                "$sourceType not supported in configureTest()",
            ),
        )

        SourceType.CommonMultiplatform -> {
            kotlinExtension.sourceSets.named { it == "commonTest" }.configureEach {
                dependencies {
                    implementation("org.jetbrains.kotlin:kotlin-test-common")
                    implementation(
                        "org.jetbrains.kotlin:kotlin-test-annotations-common",
                    )
                }
            }
        }

        SourceType.AndroidMultiplatform -> {
            kotlinExtension.sourceSets.named { it == "androidHostTest" }.configureEach {
                dependencies {
                    implementation("org.jetbrains.kotlin:kotlin-test-junit")
                }
            }
        }

        SourceType.IosMultiplatform -> logger.warn(
            "This version of build logic does not yet support iOS test configuration",
            IllegalArgumentException(
                "$sourceType not supported in configureTest()",
            ),
        )

        SourceType.JvmMultiplatform -> {
            kotlinExtension.sourceSets.named { it == "jvmTest" }.configureEach {
                dependencies {
                    implementation("org.jetbrains.kotlin:kotlin-test-junit")
                }
            }
        }
    }
}
