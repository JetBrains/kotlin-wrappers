plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)
        api(projects.kotlinCsstype)
        api(projects.kotlinEmotionUtils)

        npm(jspkg.emotion.css)
    }
}
