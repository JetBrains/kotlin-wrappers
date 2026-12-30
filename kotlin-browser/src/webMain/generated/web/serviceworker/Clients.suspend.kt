// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.InvalidAccessError
import web.errors.JsThrows
import web.url.URL

/**
 * The **`claim()`** method of the Clients interface allows an active service worker to set itself as the controller for all clients within its scope. This triggers a controllerchange event on navigator.serviceWorker in any clients that become controlled by this service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/claim)
 */
suspend inline fun Clients.claim() {
    claimAsync().await()
}

/**
 * The **`get()`** method of the Clients interface gets a service worker client matching a given id and returns it in a Promise.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/get)
 */
suspend inline fun Clients.get(id: String): Client? {
    return getAsync(
        id = id,
    ).await()
}

/**
 * The **`matchAll()`** method of the Clients interface returns a Promise for a list of service worker Client objects. Include the options parameter to return all service worker clients whose origin is the same as the associated service worker's origin. If options are not included, the method returns only the service worker clients controlled by the service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/matchAll)
 */
suspend inline fun <T : ClientQueryOptions> Clients.matchAll(): ReadonlyArray<Client /* | WindowClient */> {
    return matchAllAsync<T>().await()
}

/**
 * The **`matchAll()`** method of the Clients interface returns a Promise for a list of service worker Client objects. Include the options parameter to return all service worker clients whose origin is the same as the associated service worker's origin. If options are not included, the method returns only the service worker clients controlled by the service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/matchAll)
 */
suspend inline fun <T : ClientQueryOptions> Clients.matchAll(options: T): ReadonlyArray<Client /* | WindowClient */> {
    return matchAllAsync(
        options = options,
    ).await()
}

/**
 * The **`openWindow()`** method of the Clients interface creates a new top-level browsing context and loads a given URL. If the calling script doesn't have permission to show popups, openWindow() will throw an InvalidAccessError.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/openWindow)
 */
@JsThrows(InvalidAccessError::class)
suspend inline fun Clients.openWindow(url: String): WindowClient? {
    return openWindowAsync(
        url = url,
    ).await()
}

/**
 * The **`openWindow()`** method of the Clients interface creates a new top-level browsing context and loads a given URL. If the calling script doesn't have permission to show popups, openWindow() will throw an InvalidAccessError.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/openWindow)
 */
@JsThrows(InvalidAccessError::class)
suspend inline fun Clients.openWindow(url: URL): WindowClient? {
    return openWindowAsync(
        url = url,
    ).await()
}
