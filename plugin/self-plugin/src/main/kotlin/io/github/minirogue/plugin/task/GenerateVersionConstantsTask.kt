package io.github.minirogue.plugin.task

import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

@CacheableTask
internal abstract class GenerateVersionConstantsTask : DefaultTask() {
    @OutputDirectory
    val generatedVersionSourceDir: DirectoryProperty = project.objects.directoryProperty().apply {
        set(project.layout.buildDirectory.dir("generated/source/versions"))
    }

    @InputFile
    @PathSensitive(PathSensitivity.RELATIVE)
    val versionCatalogFile: RegularFileProperty = project.objects.fileProperty().apply {
        set(
            project.rootProject.layout.projectDirectory.file(
                "gradle/libs.versions.toml",
            ),
        )
    }

    @TaskAction
    fun generateVersionConstants() {
        val versionLines = extractVersionLines(versionCatalogFile)
        generatedVersionSourceDir.get().file("Versions.kt").asFile.apply {
            parentFile.mkdirs()
            writeText(
                buildString {
                    appendLine("// Generated file. Do not edit!")
                    appendLine("package versions")
                    appendLine()
                    versionLines.forEach {
                        appendLine(
                            convertVersionLineToKotlinVersionLine(it),
                        )
                    }
                },
            )
        }
    }

    fun convertVersionLineToKotlinVersionLine(versionLine: String): String = buildString {
        append("public const val ")
        val splitVersionLine = versionLine.trim().split(" ")
        append(splitVersionLine[0].trim().uppercase() + "_VERSION : String ")
        append(splitVersionLine[1].trim() + " ")
        append(splitVersionLine[2].trim())
    }

    fun updateReadmeVersionLine(readmeVersionLine: String, versionLines: List<String>): String {
        for (versionLine in versionLines) {
            if (readmeVersionLine.contains(
                    versionLine.split("=").first().trim(),
                    ignoreCase = true,
                )
            ) {
                return readmeVersionLine.split("=").first()
                    .trim() + " = " + versionLine.split("=")[1].trim().trim(
                    "\"".first(),
                )
            }
        }
        return readmeVersionLine
    }

    fun extractVersionLines(file: RegularFileProperty): List<String> {
        val fileLines = file.get().asFile.readLines()
        var isInVersionsSection = false
        val listOfVersionLines = mutableListOf<String>()
        for (line in fileLines) {
            if (line.startsWith("[")) {
                isInVersionsSection = line.contains("[versions]")
            }
            if (isInVersionsSection && line.contains("=")) {
                listOfVersionLines.add(line.split("#").first()) // remove comments
            }
        }
        return listOfVersionLines
    }
}
