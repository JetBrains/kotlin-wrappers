// Automatically generated - do not modify!

package web.screen

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * The **`lock()`** method of the ScreenOrientation interface locks the orientation of the containing document to the specified orientation.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ScreenOrientation/lock)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(SecurityError::class)
suspend inline fun ScreenOrientation.lock(orientation: OrientationLockType) {
    lockAsync(
        orientation = orientation,
    ).await()
}
