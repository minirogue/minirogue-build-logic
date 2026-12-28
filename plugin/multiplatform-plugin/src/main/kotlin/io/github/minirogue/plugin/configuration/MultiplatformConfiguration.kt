package io.github.minirogue.plugin.configuration

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.android.build.gradle.api.KotlinMultiplatformAndroidPlugin
import configuration.configureCreateSrc
import configuration.configureTest
import io.github.minirogue.plugin.COMPILE_SDK_MAJOR
import io.github.minirogue.plugin.COMPILE_SDK_MINOR
import io.github.minirogue.plugin.MIN_SDK
import io.github.minirogue.plugin.configureJvm
import io.github.minirogue.plugin.task.SourceType
import io.github.plugin.ext.addToCIChecks
import io.github.plugin.ext.generateProjectNamespace
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import versions.JAVA_VERSION

internal fun Project.configureKotlinMultiplatformAndroid() {
    configureAndroidMultiplatformLibrary()
    configureCreateSrc(SourceType.AndroidMultiplatform)
    configureTest(SourceType.AndroidMultiplatform)
    tasks.named { it == CI_CHECK_TASK }.configureEach {
        dependsOn(
            "testAndroidHostTest",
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

public fun Project.configureAndroidMultiplatformLibrary() {
    with(pluginManager) { apply(KotlinMultiplatformAndroidPlugin::class.java) }
    extensions.getByType(KotlinMultiplatformExtension::class.java)
        .extensions.configure(
            KotlinMultiplatformAndroidLibraryTarget::class.java,
        ) {
            namespace = generateProjectNamespace()
            compileSdk {
                version = release(COMPILE_SDK_MAJOR) {
                    minorApiLevel = COMPILE_SDK_MINOR
                }
            }
            minSdk = MIN_SDK

            androidResources { enable = true }

            withJava() // TODO need to understand this more.
            compilerOptions {
                jvmTarget.set(JvmTarget.fromTarget(JAVA_VERSION))
            }
            lint {
                baseline = file("lint-baseline.xml")
            }

            withHostTest {}
            withDeviceTest { instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" }
        }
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
    tasks.named { it == "iosTest" }.addToCIChecks()
}
