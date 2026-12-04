// Automatically generated - do not modify!

package web.router

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RouterSource

inline val RouterSource.Companion.cache: RouterSource
    get() = unsafeCast("cache")

inline val RouterSource.Companion.fetchEvent: RouterSource
    get() = unsafeCast("fetch-event")

inline val RouterSource.Companion.network: RouterSource
    get() = unsafeCast("network")

inline val RouterSource.Companion.raceNetworkAndFetchHandler: RouterSource
    get() = unsafeCast("race-network-and-fetch-handler")
