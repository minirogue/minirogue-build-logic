package configuration

import ext.addToMinirogueCheck
import io.github.minirogue.plugin.configureJvm
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import task.SourceType

internal fun Project.configureKotlinMultiplatformAndroid() {
    configureAndroidMultiplatformLibrary()
    configureCreateSrc(SourceType.AndroidMultiplatform)
    configureTest(SourceType.AndroidMultiplatform)
    tasks.named { it == CI_CHECK_TASK }.configureEach {
        dependsOn(
            "testAndroidHostTest"
        )
    }
}

internal fun Project.configureKotlinMultiplatformJvm() {
    configureJvm()
    extensions.configure(KotlinMultiplatformExtension::class.java) {
        jvm()
    }
    configureCreateSrc(SourceType.JvmMultiplatform)
    configureTest(SourceType.JvmMultiplatform)
    tasks.named { it == CI_CHECK_TASK }.configureEach { dependsOn("jvmTest") }
}

internal fun Project.configureKotlinMultiplatformIOS() {
    extensions.configure(KotlinMultiplatformExtension::class.java) {
        listOf(iosArm64(), iosSimulatorArm64()).forEach {
            it.binaries.framework {
                baseName = (project.parent?.name ?: "") + project.name
                isStatic = true
            }
        }
    }
    configureCreateSrc(SourceType.IosMultiplatform)
//    configureTest(SourceType.IosMultiplatform) TODO
    tasks.named { it == "iosTest" }.addToMinirogueCheck()
}
