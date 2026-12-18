// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TransformBox

inline val TransformBox.Companion.borderBox: TransformBox
    get() = unsafeCast("border-box")

inline val TransformBox.Companion.contentBox: TransformBox
    get() = unsafeCast("content-box")

inline val TransformBox.Companion.fillBox: TransformBox
    get() = unsafeCast("fill-box")

inline val TransformBox.Companion.strokeBox: TransformBox
    get() = unsafeCast("stroke-box")

inline val TransformBox.Companion.viewBox: TransformBox
    get() = unsafeCast("view-box")
