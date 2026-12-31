// Automatically generated - do not modify!

package web.clipboard

import js.promise.await
import web.blob.Blob
import web.errors.DOMExceptionType.NotFoundError
import web.errors.JsThrows
import web.mime.MimeType

/**
 * The **`getType()`** method of the ClipboardItem interface returns a Promise that resolves with a Blob of the requested MIME type or an error if the MIME type is not found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ClipboardItem/getType)
 */
@JsThrows(NotFoundError::class)
suspend inline fun ClipboardItem.getType(type: MimeType): Blob {
    return getTypeAsync(
        type = type,
    ).await()
}
