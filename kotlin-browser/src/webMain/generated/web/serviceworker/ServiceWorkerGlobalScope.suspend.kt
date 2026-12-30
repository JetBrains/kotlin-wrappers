// Automatically generated - do not modify!

package web.serviceworker

import js.promise.await

/**
 * The **`skipWaiting()`** method of the ServiceWorkerGlobalScope interface forces the waiting service worker to become the active service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerGlobalScope/skipWaiting)
 */
suspend inline fun ServiceWorkerGlobalScope.skipWaiting() {
    skipWaitingAsync().await()
}
