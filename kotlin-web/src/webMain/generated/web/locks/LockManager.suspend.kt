// Automatically generated - do not modify!

package web.locks

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.SecurityError
import web.errors.JsThrows

/**
 * The **`query()`** method of the LockManager interface returns a Promise that resolves with an object containing information about held and pending locks.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/LockManager/query)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(SecurityError::class)
suspend inline fun LockManager.query(): LockManagerSnapshot {
    return queryAsync().await()
}
