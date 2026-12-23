// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Interpolation mode between keyframes: smooth `"linear"` or hold-previous `"step"`. */

@JsUnion
sealed /* union */
external interface PropertyAnimationInterpolation

inline val PropertyAnimationInterpolation.Companion.linear: PropertyAnimationInterpolation
    get() = unsafeCast("linear")

inline val PropertyAnimationInterpolation.Companion.step: PropertyAnimationInterpolation
    get() = unsafeCast("step")

