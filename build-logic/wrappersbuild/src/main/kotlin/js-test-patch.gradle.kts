// TODO: remove after Kotlin `2.5.10`
// WA for KT-92360

import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.targets.js.ir.KotlinJsIrLink

tasks.withType<KotlinJsIrLink> {
    if (name != "compileTestDevelopmentExecutableKotlinJs")
        return@withType

    val coreRuntimeFile = destinationDirectory
        .file("kotlin-kotlin-stdlib/kotlin/js/coreRuntime.mjs")

    doLast {
        val file = coreRuntimeFile.get().asFile
        val content = file.readText()
        val line = "import { VOID3gxj6tk5isa35 as VOID } from './void.mjs';\n"
        if (line in content && !content.startsWith(line)) {
            file.writeText(line + content.replace(line, ""))
        }
    }
}
