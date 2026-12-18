// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface LineWidth :
    LineWidthProperty

inline val LineWidth.Companion.medium: LineWidth
    get() = unsafeCast("medium")

inline val LineWidth.Companion.thick: LineWidth
    get() = unsafeCast("thick")

inline val LineWidth.Companion.thin: LineWidth
    get() = unsafeCast("thin")
