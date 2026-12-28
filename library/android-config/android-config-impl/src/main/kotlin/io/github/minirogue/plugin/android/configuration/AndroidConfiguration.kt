package io.github.minirogue.plugin.android.configuration

import com.android.build.api.dsl.ApplicationExtension
import io.github.minirogue.plugin.COMPILE_SDK_MAJOR
import io.github.minirogue.plugin.COMPILE_SDK_MINOR
import io.github.minirogue.plugin.MIN_SDK
import io.github.minirogue.plugin.TARGET_SDK
import io.github.plugin.ext.addToCIChecks
import io.github.plugin.ext.generateProjectNamespace
import io.github.plugin.ext.getDateAsVersionName
import io.github.plugin.task.CI_CHECK_TASK
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import versions.JAVA_VERSION
public fun Project.configureAndroidApp() {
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
        tasks.named { it == "lint" }.addToCIChecks()
    }
    tasks.named { it == CI_CHECK_TASK }.configureEach {
        dependsOn("testDebugUnitTest")
        dependsOn("assembleDebug")
    }
}
