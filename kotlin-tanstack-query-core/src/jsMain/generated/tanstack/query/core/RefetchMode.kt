// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RefetchMode

inline val RefetchMode.Companion.append: RefetchMode
    get() = unsafeCast("append")

inline val RefetchMode.Companion.reset: RefetchMode
    get() = unsafeCast("reset")

inline val RefetchMode.Companion.replace: RefetchMode
    get() = unsafeCast("replace")
