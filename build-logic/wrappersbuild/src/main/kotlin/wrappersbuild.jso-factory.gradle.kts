import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

plugins {
    id("com.google.devtools.ksp")
}

configurations.matching { it.name == "kspWebMainMetadata" }.all {
    project.dependencies.add(name, project(":ksp-jso-factory"))
}

val metadataTasks = tasks.named { it == "kspWebMainKotlinMetadata" }
val generatedSources = files(
    layout.buildDirectory
        .dir("generated/ksp/metadata/webMain/kotlin"),
)
    .builtBy(metadataTasks)

configure<KotlinMultiplatformExtension> {
    sourceSets.webMain {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        generatedKotlin.srcDir(generatedSources)
    }
}
