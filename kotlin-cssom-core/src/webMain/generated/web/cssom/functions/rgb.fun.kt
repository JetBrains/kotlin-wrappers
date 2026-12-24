// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color

inline fun rgb(
    red: Int,
    green: Int,
    blue: Int,
): Color =
    unsafeCast("rgb($red $green $blue)")

inline fun rgb(
    red: Int,
    green: Int,
    blue: Int,
    alpha: Double,
): Color =
    unsafeCast("rgb($red $green $blue / $alpha)")
