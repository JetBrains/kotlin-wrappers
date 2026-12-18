// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BoxSizing

inline val BoxSizing.Companion.borderBox: BoxSizing
    get() = unsafeCast("border-box")

inline val BoxSizing.Companion.contentBox: BoxSizing
    get() = unsafeCast("content-box")
