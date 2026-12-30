// Automatically generated - do not modify!

package web.push

import js.promise.await

/**
 * The **`unsubscribe()`** method of the PushSubscription interface returns a Promise that resolves to a boolean value when the current subscription is successfully unsubscribed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushSubscription/unsubscribe)
 */
suspend inline fun PushSubscription.unsubscribe(): Boolean {
    return unsubscribeAsync().await().toBoolean()
}
