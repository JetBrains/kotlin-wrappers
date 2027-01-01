package karakum.react

import karakum.common.GENERATOR_COMMENT
import karakum.common.writeCode
import karakum.events.EventDataRegistry
import java.io.File

private val ARIA_IMPORTS = """
import react.dom.aria.AriaAttributes
import web.aria.AriaRole
""".trimIndent()

private val DOM_TYPES = setOf(
    "DOMAttributes",
    "DangerouslySetInnerHTML",
)

private val DOM_IMPORTS = """
import react.ActionOrString
import react.dom.DOMAttributes
import react.dom.FormAction
import web.cssom.AlignmentBaseline
import web.cssom.ColorInterpolationFilters
import web.cssom.DominantBaseline
import web.cssom.FillRule
import web.cssom.StrokeLinecap
import web.cssom.StrokeLinejoin
import web.cssom.TextAnchor
import web.dom.DataTestId
import web.dom.ElementId
import web.form.FormData
import web.form.FormEncType
import web.html.EnterKeyHint
import web.html.InputType
import web.html.Loading
import web.http.ReferrerPolicy
import web.mime.MimeType
import web.window.WindowTarget
import web.window.WindowName
import web.html.ImageDecoding
import web.keyboard.KeyCode
import web.html.AutoCapitalize
import web.html.InputMode
import web.html.ButtonType
import web.html.OListType
import web.autofill.AutoFill
import web.popover.Popover
import web.popover.PopoverTargetAction
import web.svg.RepeatCount
""".trimIndent()

private val UNION_IMPORTS = """
import js.union.JsUnion
import js.reflect.unsafeCast
""".trimIndent()

private val EXCLUDED_TYPES = setOf(
    "ButtonType",
    "ImgDecoding",
    "InputMode",
    "ModifierKey",
    "SVGTextElementAttributes",
    "SVGLineElementAttributes",
    "AutoFillNormalField",
    "AutoFillCredentialField",
    "AutoFillContactKind",
    "AutoFillContactField",
    "AutoFillBase",
    "AutoFillAddressKind",
    "HTMLElementType",
    "SVGElementType",
    "OldState",
    "NewState",
    "Popover",
    "PopoverTargetAction",
).plus(
    DOM_IMPORTS.splitToSequence("\n")
        .map { it.substringAfter("import web.cssom.", "") }
        .filter { it.isNotEmpty() },
)

fun generateKotlinDeclarations(
    definitionsFile: File,
    eventsSourceFile: File,
    sourceDir: File,
) {
    EventDataRegistry.sourceFile = eventsSourceFile

    for ((name, body, pkg) in convertDefinitions(definitionsFile)) {
        if (name in EXCLUDED_TYPES) {
            continue
        }

        val finalPkg = when {
            name == "AriaAttributes" -> Package.ARIA
            name in DOM_TYPES -> Package.DOM
            "SVG" in name -> Package.SVG
            else -> pkg
        }

        val content = when (finalPkg) {
            Package.HTML,
            Package.SVG,
            Package.DOM,
                -> sequenceOf(
                ARIA_IMPORTS,
                DOM_IMPORTS,
                UNION_IMPORTS,
                body,
            ).joinToString("\n")

            Package.ARIA,
                -> sequenceOf(
                """
                import web.aria.*
                import web.dom.ElementId
                """.trimIndent(),
                body,
            ).joinToString("\n\n")

            else -> UNION_IMPORTS + "\n" + body
        }

        val targetDir = sourceDir.resolve(finalPkg.path)
            .also { it.mkdirs() }

        targetDir.resolve("${name}.kt")
            .writeCode(fileContent(finalPkg, content))
    }
}

private fun fileContent(
    pkg: Package,
    body: String,
): String {
    return sequenceOf(
        "// $GENERATOR_COMMENT",
        pkg.pkg,
        body,
    ).filter { it.isNotEmpty() }
        .joinToString("\n\n")
}
