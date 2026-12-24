package karakum.csstype

import karakum.common.ConversionResult
import karakum.common.GENERATOR_COMMENT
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
import kotlinx.js.JsPlainObject
import web.cssom.Color
import web.cssom.Globals
import web.cssom.LengthType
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
        declarations = getFunctions(),
        sourceDir = sourceDir,
        pkg = "web.cssom.functions",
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
        val finalPackage = when {
            name == "globals" -> "$pkg.globals"
            name == "lengths" -> "$pkg.length"
            name.endsWith(".colors") -> "$pkg.color"
            else -> pkg
        }
        val targetDir = sourceDir
            .resolve(finalPackage.replace(".", "/"))
            .also { it.mkdirs() }

        targetDir.resolve("$name.kt")
            .also { check(!it.exists()) { "Duplicated file: ${it.name}" } }
            .writeCode(
                fileContent(
                    imports = imports,
                    body = body,
                    pkg = finalPackage,
                ),
            )
    }
}

private fun fileContent(
    imports: String,
    body: String,
    pkg: String,
): String {
    val result = sequenceOf(
        "// $GENERATOR_COMMENT",
        "package $pkg",
        imports,
        body,
    ).filter { it.isNotEmpty() }
        .joinToString("\n\n")

    return result
}
