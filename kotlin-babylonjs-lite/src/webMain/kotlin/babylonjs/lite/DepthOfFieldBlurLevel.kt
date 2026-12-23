// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Quality of the depth-of-field blur. Models BJS `ThinDepthOfFieldEffectBlurLevel`. */

@JsUnion
sealed /* union */
external interface DepthOfFieldBlurLevel

inline val DepthOfFieldBlurLevel.Companion.Low: DepthOfFieldBlurLevel
    get() = unsafeCast(0)

inline val DepthOfFieldBlurLevel.Companion.Medium: DepthOfFieldBlurLevel
    get() = unsafeCast(1)

inline val DepthOfFieldBlurLevel.Companion.High: DepthOfFieldBlurLevel
    get() = unsafeCast(2)

