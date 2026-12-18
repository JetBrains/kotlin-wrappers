// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface PositionVisibility

inline val PositionVisibility.Companion.always: PositionVisibility
    get() = unsafeCast("always")

inline val PositionVisibility.Companion.anchorsValid: PositionVisibility
    get() = unsafeCast("anchors-valid")

inline val PositionVisibility.Companion.anchorsVisible: PositionVisibility
    get() = unsafeCast("anchors-visible")

inline val PositionVisibility.Companion.noOverflow: PositionVisibility
    get() = unsafeCast("no-overflow")
