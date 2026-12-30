// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.await
import web.router.RouterRule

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
