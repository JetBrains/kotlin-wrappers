// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Angle
import web.cssom.Gradient
import web.cssom.LinearColorStop

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/gradient/linear-gradient)
 */
inline fun linearGradient(
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("linear-gradient(${stops.joinToString(",")})")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/gradient/linear-gradient)
 */
inline fun linearGradient(
    angle: Angle,
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("linear-gradient($angle,${stops.joinToString(",")})")
