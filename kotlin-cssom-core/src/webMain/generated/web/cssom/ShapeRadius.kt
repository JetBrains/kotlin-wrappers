// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ShapeRadius

inline val ShapeRadius.Companion.closestSide: ShapeRadius
    get() = unsafeCast("closest-side")

inline val ShapeRadius.Companion.farthestSide: ShapeRadius
    get() = unsafeCast("farthest-side")
