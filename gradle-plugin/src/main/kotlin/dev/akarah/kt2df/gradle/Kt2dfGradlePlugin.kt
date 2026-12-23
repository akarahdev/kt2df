package dev.akarah.kt2df.gradle

import org.gradle.api.Project
import org.gradle.api.artifacts.type.ArtifactTypeDefinition
import org.gradle.api.attributes.Usage
import org.gradle.api.file.Directory
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.JavaExec
import org.gradle.process.CommandLineArgumentProvider
import org.jetbrains.kotlin.gradle.plugin.InternalSubpluginOption
import org.jetbrains.kotlin.gradle.plugin.KotlinCompilation
import org.jetbrains.kotlin.gradle.plugin.KotlinCompilerPluginSupportPlugin
import org.jetbrains.kotlin.gradle.plugin.SubpluginArtifact
import org.jetbrains.kotlin.gradle.plugin.SubpluginOption
import org.jetbrains.kotlin.gradle.tasks.KotlinCompileTool
import java.io.File

class Kt2dfGradlePlugin : KotlinCompilerPluginSupportPlugin {
    private companion object {
        /** Marks the configuration that a project shares its storage directory with. */
        const val STORAGE_USAGE = "kt2df-storage"
    }

    override fun apply(target: Project) {
        target.pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
            shareStorage(target)
            registerPlaceTask(target)
        }
    }

    override fun isApplicable(kotlinCompilation: KotlinCompilation<*>): Boolean = true

    override fun getCompilerPluginId(): String = BuildConfig.COMPILER_PLUGIN_ID

    override fun getPluginArtifact(): SubpluginArtifact = SubpluginArtifact(
        groupId = BuildConfig.COMPILER_PLUGIN_GROUP,
        artifactId = BuildConfig.COMPILER_PLUGIN_ARTIFACT,
        version = BuildConfig.COMPILER_PLUGIN_VERSION,
    )

    override fun applyToCompilation(kotlinCompilation: KotlinCompilation<*>): Provider<List<SubpluginOption>> {
        val storageDir = storageDir(kotlinCompilation.project, kotlinCompilation.name)
        val projectDir = kotlinCompilation.project.projectDir
        // Without this, the storage would be missing whenever compilation is skipped by the build cache.
        kotlinCompilation.compileTaskProvider.configure { task ->
            task.outputs.dir(storageDir)

            val sources = (task as KotlinCompileTool).sources
            task.doLast { deleteOrphans(storageDir.get().asFile, projectDir, sources.files) }
        }

        // Internal options aren't task inputs, so the absolute path doesn't affect the build cache.
        return storageDir.map {
            listOf(
                InternalSubpluginOption("storageDir", it.asFile.absolutePath),
                InternalSubpluginOption("projectDir", projectDir.absolutePath),
            )
        }
    }

    private fun storageDir(project: Project, compilation: String): Provider<Directory> =
        project.layout.buildDirectory.dir("kt2df/storage/$compilation")

    /** Lets projects that depend on this one find its storage. */
    private fun shareStorage(project: Project) {
        project.configurations.consumable("kt2dfStorageElements") { configuration ->
            configuration.attributes.attribute(
                Usage.USAGE_ATTRIBUTE, project.objects.named(Usage::class.java, STORAGE_USAGE)
            )
            configuration.outgoing.artifact(storageDir(project, "main")) {
                it.type = ArtifactTypeDefinition.DIRECTORY_TYPE
                it.builtBy(project.tasks.named("compileKotlin"))
            }
        }
    }

    /** Runs `main` of the compiler plugin with the storage directories of this project and its dependencies. */
    private fun registerPlaceTask(project: Project) {
        val tool = project.configurations.create("kt2dfTool") {
            it.isCanBeConsumed = false
            it.defaultDependencies { dependencies ->
                dependencies.add(project.dependencies.create(
                    "${BuildConfig.COMPILER_PLUGIN_GROUP}:${BuildConfig.COMPILER_PLUGIN_ARTIFACT}:${BuildConfig.COMPILER_PLUGIN_VERSION}"
                ))
            }
            it.attributes.attribute(
                Usage.USAGE_ATTRIBUTE, project.objects.named(Usage::class.java, Usage.JAVA_RUNTIME)
            )
        }

        val dependencyStorage = project.configurations.named("runtimeClasspath").map { classpath ->
            classpath.incoming.artifactView {
                it.withVariantReselection()
                // Dependencies that don't use kt2df, such as the standard library, have no storage.
                it.lenient(true)
                it.attributes.attribute(
                    Usage.USAGE_ATTRIBUTE, project.objects.named(Usage::class.java, STORAGE_USAGE)
                )
            }.files
        }
        val storage = project.files(storageDir(project, "main"), dependencyStorage)
            .builtBy(project.tasks.named("compileKotlin"))

        project.tasks.register("placeTemplates", JavaExec::class.java) { task ->
            task.group = "kt2df"
            task.description = "Optimizes the compiled templates and places them in-game through Terracotta."
            task.classpath = tool
            task.mainClass.set("dev.akarah.kt2df.compiler.MainKt")
            task.inputs.files(storage)
            task.argumentProviders.add(CommandLineArgumentProvider { storage.files.map { it.absolutePath } })
        }
    }
}

/**
 * Incremental compilation only looks at files that changed, so the compiler plugin never finds out
 * about deleted ones. The paths have to match the ones that `FileStorage.save` uses.
 */
private fun deleteOrphans(storageDir: File, projectDir: File, sources: Set<File>) {
    val expected = sources.mapTo(mutableSetOf()) { source ->
        val base = if(source.startsWith(projectDir)) projectDir else source.toPath().root.toFile()
        storageDir.resolve("${source.relativeTo(base).path}.json")
    }
    storageDir.walkBottomUp()
        .filter { it.isFile && it.extension == "json" && it !in expected }
        .forEach { it.delete() }
}
