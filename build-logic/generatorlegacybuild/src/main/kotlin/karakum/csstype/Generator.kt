package karakum.csstype

import karakum.common.ConversionResult
import karakum.common.GENERATOR_COMMENT
import karakum.common.Suppress.DECLARATION_CANT_BE_INLINED
import karakum.common.Suppress.NESTED_CLASS_IN_EXTERNAL_INTERFACE
import karakum.common.fileSuppress
import karakum.common.writeCode
import java.io.File

private val MEDIA_IMPORTS = """
import web.cssom.Length
import web.cssom.MediaQuery
import web.cssom.SizeQuery
""".trimIndent()

private val COMMON_IMPORTS = """
import js.reflect.unsafeCast
import js.union.JsUnion
import seskar.js.JsRawValue
import seskar.js.JsValue
import web.cssom.Globals
import web.cssom.Color
""".trimIndent()

private val CONSTANTS_IMPORTS = """
import js.reflect.unsafeCast
import web.cssom.*
""".trimIndent()

fun generateKotlinDeclarations(
    definitionsFile: File,
    sourceDir: File,
) {
    writeDeclarations(
        declarations = convertDefinitions(definitionsFile),
        sourceDir = sourceDir,
        pkg = "web.cssom",
        imports = COMMON_IMPORTS,
    )

    writeDeclarations(
        declarations = getConstants(),
        sourceDir = sourceDir,
        pkg = "web.cssom.constants",
        imports = CONSTANTS_IMPORTS,
    )

    writeDeclarations(
        declarations = mediaTypes(),
        sourceDir = sourceDir,
        pkg = "web.cssom.atrule",
        imports = MEDIA_IMPORTS + "\n" + COMMON_IMPORTS,
    )

    writeDeclarations(
        declarations = sequenceOf(NonStandardPseudos()),
        sourceDir = sourceDir,
        pkg = "web.cssom",
        imports = "",
    )
}

private fun writeDeclarations(
    declarations: Sequence<ConversionResult>,
    sourceDir: File,
    pkg: String,
    imports: String,
) {
    for ((name, body) in declarations) {
        val suppresses = buildList {
            if ("inline operator fun " in body)
                if (name != "$LENGTH.operators") {
                    add(DECLARATION_CANT_BE_INLINED)
                }

            if ("companion object" in body && "sealed external interface" in body)
                add(NESTED_CLASS_IN_EXTERNAL_INTERFACE)
        }

        val annotations = fileSuppress(suppresses)
        val finalPackage = when {
            name == "globals" -> "$pkg.globals"
            name.endsWith(".colors") -> "$pkg.colors"
            else -> pkg
        }
        val targetDir = sourceDir
            .resolve(finalPackage.replace(".", "/"))
            .also { it.mkdirs() }

        targetDir.resolve("$name.kt")
            .also { check(!it.exists()) { "Duplicated file: ${it.name}" } }
            .writeCode(
                fileContent(
                    annotations = annotations,
                    imports = imports,
                    body = body,
                    pkg = finalPackage,
                ),
            )
    }
}

private fun fileContent(
    annotations: String,
    imports: String,
    body: String,
    pkg: String,
): String {
    val result = sequenceOf(
        "// $GENERATOR_COMMENT",
        annotations,
        "package $pkg",
        imports,
        body,
    ).filter { it.isNotEmpty() }
        .joinToString("\n\n")

    return result
}
