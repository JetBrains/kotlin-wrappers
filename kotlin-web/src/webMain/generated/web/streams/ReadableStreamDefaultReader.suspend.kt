// Automatically generated - do not modify!

package web.streams

import js.promise.await

/**
 * The **`read()`** method of the ReadableStreamDefaultReader interface returns a Promise providing access to the next chunk in the stream's internal queue.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStreamDefaultReader/read)
 */
suspend inline fun <R : JsAny?> ReadableStreamDefaultReader<R>.read(): ReadableStreamReadResult<R> {
    return readAsync().await()
}
