// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OffsetPath

inline val OffsetPath.Companion.borderBox: OffsetPath
    get() = unsafeCast("border-box")

inline val OffsetPath.Companion.contentBox: OffsetPath
    get() = unsafeCast("content-box")

inline val OffsetPath.Companion.paddingBox: OffsetPath
    get() = unsafeCast("padding-box")

inline val OffsetPath.Companion.fillBox: OffsetPath
    get() = unsafeCast("fill-box")

inline val OffsetPath.Companion.strokeBox: OffsetPath
    get() = unsafeCast("stroke-box")

inline val OffsetPath.Companion.viewBox: OffsetPath
    get() = unsafeCast("view-box")
