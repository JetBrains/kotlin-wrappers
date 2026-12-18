// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface GeometryPosition :
    BackgroundPosition,
    MaskPosition,
    ObjectPosition,
    OffsetAnchor,
    OffsetPosition,
    PerspectiveOrigin,
    TransformOrigin

inline val GeometryPosition.Companion.bottom: GeometryPosition
    get() = unsafeCast("bottom")

inline val GeometryPosition.Companion.center: GeometryPosition
    get() = unsafeCast("center")

inline val GeometryPosition.Companion.left: GeometryPosition
    get() = unsafeCast("left")

inline val GeometryPosition.Companion.right: GeometryPosition
    get() = unsafeCast("right")

inline val GeometryPosition.Companion.top: GeometryPosition
    get() = unsafeCast("top")
