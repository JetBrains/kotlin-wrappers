// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface WillChange

inline val WillChange.Companion.contents: WillChange
    get() = unsafeCast("contents")

inline val WillChange.Companion.scrollPosition: WillChange
    get() = unsafeCast("scroll-position")
