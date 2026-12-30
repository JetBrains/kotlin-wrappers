// Automatically generated - do not modify!

package web.notifications

import js.promise.await

/**
 * The **`requestPermission()`** static method of the Notification interface requests permission from the user for the current origin to display notifications.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Notification/requestPermission_static)
 */
suspend inline fun Notification.Companion.requestPermission(): NotificationPermission {
    return requestPermissionAsync().await()
}

/**
 * The **`requestPermission()`** static method of the Notification interface requests permission from the user for the current origin to display notifications.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Notification/requestPermission_static)
 */
suspend inline fun Notification.Companion.requestPermission(noinline deprecatedCallback: NotificationPermissionCallback): NotificationPermission {
    return requestPermissionAsync(
        deprecatedCallback = deprecatedCallback,
    ).await()
}
