// Automatically generated - do not modify!

package web.html

import js.promise.await
import web.errors.DOMExceptionType.EncodingError
import web.errors.JsThrows

/**
 * The **`decode()`** method of the HTMLImageElement interface returns a Promise that resolves once the image is decoded and is safe to be appended to the DOM.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HTMLImageElement/decode)
 */
@JsThrows(EncodingError::class)
suspend inline fun HTMLImageElement.decode() {
    decodeAsync().await()
}
