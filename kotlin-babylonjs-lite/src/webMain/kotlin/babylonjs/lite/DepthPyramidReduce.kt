// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** How each coarser pyramid level combines its four child texels. `nearestFarthest` is reverse-Z only and
 *  stores both bounds in an `rg32float` texture (see the module header). */

@JsUnion
sealed /* union */
external interface DepthPyramidReduce

inline val DepthPyramidReduce.Companion.min: DepthPyramidReduce
    get() = unsafeCast("min")

inline val DepthPyramidReduce.Companion.max: DepthPyramidReduce
    get() = unsafeCast("max")

inline val DepthPyramidReduce.Companion.nearestFarthest: DepthPyramidReduce
    get() = unsafeCast("nearestFarthest")

