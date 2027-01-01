plugins {
    id("wrappersbuild.kotlin-library-conventions")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xallow-kotlin-package")
    }
}
