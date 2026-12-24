// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.BorderRadius
import web.cssom.Length
import web.cssom.Round

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/xywh)
 */
inline fun xywh(
    x: Length,
    y: Length,
    width: Length,
    height: Length,
): BasicShape =
    unsafeCast("xywh($x $y $width $height)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/xywh)
 */
inline fun xywh(
    x: Length,
    y: Length,
    width: Length,
    height: Length,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("xywh($x $y $width $height $round $borderRadius)")
