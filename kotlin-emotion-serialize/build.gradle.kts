plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)

        implementation(projects.kotlinJsPlainObject)

        npm(jspkg.emotion.serialize)
    }
}
