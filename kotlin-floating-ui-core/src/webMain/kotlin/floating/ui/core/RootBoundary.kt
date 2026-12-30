package floating.ui.core

import floating.ui.utils.Rect
import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RootBoundary

inline val RootBoundary.Companion.viewport: RootBoundary
    get() = unsafeCast("viewport")

inline val RootBoundary.Companion.document: RootBoundary
    get() = unsafeCast("document")

inline fun RootBoundary(
    value: Rect,
): RootBoundary =
    unsafeCast(value)
