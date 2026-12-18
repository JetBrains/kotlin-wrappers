// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Pointer

inline val Pointer.Companion.none: Pointer
    get() = unsafeCast("none")

inline val Pointer.Companion.coarse: Pointer
    get() = unsafeCast("coarse")

inline val Pointer.Companion.fine: Pointer
    get() = unsafeCast("fine")
