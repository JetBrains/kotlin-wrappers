package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Axis

inline val Axis.Companion.x: Axis
    get() = unsafeCast("x")

inline val Axis.Companion.y: Axis
    get() = unsafeCast("y")
