package configuration

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.android.build.gradle.api.KotlinMultiplatformAndroidPlugin
import com.gradle.scan.agent.serialization.scan.serializer.kryo.it
import ext.addToMinirogueCheck
import ext.generateProjectNamespace
import ext.getDateAsVersionName
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import versions.JAVA_VERSION

private const val MIN_SDK = 24
private const val COMPILE_SDK_MAJOR = 37
private const val COMPILE_SDK_MINOR = 2
private const val TARGET_SDK = 37

internal fun Project.configureAndroidMultiplatformLibrary() {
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

internal fun Project.configureAndroidApp() {
    extensions.configure(ApplicationExtension::class.java) {
        defaultConfig {
            compileSdk {
                version = release(COMPILE_SDK_MAJOR) {
                    minorApiLevel = COMPILE_SDK_MINOR
                }
            }
            minSdk = MIN_SDK
            targetSdk = TARGET_SDK
            versionCode = (findProperty("minirogue.build.number") as String?)?.toIntOrNull() ?: 1
            if (versionCode == 1) {
                logger.lifecycle(
                    "w: minirogue.build.number Gradle Property not found, defaulted versionCode to 1",
                )
            }
            versionName = getDateAsVersionName()
            namespace = generateProjectNamespace()
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        buildTypes {
            release {
                isDebuggable = false
                isMinifyEnabled = true
                proguardFiles.add(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                )
                proguardFiles.add(project.file("proguard-rules.pro"))
            }
            debug {
                applicationIdSuffix = ".debug"
            }
        }
        compileOptions {
            sourceCompatibility = JavaVersion.toVersion(JAVA_VERSION)
            targetCompatibility = JavaVersion.toVersion(JAVA_VERSION)
        }
        lint {
            baseline = file("lint-baseline.xml")
        }
        tasks.named { it == "lint" }.addToMinirogueCheck()
    }
    tasks.named { it == CI_CHECK_TASK }.configureEach {
        dependsOn("testDebugUnitTest")
        dependsOn("assembleDebug")
    }
}
