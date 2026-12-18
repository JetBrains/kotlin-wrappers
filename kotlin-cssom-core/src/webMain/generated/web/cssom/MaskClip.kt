// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MaskClip

inline val MaskClip.Companion.borderBox: MaskClip
    get() = unsafeCast("border-box")

inline val MaskClip.Companion.contentBox: MaskClip
    get() = unsafeCast("content-box")

inline val MaskClip.Companion.paddingBox: MaskClip
    get() = unsafeCast("padding-box")

inline val MaskClip.Companion.fillBox: MaskClip
    get() = unsafeCast("fill-box")

inline val MaskClip.Companion.strokeBox: MaskClip
    get() = unsafeCast("stroke-box")

inline val MaskClip.Companion.noClip: MaskClip
    get() = unsafeCast("no-clip")

inline val MaskClip.Companion.viewBox: MaskClip
    get() = unsafeCast("view-box")
