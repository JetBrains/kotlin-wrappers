package karakum.browser

import karakum.common.CommentProvider
import karakum.common.sealedUnionBody

internal const val MIME_TYPE = "MimeType"
private val MIME_TYPE_RE = Regex("`([a-zA-Z0-9.+-]+/[a-zA-Z0-9.+-]+)`")

internal fun mimeType(): ConversionResult {
    val values = mdnContent("http/guides/mime_types/common_types/index.md")
        .lineSequence()
        .filter { it.startsWith("|") }
        .map { it.split('|')[3] }
        .flatMap { MIME_TYPE_RE.findAll(it) }
        .map { it.groupValues[1] }
        .toSortedSet()

    check(values.isNotEmpty()) { "No MIME types found in MDN's common types table" }

    val commentProvider = object : CommentProvider {
        private val url = "https://developer.mozilla.org/docs/Web/HTTP/Guides/MIME_types/Common_types"

        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference]($url)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String =
            """
            /**
             * [MDN Reference]($url#:~:text=$unionValue)
             */
            """.trimIndent()
    }

    val union = sealedUnionBody(
        name = MIME_TYPE,
        values = values.toList(),
        commentProvider = commentProvider,
    )

    val factory = """
    inline fun $MIME_TYPE(
        value: String,
    ): $MIME_TYPE =
        unsafeCast(value)
    """.trimIndent()

    return ConversionResult(
        name = MIME_TYPE,
        body = union + "\n\n" + factory,
        pkg = "web.mime",
    )
}
