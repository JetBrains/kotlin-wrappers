// Automatically generated - do not modify!

package popper.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PositioningStrategy

inline val PositioningStrategy.Companion.absolute: PositioningStrategy
    get() = unsafeCast("absolute")

inline val PositioningStrategy.Companion.fixed: PositioningStrategy
    get() = unsafeCast("fixed")
