// Automatically generated - do not modify!

package web.badging

import js.numbers.UInt53
import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/clearAppBadge)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(SecurityError::class)
suspend inline fun NavigatorBadge.clearAppBadge() {
    clearAppBadgeAsync().await()
}

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/setAppBadge)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(SecurityError::class)
suspend inline fun NavigatorBadge.setAppBadge() {
    setAppBadgeAsync().await()
}

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/setAppBadge)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(SecurityError::class)
suspend inline fun NavigatorBadge.setAppBadge(contents: UInt53) {
    setAppBadgeAsync(
        contents = contents,
    ).await()
}
