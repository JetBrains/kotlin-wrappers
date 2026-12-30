// Automatically generated - do not modify!

package web.streams

import js.errors.JsError
import js.promise.await

/**
 * The **`abort()`** method of the WritableStream interface aborts the stream, signaling that the producer can no longer successfully write to the stream and it is to be immediately moved to an error state, with any queued writes discarded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStream/abort)
 */
suspend inline fun <W : JsAny?> WritableStream<W>.abort() {
    abortAsync().await()
}

/**
 * The **`abort()`** method of the WritableStream interface aborts the stream, signaling that the producer can no longer successfully write to the stream and it is to be immediately moved to an error state, with any queued writes discarded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStream/abort)
 */
suspend inline fun <W : JsAny?> WritableStream<W>.abort(reason: JsError?) {
    abortAsync(
        reason = reason,
    ).await()
}

/**
 * The **`close()`** method of the WritableStream interface closes the associated stream. All chunks written before this method is called are sent before the returned promise is fulfilled.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WritableStream/close)
 */
suspend inline fun <W : JsAny?> WritableStream<W>.close() {
    closeAsync().await()
}
