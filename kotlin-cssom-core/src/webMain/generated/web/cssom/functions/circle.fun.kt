// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.GeometryPosition
import web.cssom.ShapeRadius

inline fun circle(): BasicShape =
    unsafeCast("circle()")

inline fun circle(
    r: ShapeRadius,
): BasicShape =
    unsafeCast("circle($r)")

inline fun circle(
    r: ShapeRadius,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("circle($r at $c)")

inline fun circle(
    r: ShapeRadius,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("circle($r at $cx $cy)")
