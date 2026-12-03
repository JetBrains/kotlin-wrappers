package karakum.cesium

internal class Enum(
    override val source: Definition,
) : Declaration(), IEnum {
    override val name: String =
        source.defaultName

    override fun toCode(): String =
        toCode(true)

    fun toCode(
        top: Boolean,
        link: DocLink = DocLink(this),
    ): String {
        val rawBody = source.body
            .substringAfter("{")
            .substringBeforeLast("}")
            .trim()

        val body = if (rawBody.isNotEmpty()) {
            source.body
                .substringAfter("\n    ")
                .removeSuffix("}")
                .replace(",\n     *", "__COMMA__\n     *")
                .split(Regex(""",\n\s+"""))
                .asSequence()
                .map { it.replace("__COMMA__\n", ",\n") }
                .flatMap { parseTopDefinition(it) }
                .map { EnumConstant(it, this) }
                .joinToString("\n\n") {
                    it.toCode()
                }
        } else ""

        val header = if (top) DEFAULT_PACKAGE else ""
        val modifier = if (top) "external " else ""
        val classBody = if (body.isNotEmpty()) {
            " {\ncompanion object {\n\n$body\n}\n}"
        } else ""

        return header +
                source.doc(link) +
                "\n" +
                "/* enum */\n" +
                "${modifier}class $name\n" +
                "private constructor()$classBody"
    }

    companion object {
        const val PREFIX = "export enum "
        const val CONST_PREFIX = "export const enum "
    }
}

internal class EnumConstant(
    override val source: Definition,
    private val parent: Enum,
) : Declaration() {
    private val rawName: String =
        source.body.split(" = ")[0]

    private val jsName: String? =
        if (rawName.startsWith('"')) {
            rawName.removeSurrounding("\"")
        } else null

    override val name: String =
        if (jsName != null) {
            if (jsName[0].isDigit()) "_$jsName" else jsName
        } else rawName

    private val value: String =
        source.body.split(" = ")[1]

    override fun toCode(): String {
        val doc = run {
            val originalDoc = source.doc()
            val docValue = when {
                value.startsWith("WebGLConstants.")
                    -> "[${value.replace("WebGLConstants.", "WebGL2RenderingContext.")}]"
                value.toIntOrNull() != null -> "`$value`"
                value.startsWith('"') -> "`$value`"
                else -> TODO("Unable to calculate doc value for value '$value'")
            }

            if (originalDoc.isNotBlank()) {
                originalDoc.replace("*/", "*\n* Value - $docValue\n*/")
            } else {
                """
                /**
                 * Value - $docValue
                 */
                """.trimIndent()
            }
        }

        val jsNameAnnotation = if (jsName != null && jsName != name) {
            "@JsName(\"$jsName\")\n"
        } else ""
        val body = "${jsNameAnnotation}val $name: ${parent.name}"

        return "$doc\n$body"
    }
}
