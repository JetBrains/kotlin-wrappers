package karakum.browser

import karakum.common.SuspendExtensionsCollector

private val SUSPEND_MARKER = "-------SUSPEND MARKER-------"

internal fun suspendBlocks(
    vararg values: String,
): String {
    val content = values.asSequence()
        .filter { it.isNotEmpty() }
        .joinToString("\n")
        .ifEmpty { return "" }

    return sequenceOf(
        SUSPEND_MARKER,
        content,
        SUSPEND_MARKER,
    ).joinToString("\n")
}

internal fun ConversionResult.extractSuspendMembers(): Sequence<ConversionResult> {
    if (SUSPEND_MARKER !in body)
        return sequenceOf(this)

    val newBody = sequenceOf(
        body.substringBefore(SUSPEND_MARKER, ""),
        body.substringAfterLast(SUSPEND_MARKER, ""),
    ).filter { it.isNotEmpty() }
        .map { it.trim() }
        .joinToString("\n")

    val suspendBody = body
        .substringAfter(SUSPEND_MARKER, "")
        .substringBefore(SUSPEND_MARKER, "")
        .trim()

    return sequenceOf(
        copy(body = newBody),
        copy(name = "$name.suspend", body = suspendBody),
    )
}

internal class BrowserSuspendExtensionsCollector private constructor(
    parentName: String?,
    parentTypeParameters: String?,
) : SuspendExtensionsCollector(parentName, parentTypeParameters) {

    override fun getResult(): String {
        val extensions = super.getResult()
        return when (parentName) {
            "CustomElementRegistry" -> extensions.replace(
                "CustomElementRegistry.whenDefined(name: String): CustomElementConstructor",
                "<T : HTMLElement> CustomElementRegistry.whenDefined(name: TagName<T>): CustomElementConstructor<T>",
            )

            "Clients" -> extensions.replace("matchAllAsync()", "matchAllAsync<T>()")
            else -> extensions
        }
    }

    companion object {
        /**
         * Returned collector will generate suspend extensions to the `parentName`.
         */
        fun forParent(parentName: String, parentTypeParameters: String?): BrowserSuspendExtensionsCollector {
            return BrowserSuspendExtensionsCollector(parentName, parentTypeParameters)
        }

        /**
         * Returned collector will generate regular suspend functions.
         */
        fun forGlobal(): BrowserSuspendExtensionsCollector {
            return BrowserSuspendExtensionsCollector(null, null)
        }
    }
}
