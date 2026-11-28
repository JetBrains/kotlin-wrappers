plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)
        api(projects.kotlinEmotionCss)
        api(projects.kotlinEmotionSerialize)
        api(projects.kotlinEmotionUtils)
        api(projects.kotlinReact)

        npm(jspkg.emotion.react)
    }
}
