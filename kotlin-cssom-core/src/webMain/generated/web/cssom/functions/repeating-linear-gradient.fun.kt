// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Angle
import web.cssom.Gradient
import web.cssom.LinearColorStop

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/gradient/repeating-linear-gradient)
 */
inline fun repeatingLinearGradient(
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("repeating-linear-gradient(${stops.joinToString(",")})")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/gradient/repeating-linear-gradient)
 */
inline fun repeatingLinearGradient(
    angle: Angle,
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("repeating-linear-gradient($angle,${stops.joinToString(",")})")
