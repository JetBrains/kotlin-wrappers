package floating.ui.dom

import floating.ui.utils.Rect
import js.array.ReadonlyArray
import js.reflect.unsafeCast
import js.union.JsUnion
import web.dom.Element

@JsUnion
sealed /* union */
external interface Boundary

inline val Boundary.Companion.clippingAncestors: Boundary
    get() = unsafeCast("clippingAncestors")

inline fun Boundary(
    value: Element,
): Boundary =
    unsafeCast(value)

inline fun Boundary(
    value: ReadonlyArray<Element>,
): Boundary =
    unsafeCast(value)

inline fun Boundary(
    value: Rect,
): Boundary =
    unsafeCast(value)
