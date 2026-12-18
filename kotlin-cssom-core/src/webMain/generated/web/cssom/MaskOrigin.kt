// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MaskOrigin

inline val MaskOrigin.Companion.borderBox: MaskOrigin
    get() = unsafeCast("border-box")

inline val MaskOrigin.Companion.contentBox: MaskOrigin
    get() = unsafeCast("content-box")

inline val MaskOrigin.Companion.paddingBox: MaskOrigin
    get() = unsafeCast("padding-box")

inline val MaskOrigin.Companion.fillBox: MaskOrigin
    get() = unsafeCast("fill-box")

inline val MaskOrigin.Companion.strokeBox: MaskOrigin
    get() = unsafeCast("stroke-box")

inline val MaskOrigin.Companion.viewBox: MaskOrigin
    get() = unsafeCast("view-box")
