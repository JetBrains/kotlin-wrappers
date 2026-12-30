// Automatically generated - do not modify!

package web.wakelock

import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows

/**
 * The **`request()`** method of the WakeLock interface returns a Promise that fulfills with a WakeLockSentinel object if the system screen wake lock is granted.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WakeLock/request)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun WakeLock.request(): WakeLockSentinel {
    return requestAsync().await()
}

/**
 * The **`request()`** method of the WakeLock interface returns a Promise that fulfills with a WakeLockSentinel object if the system screen wake lock is granted.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WakeLock/request)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun WakeLock.request(type: WakeLockType): WakeLockSentinel {
    return requestAsync(
        type = type,
    ).await()
}
