// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FetchStatus

inline val FetchStatus.Companion.fetching: FetchStatus
    get() = unsafeCast("fetching")

inline val FetchStatus.Companion.paused: FetchStatus
    get() = unsafeCast("paused")

inline val FetchStatus.Companion.idle: FetchStatus
    get() = unsafeCast("idle")
