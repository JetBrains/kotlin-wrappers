// Automatically generated - do not modify!

package popper.core.modifiers

import js.reflect.unsafeCast
import kotlinx.js.JsPlainObject

@JsPlainObject
external interface ComputeStylesOptions {
    val gpuAcceleration: Boolean
    val adaptive: Boolean
    val roundOffsets: Boolean /* boolean | RoundOffsets */?
}

inline val ComputeStyles: popper.core.ModifierName<ComputeStylesOptions>
    get() = unsafeCast("computeStyles")
