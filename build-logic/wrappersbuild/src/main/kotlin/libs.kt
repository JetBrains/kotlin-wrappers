import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.the

internal fun Project.lib(
    alias: String,
): Provider<MinimalExternalModuleDependency> =
    project.the<VersionCatalogsExtension>()
        .named("libs")
        .findLibrary(alias)
        .get()

internal fun Project.libVersion(
    alias: String,
): String =
    project.the<VersionCatalogsExtension>()
        .named("libs")
        .findVersion(alias)
        .get()
        .requiredVersion
