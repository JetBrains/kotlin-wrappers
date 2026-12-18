// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PaintOrder

inline val PaintOrder.Companion.fill: PaintOrder
    get() = unsafeCast("fill")

inline val PaintOrder.Companion.markers: PaintOrder
    get() = unsafeCast("markers")

inline val PaintOrder.Companion.stroke: PaintOrder
    get() = unsafeCast("stroke")
