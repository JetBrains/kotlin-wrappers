plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    sourceSets.webMain.dependencies {
        api(projects.kotlinEmotionReact)
        api(projects.kotlinEmotionSerialize)
        api(projects.kotlinReact)

        npm(jspkg.emotion.styled)
    }
}
