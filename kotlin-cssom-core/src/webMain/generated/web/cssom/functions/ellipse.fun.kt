// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.GeometryPosition
import web.cssom.ShapeRadius

inline fun ellipse(): BasicShape =
    unsafeCast("ellipse()")

inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
): BasicShape =
    unsafeCast("ellipse($rx $ry)")

inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
    c: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($rx $ry at $c)")

inline fun ellipse(
    rx: ShapeRadius,
    ry: ShapeRadius,
    cx: GeometryPosition,
    cy: GeometryPosition,
): BasicShape =
    unsafeCast("ellipse($rx $ry at $cx $cy)")
