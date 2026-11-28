plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)
        api(projects.kotlinCsstype)

        npm(jspkg.emotion.serialize)
    }
}
