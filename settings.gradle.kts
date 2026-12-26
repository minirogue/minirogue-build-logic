pluginManagement {
    repositories {
        gradlePluginPortal()
//        mavenLocal()
        maven { url = uri("https://jitpack.io") }
    }
    resolutionStrategy {
        eachPlugin {
            val requestedId = requested.id.id
            if (requestedId.startsWith("io.github.minirogue.")) {
                useModule("com.github.minirogue.minirogue-build-logic:$requestedId.gradle.plugin:${requested.version}")
            }
        }
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}


plugins {
    id("io.github.minirogue.plugins.settings") version "0.4.5"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "minirogue-build-logic"

include(":library:android-api")
include(":library:android-config:android-config-impl")
include(":library:common:common-api")
include(":library:compose-impl")
include(":library:detekt:detekt-impl")
include(":library:jvm:jvm-impl")
include(":library:metro:metro-impl")
include(":library:serialization-impl")
include(":library:universal-config:universal-config-impl")
include(":plugin:android-app-plugin")
include(":plugin:jvm-app-plugin")
include(":plugin:multiplatform-plugin")
include(":plugin:self-plugin")
include(":plugin:settings-plugin")
include(":plugin:test-app-plugin")
