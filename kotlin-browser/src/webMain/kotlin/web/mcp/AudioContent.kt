package web.mcp

import kotlinx.js.JsPlainObject
import web.experimental.ExperimentalWebApi
import web.mime.MimeType

/**
 * Base64-encoded audio content.
 */
@JsPlainObject
@ExperimentalWebApi
external interface AudioContent :
    ContentBlock {
    /**
     * Discriminator for audio content.
     */
    override var type: String /* 'audio' */

    /**
     * Base64 payload.
     */
    var data: String

    /**
     * MIME type for the encoded audio.
     */
    var mimeType: MimeType
}
