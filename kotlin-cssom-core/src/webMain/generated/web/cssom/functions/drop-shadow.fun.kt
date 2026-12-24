// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Color
import web.cssom.FilterFunction
import web.cssom.Length

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/filter-function/drop-shadow)
 */
inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/filter-function/drop-shadow)
 */
inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY $blurRadius)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/filter-function/drop-shadow)
 */
inline fun dropShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    color: Color,
): FilterFunction =
    unsafeCast("drop-shadow($offsetX $offsetY $blurRadius $color)")
