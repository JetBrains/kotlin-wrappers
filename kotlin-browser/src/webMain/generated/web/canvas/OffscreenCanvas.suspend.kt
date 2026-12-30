// Automatically generated - do not modify!

package web.canvas

import js.promise.await
import web.blob.Blob
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * The **`OffscreenCanvas.convertToBlob()`** method creates a Blob object representing the image contained in the canvas.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/OffscreenCanvas/convertToBlob)
 */
@JsThrows(EncodingError::class)
@JsThrows(IndexSizeError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(SecurityError::class)
suspend inline fun OffscreenCanvas.convertToBlob(): Blob {
    return convertToBlobAsync().await()
}

/**
 * The **`OffscreenCanvas.convertToBlob()`** method creates a Blob object representing the image contained in the canvas.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/OffscreenCanvas/convertToBlob)
 */
@JsThrows(EncodingError::class)
@JsThrows(IndexSizeError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(SecurityError::class)
suspend inline fun OffscreenCanvas.convertToBlob(options: ImageEncodeOptions): Blob {
    return convertToBlobAsync(
        options = options,
    ).await()
}
