// Automatically generated - do not modify!

package web.cookie

import js.array.ReadonlyArray
import js.promise.await

/**
 * The **`getSubscriptions()`** method of the CookieStoreManager interface returns a list of all the cookie change subscriptions for this ServiceWorkerRegistration.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CookieStoreManager/getSubscriptions)
 */
suspend inline fun CookieStoreManager.getSubscriptions(): ReadonlyArray<CookieStoreGetOptions> {
    return getSubscriptionsAsync().await()
}

/**
 * The **`subscribe()`** method of the CookieStoreManager interface subscribes a ServiceWorkerRegistration to cookie change events.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CookieStoreManager/subscribe)
 */
suspend inline fun CookieStoreManager.subscribe(subscriptions: ReadonlyArray<CookieStoreGetOptions>) {
    subscribeAsync(
        subscriptions = subscriptions,
    ).await()
}

/**
 * The **`unsubscribe()`** method of the CookieStoreManager interface stops the ServiceWorkerRegistration from receiving previously subscribed events.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CookieStoreManager/unsubscribe)
 */
suspend inline fun CookieStoreManager.unsubscribe(subscriptions: ReadonlyArray<CookieStoreGetOptions>) {
    unsubscribeAsync(
        subscriptions = subscriptions,
    ).await()
}
