package io.github.minirogue.plugin.configuration

import androidx.room.gradle.RoomExtension
import androidx.room.gradle.RoomGradlePlugin
import io.github.minirogue.plugin.ext.applyKsp
import io.github.minirogue.plugin.ext.kspAll
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension
import versions.ROOM_VERSION
import kotlin.jvm.java

internal fun Project.configureRoomMultiplatform() {
    with(pluginManager) {
        applyKsp()
        apply(RoomGradlePlugin::class.java)
    }

    extensions.configure(RoomExtension::class.java) {
        schemaDirectory("$projectDir/schemas")
    }
    kspAll("androidx.room:room-compiler:$ROOM_VERSION")
    kotlinExtension.sourceSets.named { it == "commonMain" }.configureEach {
        this.dependencies {
            implementation(
                "androidx.room:room-runtime:$ROOM_VERSION",
            )
        }
    }
}
