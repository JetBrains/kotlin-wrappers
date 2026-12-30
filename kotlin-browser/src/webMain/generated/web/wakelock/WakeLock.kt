// Automatically generated - do not modify!

package web.wakelock

import js.promise.Promise
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows

/**
 * The **`WakeLock`** interface of the Screen Wake Lock API can be used to request a lock that prevents device screens from dimming or locking when an application needs to keep running.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WakeLock)
 */
open external class WakeLock
private constructor() {
    /**
     * The **`request()`** method of the WakeLock interface returns a Promise that fulfills with a WakeLockSentinel object if the system screen wake lock is granted.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WakeLock/request)
     */
    @JsThrows(NotAllowedError::class)
    @JsName("request")
    open fun requestAsync(type: WakeLockType = definedExternally): Promise<WakeLockSentinel>
}
