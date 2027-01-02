plugins {
    kotlin("jvm")
    id("wrappersbuild.publish-conventions")
    id("wrappersbuild.dokka-conventions")
}

java {
    withSourcesJar()
}

dependencies {
    implementation(lib("ksp-api"))
}
