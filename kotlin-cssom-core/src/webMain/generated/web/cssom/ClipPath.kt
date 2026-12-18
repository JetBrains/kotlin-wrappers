// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ClipPath

inline val ClipPath.Companion.borderBox: ClipPath
    get() = unsafeCast("border-box")

inline val ClipPath.Companion.contentBox: ClipPath
    get() = unsafeCast("content-box")

inline val ClipPath.Companion.paddingBox: ClipPath
    get() = unsafeCast("padding-box")

inline val ClipPath.Companion.fillBox: ClipPath
    get() = unsafeCast("fill-box")

inline val ClipPath.Companion.marginBox: ClipPath
    get() = unsafeCast("margin-box")

inline val ClipPath.Companion.strokeBox: ClipPath
    get() = unsafeCast("stroke-box")

inline val ClipPath.Companion.viewBox: ClipPath
    get() = unsafeCast("view-box")
