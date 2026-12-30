// Automatically generated - do not modify!

package web.streams

import js.errors.JsError
import js.promise.await

/**
 * The **`abort()`** method of the WritableStreamDefaultWriter interface aborts the stream, signaling that the producer can no longer successfully write to the stream and it is to be immediately moved to an error state, with any queued writes discarded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStreamDefaultWriter/abort)
 */
suspend inline fun <W : JsAny?> WritableStreamDefaultWriter<W>.abort() {
    abortAsync().await()
}

/**
 * The **`abort()`** method of the WritableStreamDefaultWriter interface aborts the stream, signaling that the producer can no longer successfully write to the stream and it is to be immediately moved to an error state, with any queued writes discarded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStreamDefaultWriter/abort)
 */
suspend inline fun <W : JsAny?> WritableStreamDefaultWriter<W>.abort(reason: JsError?) {
    abortAsync(
        reason = reason,
    ).await()
}

/**
 * The **`close()`** method of the WritableStreamDefaultWriter interface closes the associated writable stream.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStreamDefaultWriter/close)
 */
suspend inline fun <W : JsAny?> WritableStreamDefaultWriter<W>.close() {
    closeAsync().await()
}

/**
 * The **`write()`** method of the WritableStreamDefaultWriter interface writes a passed chunk of data to a WritableStream and its underlying sink, then returns a Promise that resolves to indicate the success or failure of the write operation.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStreamDefaultWriter/write)
 */
suspend inline fun <W : JsAny?> WritableStreamDefaultWriter<W>.write(chunk: W) {
    writeAsync(
        chunk = chunk,
    ).await()
}
