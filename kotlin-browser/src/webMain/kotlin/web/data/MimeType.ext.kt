package web.data

import js.reflect.unsafeCast
import web.mime.MimeType

/**
 * Marker in [DataTransfer.types] indicating that the transferred data includes files.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransfer/types#value)
 */
inline val MimeType.Companion.Files: MimeType
    get() = unsafeCast("Files")
