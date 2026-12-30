// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.Promise
import js.void.Void
import web.errors.DOMExceptionType.InvalidAccessError
import web.errors.JsThrows
import web.url.URL

/**
 * The **`Clients`** interface provides access to Client objects. Access it via self.clients within a service worker.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients)
 */
open external class Clients
private constructor() {
    /**
     * The **`claim()`** method of the Clients interface allows an active service worker to set itself as the controller for all clients within its scope. This triggers a controllerchange event on navigator.serviceWorker in any clients that become controlled by this service worker.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/claim)
     */
    @JsName("claim")
    open fun claimAsync(): Promise<Void>

    /**
     * The **`get()`** method of the Clients interface gets a service worker client matching a given id and returns it in a Promise.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/get)
     */
    @JsName("get")
    open fun getAsync(id: String): Promise<Client?>

    /**
     * The **`matchAll()`** method of the Clients interface returns a Promise for a list of service worker Client objects. Include the options parameter to return all service worker clients whose origin is the same as the associated service worker's origin. If options are not included, the method returns only the service worker clients controlled by the service worker.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/matchAll)
     */
    @JsName("matchAll")
    open fun <T : ClientQueryOptions> matchAllAsync(options: T = definedExternally): Promise<ReadonlyArray<Client /* | WindowClient */>>

    /**
     * The **`openWindow()`** method of the Clients interface creates a new top-level browsing context and loads a given URL. If the calling script doesn't have permission to show popups, openWindow() will throw an InvalidAccessError.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/openWindow)
     */
    @JsThrows(InvalidAccessError::class)
    @JsName("openWindow")
    open fun openWindowAsync(url: String): Promise<WindowClient?>

    /**
     * The **`openWindow()`** method of the Clients interface creates a new top-level browsing context and loads a given URL. If the calling script doesn't have permission to show popups, openWindow() will throw an InvalidAccessError.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Clients/openWindow)
     */
    @JsThrows(InvalidAccessError::class)
    @JsName("openWindow")
    open fun openWindowAsync(url: URL): Promise<WindowClient?>
}
