// Automatically generated - do not modify!

package web.http

import js.buffer.ArrayBuffer
import js.promise.await
import js.string.JsStrings.toKotlinString
import js.typedarrays.Uint8Array
import web.blob.Blob
import web.errors.DOMExceptionType.AbortError
import web.errors.JsThrows
import web.form.FormData

/**
 * The **`arrayBuffer()`** method of the Request interface reads the request body and returns it as a promise that resolves with an ArrayBuffer.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/arrayBuffer)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.arrayBuffer(): ArrayBuffer {
    return arrayBufferAsync().await()
}

/**
 * The **`blob()`** method of the Request interface reads the request body and returns it as a promise that resolves with a Blob.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/blob)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.blob(): Blob {
    return blobAsync().await()
}

/**
 * The **`bytes()`** method of the Request interface reads the request body and returns it as a promise that resolves with a Uint8Array.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/bytes)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.bytes(): Uint8Array<ArrayBuffer> {
    return bytesAsync().await()
}

/**
 * The **`formData()`** method of the Request interface reads the request body and returns it as a promise that resolves with a FormData object.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/formData)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.formData(): FormData {
    return formDataAsync().await()
}

/**
 * The **`json()`** method of the Request interface reads the request body and returns it as a promise that resolves with the result of parsing the body text as JSON.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/json)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.json(): JsAny? {
    return jsonAsync().await()
}

/**
 * The **`text()`** method of the Request interface reads the request body and returns it as a promise that resolves with a String. The response is always decoded using UTF-8.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Request/text)
 */
@JsThrows(AbortError::class)
suspend inline fun Body.text(): String {
    return textAsync().await().toKotlinString()
}
