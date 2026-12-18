// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MaskMode

inline val MaskMode.Companion.alpha: MaskMode
    get() = unsafeCast("alpha")

inline val MaskMode.Companion.luminance: MaskMode
    get() = unsafeCast("luminance")

inline val MaskMode.Companion.matchSource: MaskMode
    get() = unsafeCast("match-source")
