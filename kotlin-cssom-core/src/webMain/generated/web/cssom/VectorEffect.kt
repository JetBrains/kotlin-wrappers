// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface VectorEffect

inline val VectorEffect.Companion.fixedPosition: VectorEffect
    get() = unsafeCast("fixed-position")

inline val VectorEffect.Companion.nonRotation: VectorEffect
    get() = unsafeCast("non-rotation")

inline val VectorEffect.Companion.nonScalingSize: VectorEffect
    get() = unsafeCast("non-scaling-size")

inline val VectorEffect.Companion.nonScalingStroke: VectorEffect
    get() = unsafeCast("non-scaling-stroke")
