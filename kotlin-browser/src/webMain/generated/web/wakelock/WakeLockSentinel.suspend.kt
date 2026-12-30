// Automatically generated - do not modify!

package web.wakelock

import js.promise.await

/**
 * The **`release()`** method of the WakeLockSentinel interface releases the WakeLockSentinel, returning a Promise that is resolved once the sentinel has been successfully released.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WakeLockSentinel/release)
 */
suspend inline fun WakeLockSentinel.release() {
    releaseAsync().await()
}
