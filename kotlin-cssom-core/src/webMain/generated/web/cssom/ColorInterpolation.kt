// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ColorInterpolation

inline val ColorInterpolation.Companion.linearRGB: ColorInterpolation
    get() = unsafeCast("linearRGB")

inline val ColorInterpolation.Companion.sRGB: ColorInterpolation
    get() = unsafeCast("sRGB")
