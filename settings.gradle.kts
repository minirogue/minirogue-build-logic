pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenLocal()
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
    id("io.github.minirogue.plugins.settings") version "0.4.1-local"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "minirogue-build-logic"

include(":plugin:settings-plugin")
include(":plugin:self-plugin")
include(":plugin:collected-plugins")
include(":library:detekt:detekt-impl")
include(":library:jvm:jvm-impl")
include(":library:common:common-api")
include(":library:universal-config:universal-config-impl")
