// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.At
import web.cssom.BasicShape
import web.cssom.GeometryPosition
import web.cssom.ShapeRadius

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(): BasicShape =
    unsafeCast("ellipse()")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
): BasicShape =
    unsafeCast("ellipse($rx $ry)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
    at: At,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($rx $ry $at $c)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
    at: At,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($rx $ry $at $cx $cy)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(
    at: At,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($at $c)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/ellipse)
 */
inline fun ellipse(
    at: At,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($at $cx $cy)")
