package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Strategy

inline val Strategy.Companion.absolute: Strategy
    get() = unsafeCast("absolute")

inline val Strategy.Companion.fixed: Strategy
    get() = unsafeCast("fixed")
