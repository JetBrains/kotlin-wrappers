// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.DataCloneError
import web.errors.JsThrows
import web.notifications.Notification
import web.notifications.NotificationOptions

/**
 * The **`getNotifications()`** method of the ServiceWorkerRegistration interface returns a list of the notifications in the order that they were created from the current origin via the current service worker registration. Origins can have many active but differently-scoped service worker registrations. Notifications created by one service worker on the same origin will not be available to other active service workers on that same origin.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/getNotifications)
 */
suspend inline fun ServiceWorkerRegistration.getNotifications(): ReadonlyArray<Notification> {
    return getNotificationsAsync().await()
}

/**
 * The **`getNotifications()`** method of the ServiceWorkerRegistration interface returns a list of the notifications in the order that they were created from the current origin via the current service worker registration. Origins can have many active but differently-scoped service worker registrations. Notifications created by one service worker on the same origin will not be available to other active service workers on that same origin.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/getNotifications)
 */
suspend inline fun ServiceWorkerRegistration.getNotifications(filter: GetNotificationOptions): ReadonlyArray<Notification> {
    return getNotificationsAsync(
        filter = filter,
    ).await()
}

/**
 * The **`showNotification()`** method of the ServiceWorkerRegistration interface creates a notification on an active service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/showNotification)
 */
@JsThrows(DataCloneError::class)
suspend inline fun ServiceWorkerRegistration.showNotification(
    title: String,
) {
    showNotificationAsync(
        title = title,
    ).await()
}

/**
 * The **`showNotification()`** method of the ServiceWorkerRegistration interface creates a notification on an active service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/showNotification)
 */
@JsThrows(DataCloneError::class)
suspend inline fun ServiceWorkerRegistration.showNotification(
    title: String,
    options: NotificationOptions,
) {
    showNotificationAsync(
        title = title,
        options = options,
    ).await()
}

/**
 * The **`unregister()`** method of the ServiceWorkerRegistration interface unregisters the service worker registration and returns a Promise. The promise will resolve to false if no registration was found, otherwise it resolves to true irrespective of whether unregistration happened or not (it may not unregister if someone else just called ServiceWorkerContainer.register() with the same scope.) The service worker will finish any ongoing operations before it is unregistered.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/unregister)
 */
suspend inline fun ServiceWorkerRegistration.unregister(): Boolean {
    return unregisterAsync().await().toBoolean()
}

/**
 * The **`update()`** method of the ServiceWorkerRegistration interface attempts to update the service worker. It fetches the worker's script URL, and if the new worker is not byte-by-byte identical to the current worker, it installs the new worker. The fetch of the worker bypasses any browser caches if the previous fetch occurred over 24 hours ago.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerRegistration/update)
 */
suspend inline fun ServiceWorkerRegistration.update(): ServiceWorkerRegistration {
    return updateAsync().await()
}
