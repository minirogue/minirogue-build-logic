package task

import io.github.plugin.ext.generateProjectNamespace
import org.gradle.api.DefaultTask
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

@CacheableTask
internal open class CreateDetektConfigTask : DefaultTask() {
    @OutputFile // TODO make this configurable
    val outputFile = project.layout.buildDirectory.file(
        "minirogue/detekt-config.yml",
    )

    @Input
    val normalizedProjectNamespace: Provider<String> = project.provider { project.generateProjectNamespace() }
        .map { it.replace(".", "\\.") }

    @TaskAction
    fun writeDetektConfig() {
        val inputStream = this::class.java.getResourceAsStream(
            "/$DETEKT_CONFIG_FILE_NAME",
        )?.bufferedReader(Charsets.UTF_8)
        requireNotNull(
            inputStream,
        ) { "$DETEKT_CONFIG_FILE_NAME not found in jar resources" }
        val outputStream = outputFile.get().asFile.outputStream().bufferedWriter(
            Charsets.UTF_8,
        )
        outputStream.use { outWriter ->
            inputStream.useLines { lines ->
                lines.forEach { line ->
                    outWriter.write(
                        line.replace(
                            PACKAGE_NAME_PATTERN_TO_REPLACE,
                            "'${normalizedProjectNamespace.get()}(\\.[a-z]+(.[a-z][A-Za-z0-9]*)*)?'",
                        ),
                    )
                    outWriter.newLine()
                }
            }
        }
    }
    companion object {
        private const val DETEKT_CONFIG_FILE_NAME = "detekt-config.yml"
        private const val PACKAGE_NAME_PATTERN_TO_REPLACE = "REPLACE-ME-WITH-PACKAGE-PATTERN"
    }
}
