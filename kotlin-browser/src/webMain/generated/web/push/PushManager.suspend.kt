// Automatically generated - do not modify!

package web.push

import js.promise.await
import web.permissions.PermissionState

/**
 * The **`PushManager.getSubscription()`** method of the PushManager interface retrieves an existing push subscription.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushManager/getSubscription)
 */
suspend inline fun PushManager.getSubscription(): PushSubscription? {
    return getSubscriptionAsync().await()
}

/**
 * The **`permissionState()`** method of the PushManager interface returns a Promise that resolves to a string indicating the permission state of the push manager. Possible values are 'prompt', 'denied', or 'granted'.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushManager/permissionState)
 */
suspend inline fun PushManager.permissionState(): PermissionState {
    return permissionStateAsync().await()
}

/**
 * The **`permissionState()`** method of the PushManager interface returns a Promise that resolves to a string indicating the permission state of the push manager. Possible values are 'prompt', 'denied', or 'granted'.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushManager/permissionState)
 */
suspend inline fun PushManager.permissionState(options: PushSubscriptionOptionsInit): PermissionState {
    return permissionStateAsync(
        options = options,
    ).await()
}

/**
 * The **`subscribe()`** method of the PushManager interface subscribes to a push service.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushManager/subscribe)
 */
suspend inline fun PushManager.subscribe(): PushSubscription {
    return subscribeAsync().await()
}

/**
 * The **`subscribe()`** method of the PushManager interface subscribes to a push service.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PushManager/subscribe)
 */
suspend inline fun PushManager.subscribe(options: PushSubscriptionOptionsInit): PushSubscription {
    return subscribeAsync(
        options = options,
    ).await()
}
