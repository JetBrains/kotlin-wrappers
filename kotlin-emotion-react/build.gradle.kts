plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinCssomCore)
        api(projects.kotlinCsstype)
        api(projects.kotlinEmotionCss)
        api(projects.kotlinEmotionUtils)
        api(projects.kotlinReact)

        npm(jspkg.emotion.react)
    }
}
