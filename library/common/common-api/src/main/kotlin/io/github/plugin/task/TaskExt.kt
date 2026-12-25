package io.github.plugin.task

import org.gradle.api.NamedDomainObjectSet

public fun <T : Any> NamedDomainObjectSet<T>.configureNamed(name: String, configuration: T.() -> Unit) {
    named { it == name }.configureEach(configuration)
}
