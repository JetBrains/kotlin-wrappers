plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.gradlePlugins.kotlin)
    implementation(libs.gradlePlugins.jsPlainObjects)
    implementation(libs.gradlePlugins.ksp)
    implementation(libs.gradlePlugins.seskar)
    implementation(libs.gradlePlugins.dokka)
}
