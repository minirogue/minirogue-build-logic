package io.github.minirogue.plugin.metro

import dev.zacsweers.metro.gradle.MetroGradleSubplugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply

public interface MetroConfigurable {
    public fun metro()
}

public class MetroConfiguration(private val project: Project) : MetroConfigurable {
    override fun metro() {
        project.pluginManager.apply(MetroGradleSubplugin::class)
    }
}
