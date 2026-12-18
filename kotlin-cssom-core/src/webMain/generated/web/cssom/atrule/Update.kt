// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Update

inline val Update.Companion.none: Update
    get() = unsafeCast("none")

inline val Update.Companion.slow: Update
    get() = unsafeCast("slow")

inline val Update.Companion.fast: Update
    get() = unsafeCast("fast")
