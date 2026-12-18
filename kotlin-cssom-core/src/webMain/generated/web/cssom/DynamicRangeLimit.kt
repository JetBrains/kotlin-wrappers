// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface DynamicRangeLimit

inline val DynamicRangeLimit.Companion.constrained: DynamicRangeLimit
    get() = unsafeCast("constrained")

inline val DynamicRangeLimit.Companion.noLimit: DynamicRangeLimit
    get() = unsafeCast("no-limit")

inline val DynamicRangeLimit.Companion.standard: DynamicRangeLimit
    get() = unsafeCast("standard")
