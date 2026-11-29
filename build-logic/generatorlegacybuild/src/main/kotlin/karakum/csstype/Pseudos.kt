package karakum.csstype

import karakum.common.ConversionResult

internal fun convertPseudos(
    name: String,
    source: String,
): ConversionResult =
    when (name) {
        "SimplePseudos" -> convertPseudos(name, source, ::convertSimplePseudo)
        "AdvancedPseudos" -> convertPseudos(name, source, ::convertAdvancedPseudo)
        else -> TODO("Method for `$name`")
    }

internal fun convertSimplePseudo(
    selector: String,
    kdoc: String,
): String = """
$kdoc
inline val `$selector`: $SELECTOR
    get() = Selector("$selector")
""".trimIndent()

internal fun convertAdvancedPseudo(
    selector: String,
    kdoc: String,
): String =
    sequenceOf(SELECTOR, "String")
        .joinToString("\n\n") { type ->
            """
            $kdoc
            context(_: Rules<T>)
            inline fun <T : JsAny> `$selector`(
                selector: $type,
                block: T.() -> Unit,
            ) {
                "$selector(${'$'}selector)"(block)
            }
            """.trimIndent()
        }

private fun convertPseudos(
    name: String,
    source: String,
    method: (selector: String, kdoc: String) -> String,
): ConversionResult {
    val body = source.substringAfter("=\n")
        .substringBefore(";")
        .trimIndent()
        .trimMargin("| ")
        .split("\n")
        .toUnionValues()
        // deprecated
        .filter { it != ":matches()" }
        .distinctBy { it.removePrefix("::").removePrefix(":") }
        .flatMap { sequenceOf("&$it", it) }
        .joinToString("\n\n") { selector ->
            method(selector, selectorKDoc(selector))
        }

    return ConversionResult(
        name = name,
        body = body,
    )
}

internal fun selectorKDoc(
    selector: String,
): String {
    if (selector.startsWith("&"))
        return selectorKDoc(selector.removePrefix("&"))

    return """
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Selectors/$selector)
     */
    """.trimIndent()
}
