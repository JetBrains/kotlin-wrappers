package karakum.browser

import karakum.common.CommentProvider
import karakum.common.sealedUnionBody
import karakum.common.unionBodyByConstants
import karakum.common.unionConstant

internal const val AUTO_CAPITALIZE = "AutoCapitalize"
internal const val BLOCKING = "Blocking"
internal const val PRELOAD = "Preload"
internal const val INITIATOR_TYPE = "InitiatorType"
internal const val SELECTION_TYPE = "SelectionType"
internal const val FETCH_PRIORITY = "FetchPriority"
internal const val FORM_ENCTYPE = "FormEncType"
internal const val FORM_METHOD = "FormMethod"
internal const val HIDDEN = "Hidden"
internal const val REQUEST_METHOD = "RequestMethod"

internal val UNION_DATA_LIST = listOf(
    UnionData(
        name = "ButtonType",
        values = listOf(
            "submit",
            "reset",
            "button",
        ),
        pkg = "web.html",
        contentPath = "HTMLButtonElement/type",
    ),
    UnionData(
        name = "SelectType",
        values = listOf(
            "select-one",
            "select-multiple",
        ),
        pkg = "web.html",
        contentPath = "HTMLSelectElement/type",
    ),
    UnionData(
        name = PRELOAD,
        values = listOf(
            "none",
            "metadata",
            "auto",
        ),
        pkg = "web.html",
        contentPath = "HTMLMediaElement/preload",
    ),
    UnionData(
        name = "DropEffect",
        values = listOf(
            "none",
            "copy",
            "link",
            "move",
        ),
        pkg = "web.data",
        contentPath = "DataTransfer/dropEffect",
    ),
    UnionData(
        name = "AllowedEffect",
        values = listOf(
            "none",
            "copy",
            "copyLink",
            "copyMove",
            "link",
            "linkMove",
            "move",
            "all",
            "uninitialized",
        ),
        pkg = "web.data",
        contentPath = "DataTransfer/effectAllowed",
    ),
    UnionData(
        name = "CrossOrigin",
        values = listOf(
            "anonymous",
            "use-credentials",
        ),
        pkg = "web.http",
        contentPath = "HTMLScriptElement/crossOrigin",
    ),
)

