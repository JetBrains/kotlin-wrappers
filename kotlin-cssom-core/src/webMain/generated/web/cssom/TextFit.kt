// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextFit

inline val TextFit.Companion.grow: TextFit
    get() = unsafeCast("grow")

inline val TextFit.Companion.shrink: TextFit
    get() = unsafeCast("shrink")
