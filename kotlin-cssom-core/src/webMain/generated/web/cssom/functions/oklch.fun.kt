// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color
import web.cssom.Percentage
import web.cssom.Slash

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/color_value/oklch)
 */
inline fun oklch(
    l: Percentage,
    c: Double,
    h: Double,
): Color =
    unsafeCast("oklch($l $c $h)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/color_value/oklch)
 */
inline fun oklch(
    l: Percentage,
    c: Double,
    h: Double,
    `/`: Slash,
    a: Double,
): Color =
    unsafeCast("oklch($l $c $h $`/` $a)")
