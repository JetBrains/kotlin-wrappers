package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.FillRule

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/path)
 */
inline fun path(
    d: String,
): BasicShape =
    unsafeCast("path($d)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/path)
 */
inline fun path(
    fillRule: FillRule,
    d: String,
): BasicShape =
    unsafeCast("path($fillRule,$d)")
