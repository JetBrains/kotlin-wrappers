// Automatically generated - do not modify!

package web.codecs

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows
import web.mime.MimeType

/**
 * The **`decode()`** method of the ImageDecoder interface enqueues a control message to decode the frame of an image.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ImageDecoder/decode)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun ImageDecoder.decode(): ImageDecodeResult {
    return decodeAsync().await()
}

/**
 * The **`decode()`** method of the ImageDecoder interface enqueues a control message to decode the frame of an image.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ImageDecoder/decode)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun ImageDecoder.decode(options: ImageDecodeOptions): ImageDecodeResult {
    return decodeAsync(
        options = options,
    ).await()
}

/**
 * The **`ImageDecoder.isTypeSupported()`** static method checks if a given MIME type can be decoded by the user agent.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ImageDecoder/isTypeSupported_static)
 */
suspend inline fun ImageDecoder.Companion.isTypeSupported(type: MimeType): Boolean {
    return isTypeSupportedAsync(
        type = type,
    ).await().toBoolean()
}
