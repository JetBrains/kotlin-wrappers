package karakum.csstype

import karakum.common.ConversionResult

private val EXTENDED_SELECTORS = mapOf(
    "::cue" to "CueSelector",
    "::cue-region" to "CueRegionSelector",
    ":host" to "HostSelector",
)

internal fun convertPseudos(
    name: String,
    source: String,
): ConversionResult =
    when (name) {
        "SimplePseudos" -> convertPseudos(name, source, ::convertSimplePseudo)
        "AdvancedPseudos" -> convertPseudos(name, source, ::convertAdvancedPseudo)
        else -> TODO("Method for `$name`")
    }

internal fun convertPseudo(
    selector: String,
    type: String,
    factory: String,
): String {
    val kdoc = selectorKDoc(selector)

    return buildList {
        if (type != factory)
            add(
                """
                external interface $type :
                    $SELECTOR,
                    $SELECTOR_FACTORY
                """.trimIndent(),
            )

        sequenceOf("&$selector", selector)
            .mapTo(this) {
                """
                inline val `$it`: $type
                    get() = $factory("$it")
                """.trimIndent()
            }
    }.flatMap { sequenceOf(kdoc, it) }
        .joinToString("\n")
}

internal fun convertSimplePseudo(
    selector: String,
): String? =
    if (!EXTENDED_SELECTORS.containsKey(selector)) {
        convertPseudo(selector, SELECTOR, SELECTOR)
    } else null

internal fun convertAdvancedPseudo(
    selector: String,
): String {
    val customType = EXTENDED_SELECTORS[selector]

    return convertPseudo(
        selector = selector,
        type = customType ?: SELECTOR_FACTORY,
        factory = if (customType != null) "unsafeCast" else SELECTOR_FACTORY,
    )
}

private fun convertPseudos(
    name: String,
    source: String,
    method: (selector: String) -> String?,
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
        .mapNotNull { method(it) }
        .joinToString("\n\n")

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
