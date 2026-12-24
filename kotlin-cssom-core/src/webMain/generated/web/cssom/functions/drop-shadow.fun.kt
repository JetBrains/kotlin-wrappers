// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color
import web.cssom.FilterFunction
import web.cssom.Length

inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY)")

inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY $blurRadius)")

inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    color: Color,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY $blurRadius $color)")
