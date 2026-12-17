import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.minirogue.build.logic)
}

group = "io.github.minirogue.library"
version = providers.gradleProperty("minirogue.version").get()
kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}


// Add versions to this library's source code
val generatedVersionSourceDir =
    layout.buildDirectory.dir("generated${File.separator}source${File.separator}versions")
val versionDocFile = rootProject.file("docs/dependencies.md")
tasks.register("generatePluginVersionSource").configure {
    val versionCatalogFile =
        rootProject.layout.projectDirectory.file("gradle${File.separator}libs.versions.toml")
    inputs.file(versionCatalogFile)
    outputs.dir(generatedVersionSourceDir)
    inputs.file(versionDocFile)
    outputs.file(versionDocFile)
    doLast {
        val versionLines = extractVersionLines(versionCatalogFile.asFile)
        generatedVersionSourceDir.get().file("Versions.kt").asFile.apply {
            parentFile.mkdirs()
            writeText(
                buildString {
                    appendLine("// Generated file. Do not edit!")
                    appendLine("package versions")
                    appendLine()
                    versionLines.forEach { appendLine(convertVersionLineToKotlinVersionLine(it)) }
                }
            )
        }
        val versionDocLines = versionDocFile.readLines()
        versionDocFile.writeText(buildString {
            versionDocLines.forEach { readmeLine ->
                appendLine(
                    if (readmeLine.startsWith("-") && readmeLine.contains("=")) {
                        updateReadmeVersionLine(readmeLine, versionLines)
                    } else readmeLine
                )
            }
        })
    }
}
sourceSets["main"].kotlin { srcDir(generatedVersionSourceDir) }
tasks.withType<KotlinCompile>().configureEach { dependsOn("generatePluginVersionSource") }
tasks.withType<Jar>().configureEach { dependsOn("generatePluginVersionSource") }

tasks.register("checkReadme").configure {
    inputs.file(versionDocFile)
    dependsOn("generatePluginVersionSource")
    doLast {
        // TODO generatePluginVersionSource should know if the readme was updated
        val gitStatus = providers.exec {
            commandLine("git", "status")
        }.standardOutput.asText.get()
        if (gitStatus.contains("docs/dependencies.md")) throw GradleException("dependencies.md not up-to-date, please run ./gradlew generatePluginVersionSource (automatically run on most build jobs)")
    }
}

tasks.named { it == "ciCheck" }.configureEach { dependsOn("checkReadme") }

fun convertVersionLineToKotlinVersionLine(versionLine: String): String = buildString {
    append("public const val ")
    val splitVersionLine = versionLine.trim().split(" ")
    append(splitVersionLine[0].trim().uppercase() + "_VERSION : String ")
    append(splitVersionLine[1].trim() + " ")
    append(splitVersionLine[2].trim())
}

fun updateReadmeVersionLine(readmeVersionLine: String, versionLines: List<String>): String {
    for (versionLine in versionLines) {
        if (readmeVersionLine.contains(versionLine.split("=").first().trim(), ignoreCase = true)) {
            return readmeVersionLine.split("=").first()
                .trim() + " = " + versionLine.split("=")[1].trim().trim("\"".first())
        }
    }
    return readmeVersionLine
}

fun extractVersionLines(file: File): List<String> {
    val fileLines = file.readLines()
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
