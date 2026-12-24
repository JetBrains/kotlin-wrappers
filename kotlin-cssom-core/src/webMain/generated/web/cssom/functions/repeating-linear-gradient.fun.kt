// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Angle
import web.cssom.Gradient
import web.cssom.LinearColorStop

inline fun repeatingLinearGradient(
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("repeating-linear-gradient(${stops.joinToString(",")})")

inline fun repeatingLinearGradient(
    angle: Angle,
    vararg stops: LinearColorStop,
): Gradient =
    unsafeCast("repeating-linear-gradient($angle,${stops.joinToString(",")})")
