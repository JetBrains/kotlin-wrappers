// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.At
import web.cssom.BasicShape
import web.cssom.GeometryPosition
import web.cssom.ShapeRadius

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(): BasicShape =
    unsafeCast("circle()")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(
    r: ShapeRadius,
): BasicShape =
    unsafeCast("circle($r)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(
    r: ShapeRadius,
    at: At,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("circle($r $at $c)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(
    r: ShapeRadius,
    at: At,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("circle($r $at $cx $cy)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(
    at: At,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("circle($at $c)")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/circle)
 */
inline fun circle(
    at: At,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("circle($at $cx $cy)")
