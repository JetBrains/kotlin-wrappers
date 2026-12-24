// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color
import web.cssom.Percentage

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

inline fun oklch(
    l: Percentage,
    c: Double,
    h: Double,
): Color =
    unsafeCast("oklch($l $c $h)")

inline fun oklch(
    l: Percentage,
    c: Double,
    h: Double,
    a: Double,
): Color =
    unsafeCast("oklch($l $c $h / $a)")
