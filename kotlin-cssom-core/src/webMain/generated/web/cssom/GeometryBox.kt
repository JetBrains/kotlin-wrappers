// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface GeometryBox : BasicShape

inline val GeometryBox.Companion.borderBox: GeometryBox
    get() = unsafeCast("border-box")

inline val GeometryBox.Companion.paddingBox: GeometryBox
    get() = unsafeCast("padding-box")

inline val GeometryBox.Companion.contentBox: GeometryBox
    get() = unsafeCast("content-box")

inline val GeometryBox.Companion.marginBox: GeometryBox
    get() = unsafeCast("margin-box")
