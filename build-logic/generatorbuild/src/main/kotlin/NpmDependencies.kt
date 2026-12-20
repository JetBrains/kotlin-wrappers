// COPIED

import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.provider.Provider
import org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler

fun KotlinDependencyHandler.npm(
    dependencyNotation: Provider<MinimalExternalModuleDependency>,
) {
    val dependency = dependencyNotation.get()
    npm(
        name = dependency.name,
        version = dependency.version!!,
    )
}

fun KotlinDependencyHandler.npmDev(
    dependencyNotation: Provider<MinimalExternalModuleDependency>,
) {
    val dependency = dependencyNotation.get()
    npmDev(
        name = dependency.name,
        version = dependency.version!!,
    )
}
