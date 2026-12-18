// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BreakInside

inline val BreakInside.Companion.avoid: BreakInside
    get() = unsafeCast("avoid")

inline val BreakInside.Companion.avoidColumn: BreakInside
    get() = unsafeCast("avoid-column")

inline val BreakInside.Companion.avoidPage: BreakInside
    get() = unsafeCast("avoid-page")

inline val BreakInside.Companion.avoidRegion: BreakInside
    get() = unsafeCast("avoid-region")
