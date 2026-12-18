// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OverflowClipMargin

inline val OverflowClipMargin.Companion.borderBox: OverflowClipMargin
    get() = unsafeCast("border-box")

inline val OverflowClipMargin.Companion.contentBox: OverflowClipMargin
    get() = unsafeCast("content-box")

inline val OverflowClipMargin.Companion.paddingBox: OverflowClipMargin
    get() = unsafeCast("padding-box")
