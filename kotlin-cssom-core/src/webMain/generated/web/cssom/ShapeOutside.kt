// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ShapeOutside

inline val ShapeOutside.Companion.borderBox: ShapeOutside
    get() = unsafeCast("border-box")

inline val ShapeOutside.Companion.contentBox: ShapeOutside
    get() = unsafeCast("content-box")

inline val ShapeOutside.Companion.paddingBox: ShapeOutside
    get() = unsafeCast("padding-box")

inline val ShapeOutside.Companion.marginBox: ShapeOutside
    get() = unsafeCast("margin-box")
