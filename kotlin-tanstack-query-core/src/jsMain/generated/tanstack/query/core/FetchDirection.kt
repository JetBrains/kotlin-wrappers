// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FetchDirection

inline val FetchDirection.Companion.forward: FetchDirection
    get() = unsafeCast("forward")

inline val FetchDirection.Companion.backward: FetchDirection
    get() = unsafeCast("backward")
