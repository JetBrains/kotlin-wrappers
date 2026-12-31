package web.mcp

import kotlinx.js.JsPlainObject
import web.experimental.ExperimentalWebApi
import web.mime.MimeType

/**
 * Binary resource contents encoded as base64.
 */
@JsPlainObject
@ExperimentalWebApi
external interface BlobResourceContents :
    ResourceContents {
    /**
     * Canonical resource URI.
     */
    override var uri: String

    /**
     * Optional MIME type.
     */
    override var mimeType: MimeType?

    /**
     * Base64-encoded binary payload.
     */
    var blob: String
}
