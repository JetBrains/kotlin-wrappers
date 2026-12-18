// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OverflowClipBox

inline val OverflowClipBox.Companion.contentBox: OverflowClipBox
    get() = unsafeCast("content-box")

inline val OverflowClipBox.Companion.paddingBox: OverflowClipBox
    get() = unsafeCast("padding-box")
