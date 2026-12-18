// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ImageOrientation

inline val ImageOrientation.Companion.flip: ImageOrientation
    get() = unsafeCast("flip")

inline val ImageOrientation.Companion.fromImage: ImageOrientation
    get() = unsafeCast("from-image")
