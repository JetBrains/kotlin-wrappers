package karakum.browser

import karakum.common.CommentProvider
import karakum.common.sealedUnionBody

internal const val MIME_TYPE = "MimeType"
private val MIME_TYPE_RE = Regex("`([a-zA-Z0-9.+-]+/[a-zA-Z0-9.+-]+)`")

private const val MDN_URL = "https://developer.mozilla.org/docs/Web"
private const val IANA_URL = "https://www.iana.org/assignments/media-types"
private const val COMMON_TYPES_URL = "$MDN_URL/HTTP/Guides/MIME_types/Common_types"

private val ADDITIONAL_MIME_TYPES = setOf(
    "application/csp-report",
    "application/dash+xml",
    "application/javascript",
    "application/json-patch+json",
    "application/merge-patch+json",
    "application/problem+json",
    "application/reports+json",
    "application/rss+xml",
    "application/vnd.apple.mpegurl",
    "application/x-www-form-urlencoded",
    "application/xslt+xml",
    "audio/flac",
    "audio/opus",
    "image/jxl",
    "image/x-icon",
    "model/gltf+json",
    "model/gltf-binary",
    "multipart/byteranges",
    "multipart/form-data",
    "multipart/mixed",
    "text/event-stream",
    "text/uri-list",
    "text/vtt",
    "video/AV1",
    "video/H264",
    "video/VP8",
    "video/VP9",
    "video/quicktime",
)

private val MDN_MIME_PAGES = mapOf(
    "application/csp-report" to "$MDN_URL/HTTP/Guides/CSP",
    "application/reports+json" to "$MDN_URL/HTTP/Reference/Headers/Content-Security-Policy/report-to",
    "application/rss+xml" to "$MDN_URL/HTML/Reference/Attributes/rel",
    "application/x-www-form-urlencoded" to "$MDN_URL/HTTP/Reference/Methods/POST",
    "image/x-icon" to "$MDN_URL/Media/Guides/Formats/Image_types",
    "multipart/byteranges" to "$MDN_URL/HTTP/Guides/MIME_types",
    "multipart/form-data" to "$MDN_URL/HTTP/Reference/Methods/POST",
    "text/event-stream" to "$MDN_URL/API/EventSource",
    "text/uri-list" to "$MDN_URL/API/HTML_Drag_and_Drop_API/Drag_data_store",
)

internal fun mimeType(): ConversionResult {
    val mdnValues = mdnContent("http/guides/mime_types/common_types/index.md")
        .lineSequence()
        .filter { it.startsWith("|") }
        .map { it.split('|')[3] }
        .flatMap { MIME_TYPE_RE.findAll(it) }
        .map { it.groupValues[1] }
        .toSortedSet()

    check(mdnValues.isNotEmpty()) {
        "No MIME types found in MDN's common types table"
    }

    val commentProvider = object : CommentProvider {
        override fun getComment(name: String): String =
            """
            /**
             * [MDN Reference]($COMMON_TYPES_URL)
             *
             * [IANA Reference]($IANA_URL)
             */
            """.trimIndent()

        override fun getComment(name: String, unionValue: String): String {
            val page = if (unionValue in mdnValues) COMMON_TYPES_URL else MDN_MIME_PAGES[unionValue]
            val references = listOfNotNull(
                page?.let { "[MDN Reference]($it#:~:text=$unionValue)" },
                "[IANA Reference]($IANA_URL/$unionValue)",
            )
            return references.joinToString("\n *\n * ", "/**\n * ", "\n */")
        }
    }

    val union = sealedUnionBody(
        name = MIME_TYPE,
        values = (mdnValues + ADDITIONAL_MIME_TYPES).distinctBy { it.lowercase() }.sorted(),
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
