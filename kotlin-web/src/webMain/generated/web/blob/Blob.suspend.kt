// Automatically generated - do not modify!

package web.blob

import js.buffer.ArrayBuffer
import js.promise.await
import js.string.JsStrings.toKotlinString
import js.typedarrays.Uint8Array

/**
 * The **`arrayBuffer()`** method of the Blob interface returns a Promise that resolves with the contents of the blob as binary data contained in an ArrayBuffer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Blob/arrayBuffer)
 */
suspend inline fun Blob.arrayBuffer(): ArrayBuffer {
    return arrayBufferAsync().await()
}

/**
 * The **`bytes()`** method of the Blob interface returns a Promise that resolves with a Uint8Array containing the contents of the blob as an array of bytes.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Blob/bytes)
 */
suspend inline fun Blob.bytes(): Uint8Array<ArrayBuffer> {
    return bytesAsync().await()
}

/**
 * The **`text()`** method of the Blob interface returns a Promise that resolves with a string containing the contents of the blob, interpreted as UTF-8.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Blob/text)
 */
suspend inline fun Blob.text(): String {
    return textAsync().await().toKotlinString()
}
