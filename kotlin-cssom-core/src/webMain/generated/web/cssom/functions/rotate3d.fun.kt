// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Angle
import web.cssom.TransformFunction

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/transform-function/rotate3d)
 */
inline fun rotate3d(
    a: Double,
): TransformFunction =
    unsafeCast("rotate3d($a)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/transform-function/rotate3d)
 */
inline fun rotate3d(
    x: Double,
    y: Double,
    z: Double,
    a: Angle,
): TransformFunction =
    unsafeCast("rotate3d($x,$y,$z,$a)")