internal fun htmlUnions(): Sequence<ConversionResult> =
    sequenceOf(
        ConversionResult(
            name = "DataTransferItemKind",
            body = unionBody(
                name = "DataTransferItemKind",
                contentPath = "DataTransferItem/kind",
            ),
            pkg = "web.data",
        ),
        ConversionResult(
            name = AUTO_CAPITALIZE,
            body = unionBody(
                name = AUTO_CAPITALIZE,
                contentPath = "HTMLElement/autocapitalize",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "OListType",
            body = olistTypeBody("OListType"),
            pkg = "web.html",
        ),
        ConversionResult(
            name = BLOCKING,
            body = sealedUnionBody(
                name = BLOCKING,
                values = listOf(
                    "render",
                ),
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = HIDDEN,
            body = unionBodyByConstants(
                name = HIDDEN,
                constants = listOf(
                    unionConstant(false),
                    unionConstant(true),
                    unionConstant("until-found"),
                ),
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = INITIATOR_TYPE,
            body = unionBody(
                name = INITIATOR_TYPE,
                contentPath = "PerformanceResourceTiming/initiatorType",
                additionalValues = listOf("other"),
            ),
            pkg = "web.performance",
        ),
        ConversionResult(
            name = SELECTION_TYPE,
            body = unionBody(
                name = SELECTION_TYPE,
                contentPath = "Selection/type",
            ),
            pkg = "web.selection",
        ),
        ConversionResult(
            name = FETCH_PRIORITY,
            body = unionBody(
                name = FETCH_PRIORITY,
                contentPath = "HTMLImageElement/fetchPriority",
            ),
            pkg = "web.http",
        ),
        ConversionResult(
            name = REQUEST_METHOD,
            body = requestMethodBody(REQUEST_METHOD),
            pkg = "web.http",
        ),
        ConversionResult(
            name = FORM_METHOD,
            body = sealedUnionBody(
                name = FORM_METHOD,
                values = listOf(
                    "get",
                    "dialog",
                    "post",
                ),
            ),
            pkg = "web.form",
        ),
        ConversionResult(
            name = FORM_ENCTYPE,
            body = sealedUnionBody(
                name = FORM_ENCTYPE,
                values = listOf(
                    "application/x-www-form-urlencoded",
                    "multipart/form-data",
                    "application/json",
                    "text/plain",
                ),
            ),
            pkg = "web.form",
        ),
        ConversionResult(
            name = "EnterKeyHint",
            body = unionBody(
                name = "EnterKeyHint",
                contentPath = "HTMLElement/enterKeyHint",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "ImageDecoding",
            body = unionBody(
                name = "ImageDecoding",
                contentPath = "HTMLImageElement/decoding",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "InputMode",
            body = unionBody(
                name = "InputMode",
                contentPath = "HTMLElement/inputMode",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "InputType",
            body = inputTypeBody("InputType"),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "Loading",
            body = unionBody(
                "Loading",
                "HTMLImageElement/loading",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "ClosedBy",
            body = unionBody(
                "ClosedBy",
                "HTMLDialogElement/closedBy",
            ),
            pkg = "web.html",
        ),
        ConversionResult(
            name = "PointerType",
            body = unionBody(
                "PointerType",
                "PointerEvent/pointerType",
            ),
            pkg = "web.pointer",
        ),
    ).plus(UNION_DATA_LIST.map { it.toConversionResult() })

private fun olistTypeBody(name: String): String {
    val commentProvider = object : CommentProvider {
        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/HTML/Reference/Elements/ol#type)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String =
            getComment(name)
    }

    val values = MDN.root.resolve("html/reference/elements/ol/index.md")
        .readText()
        .substringAfter("\n  - : Sets the numbering type:\n", "")
        .lineSequence()
        .map { line -> line.removePrefix("    - ").takeIf { it != line } ?: "" }
        .takeWhile { it.isNotEmpty() }
        .map { it.substringBefore(" ") }
        .map { it.removeSurrounding("`") }
        .toList()

    require(values.isNotEmpty()) {
        "Missing ordered list types in MDN"
    }

    return sealedUnionBody(
        name = name,
        values = values,
        commentProvider = commentProvider,
    )
}

private fun inputTypeBody(name: String): String {
    val commentProvider = object : CommentProvider {
        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/HTML/Reference/Elements/input#input_types)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/HTML/Reference/Elements/input/${unionValue.lowercase()})
             */
            """.trimIndent()
    }

    val values = MDN.root.resolve("html/reference/elements/input")
        .listFiles { it.isDirectory }
        .map { it.name }
        .sorted()

    return sealedUnionBody(
        name = name,
        values = values,
        commentProvider = commentProvider,
    )
}

private fun requestMethodBody(name: String): String {
    val commentProvider = object : CommentProvider {
        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/HTTP/Reference/Methods)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/HTTP/Reference/Methods/$unionValue)
             */
            """.trimIndent()
    }

    val values = MDN.root.resolve("http/reference/methods")
        .listFiles { it.isDirectory }
        .map { it.name.uppercase() }
        .minus("TRACE")
        .sorted()

    return sealedUnionBody(
        name = name,
        values = values,
        commentProvider = commentProvider,
    )
}

private fun getContent(
    contentPath: String,
): String =
    getApiDirectory(contentPath)!!
        .resolve("index.md")
        .readText()

private fun unionValues(
    contentPath: String,
): List<String> =
    getContent(contentPath)
        .substringAfter("## Value\n", "")
        .substringBefore("\n#")
        .splitToSequence("\n")
        .mapNotNull { line -> line.removePrefix("- ").takeIf { it != line } }
        // PerformanceResourceTiming.initiatorType:
        // `icon` {{non-standard_inline}}
        .map { it.substringBefore(" {{") }
        .flatMap { it.splitToSequence(" or ") }
        .map { it.removeSurrounding("`") }
        .map { it.removeSurrounding("\"") }
        .map { it.removeSurrounding("'") }
        .toList()

private fun findUnionValues(
    contentPath: String,
): List<String> {
    val content = getContent(contentPath)

    content
        .substringAfter("## Value\n", "")
        .substringBefore("\n#")
        .substringAfter("value is one of ", "")
        .substringBefore(".", "")
        .splitToSequence("`")
        .filterIndexed { index, _ -> index % 2 == 1 }
        .toList()
        .takeIf { it.isNotEmpty() }
        ?.let { return it }

    return content
        .substringAfter("the following values\nas a string:", "")
        .substringBefore("\n#", "")
        .splitToSequence("\n- ")
        .drop(1)
        .map { it.substringBefore(" ") }
        .map { it.removeSurrounding("`") }
        .map { it.removeSurrounding("'") }
        .toList()
}

private fun unionBody(
    name: String,
    contentPath: String,
    additionalValues: List<String> = emptyList(),
): String {
    val listedValues = unionValues(contentPath)
    val values = listedValues.ifEmpty { findUnionValues(contentPath) } + additionalValues

    val commentProvider = object : CommentProvider {
        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/API/$contentPath#value)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String {
            val hash = if (unionValue !in listedValues)
                ":~:text=$unionValue"
            else
                unionValue.lowercase()

            return """
            /**
             * [MDN Reference](https://developer.mozilla.org/docs/Web/API/$contentPath#$hash)
             */
            """.trimIndent()
        }
    }

    return sealedUnionBody(
        name = name,
        values = values,
        commentProvider = commentProvider,
    )
}
