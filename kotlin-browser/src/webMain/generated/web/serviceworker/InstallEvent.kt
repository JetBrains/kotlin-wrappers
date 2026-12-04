// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.Promise
import js.promise.await
import js.void.Void
import web.events.EventType
import web.router.RouterRule

/**
 * The parameter passed into an install event handler function, the **`InstallEvent`** interface represents an install action that is dispatched on the ServiceWorkerGlobalScope of a ServiceWorker. As a child of ExtendableEvent, it ensures that functional events such as FetchEvent are not dispatched during installation.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/InstallEvent)
 */
open external class InstallEvent(
    override val type: EventType<InstallEvent>,
    init: ExtendableEventInit = definedExternally,
) : ExtendableEvent {
    /**
     * The **`addRoutes()`** method of the InstallEvent interface specifies one or more static routes, which define rules for fetching specified resources that will be used even before service worker startup. This allows you to, for example, bypass a service worker in cases where you always want to fetch a resource from the network or a browser Cache, and avoids the performance overhead of unnecessary service worker cycles.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/InstallEvent/addRoutes)
     */
    @JsName("addRoutes")
    open fun addRoutesAsync(rules: RouterRule): Promise<Void>

    /**
     * The **`addRoutes()`** method of the InstallEvent interface specifies one or more static routes, which define rules for fetching specified resources that will be used even before service worker startup. This allows you to, for example, bypass a service worker in cases where you always want to fetch a resource from the network or a browser Cache, and avoids the performance overhead of unnecessary service worker cycles.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/InstallEvent/addRoutes)
     */
    @JsName("addRoutes")
    open fun addRoutesAsync(rules: ReadonlyArray<RouterRule>): Promise<Void>
}

/**
 * The **`addRoutes()`** method of the InstallEvent interface specifies one or more static routes, which define rules for fetching specified resources that will be used even before service worker startup. This allows you to, for example, bypass a service worker in cases where you always want to fetch a resource from the network or a browser Cache, and avoids the performance overhead of unnecessary service worker cycles.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/InstallEvent/addRoutes)
 */
suspend inline fun InstallEvent.addRoutes(rules: RouterRule) {
    addRoutesAsync(
        rules = rules,
    ).await()
}

/**
 * The **`addRoutes()`** method of the InstallEvent interface specifies one or more static routes, which define rules for fetching specified resources that will be used even before service worker startup. This allows you to, for example, bypass a service worker in cases where you always want to fetch a resource from the network or a browser Cache, and avoids the performance overhead of unnecessary service worker cycles.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/InstallEvent/addRoutes)
 */
suspend inline fun InstallEvent.addRoutes(rules: ReadonlyArray<RouterRule>) {
    addRoutesAsync(
        rules = rules,
    ).await()
}
