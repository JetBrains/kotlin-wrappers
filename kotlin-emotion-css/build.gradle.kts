plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)
        api(projects.kotlinEmotionSerialize)
        api(projects.kotlinEmotionUtils)

        npm(jspkg.emotion.css)
    }
}
