package karakum.browser

// TEMP WA for https://youtrack.jetbrains.com/issue/KT-91505

internal val SAFE_MIXINS: Set<String> = setOf(
    "AbstractWorker",
    "ARIAMixin",
    "GlobalEventHandlers",
    "LinkStyle",
    "MessageEventTarget",
    "Mixins",
    "NonDocumentTypeChildNode",
    "Slottable",
    "WindowEventHandlers",
)

private class Overrider(
    private val map: Map<String, String>,
) {
    fun getOverrides(
        name: String,
        parentName: String,
    ): String? =
        map[parentName] ?: getCollectionOverrides(name, parentName)
}

internal fun List<ConversionResult>.withMixinOverrides(): List<ConversionResult> {
    val overrider = asSequence()
        .filter { IDLRegistry.isMixin(it.name) }
        .filter { it.name !in SAFE_MIXINS }
        .filter { it.name != "GenericTransformStream" }
        .filter { it.name != "NonElementParentNode" }
        .associate { it.name to getOverrides(it) }
        .let { Overrider(it) }

    return map { withOverrides(it, overrider) }
}

private fun getOverrides(
    result: ConversionResult,
): String {
    val overrides = result.body
        .replace(" = definedExternally", "")
        .replace("\nval ", "\noverride val ")
        .replace("\nvar ", "\noverride var ")
        .replace("\nfun ", "\noverride fun ")
        .substringAfter("{\n", "")
        .substringBefore("\n}", "")
        .splitToSequence("\n")
        .filter { !it.startsWith("/*") }
        .filter { !it.startsWith(" *") }
        .filter { !it.startsWith("@") }
        .joinToString("\n")

    return "/* `${result.name}` overrides */\n\n$overrides"
}

private fun withOverrides(
    result: ConversionResult,
    overrider: Overrider,
): ConversionResult {
    val body = result.body
    val overrides = body
        .substringAfter("external class ", "")
        .substringBefore(" {\n")
        .let { str ->
            sequenceOf(":\n", "):", ") :")
                .map { str.substringAfter(it, "") }
                .firstOrNull { it.isNotEmpty() }
                ?: ""
        }
        .splitToSequence(",\n")
        .map { it.trim() }
        .mapNotNull { overrider.getOverrides(result.name, it) }
        .joinToString("\n\n")
        .ifEmpty { return result }

    val newBody = if ("\ncompanion object" in body) {
        body.replaceFirst("\ncompanion object", "\n\n$overrides\ncompanion object")
    } else {
        body.replaceFirst("\n}", "\n\n$overrides\n}")
            .takeIf { it != body }
            ?: "$body {\n\n$overrides\n}\n"
    }

    require(newBody != body) {
        "No overrides added to ${result.name}"
    }

    return result.copy(body = newBody)
}
