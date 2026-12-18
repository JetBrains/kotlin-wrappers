// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BackgroundOrigin

inline val BackgroundOrigin.Companion.borderBox: BackgroundOrigin
    get() = unsafeCast("border-box")

inline val BackgroundOrigin.Companion.contentBox: BackgroundOrigin
    get() = unsafeCast("content-box")

inline val BackgroundOrigin.Companion.paddingBox: BackgroundOrigin
    get() = unsafeCast("padding-box")
