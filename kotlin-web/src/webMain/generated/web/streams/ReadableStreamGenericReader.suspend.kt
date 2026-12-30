// Automatically generated - do not modify!

package web.streams

import js.errors.JsError
import js.promise.await

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStreamBYOBReader/cancel)
 */
suspend inline fun ReadableStreamGenericReader.cancel() {
    cancelAsync().await()
}

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ReadableStreamBYOBReader/cancel)
 */
suspend inline fun ReadableStreamGenericReader.cancel(reason: JsError?) {
    cancelAsync(
        reason = reason,
    ).await()
}
