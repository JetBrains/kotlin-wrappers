// Automatically generated - do not modify!

package web.streams

import js.errors.JsError
import js.promise.await
import web.abort.unsafeAbortable
import web.coroutines.await

/**
 * The **`cancel()`** method of the ReadableStream interface returns a Promise that resolves when the stream is canceled.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStream/cancel)
 */
suspend inline fun <R : JsAny?> ReadableStream<R>.cancel() {
    cancelAsync().await()
}

/**
 * The **`cancel()`** method of the ReadableStream interface returns a Promise that resolves when the stream is canceled.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStream/cancel)
 */
suspend inline fun <R : JsAny?> ReadableStream<R>.cancel(reason: JsError?) {
    cancelAsync(
        reason = reason,
    ).await()
}

/**
 * The **`pipeTo()`** method of the ReadableStream interface pipes the current ReadableStream to a given WritableStream and returns a Promise that fulfills when the piping process completes successfully, or rejects if any errors were encountered.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStream/pipeTo)
 */
suspend fun <R : JsAny?> ReadableStream<R>.pipeTo(
    destination: WritableStream<R>,
) {
    await { signal ->
        pipeToAsync(
            destination = destination,
            options = unsafeAbortable(signal),
        )
    }
}

/**
 * The **`pipeTo()`** method of the ReadableStream interface pipes the current ReadableStream to a given WritableStream and returns a Promise that fulfills when the piping process completes successfully, or rejects if any errors were encountered.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStream/pipeTo)
 */
suspend fun <R : JsAny?> ReadableStream<R>.pipeTo(
    destination: WritableStream<R>,
    options: StreamPipeOptions,
) {
    await { signal ->
        pipeToAsync(
            destination = destination,
            options = unsafeAbortable(options, signal),
        )
    }
}
