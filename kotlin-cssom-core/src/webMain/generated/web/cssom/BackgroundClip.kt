// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BackgroundClip

inline val BackgroundClip.Companion.borderBox: BackgroundClip
    get() = unsafeCast("border-box")

inline val BackgroundClip.Companion.contentBox: BackgroundClip
    get() = unsafeCast("content-box")

inline val BackgroundClip.Companion.paddingBox: BackgroundClip
    get() = unsafeCast("padding-box")

inline val BackgroundClip.Companion.borderArea: BackgroundClip
    get() = unsafeCast("border-area")

inline val BackgroundClip.Companion.text: BackgroundClip
    get() = unsafeCast("text")
