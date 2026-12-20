import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTargetWithSimulatorTests

plugins {
    id("wrappersbuild.kotlin-legacy-library-conventions")
}

kotlin {
    jvm()
    js()
    wasmJs()

    iosArm64()
    iosSimulatorArm64()
    iosX64()

    // Sets the device ID for iosSimulatorArm64Test
    targets.withType<KotlinNativeTargetWithSimulatorTests> {
        testRuns["test"].deviceId = "iPhone 16"
    }
}

dependencies {
    commonTestImplementation(libs.kotlin.test)
}

tasks.named("iosSimulatorArm64Test") {
    enabled = false
}
