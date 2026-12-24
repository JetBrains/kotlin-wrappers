// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/color_value/rgb)
 */
inline fun rgb(
    red: Int,
    green: Int,
    blue: Int,
): Color =
    unsafeCast("rgb($red $green $blue)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/color_value/rgb)
 */
inline fun rgb(
    red: Int,
    green: Int,
    blue: Int,
    alpha: Double,
): Color =
    unsafeCast("rgb($red $green $blue / $alpha)")
