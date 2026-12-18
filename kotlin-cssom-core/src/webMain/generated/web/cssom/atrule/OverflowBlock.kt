// Automatically generated - do not modify!

package web.cssom.atrule

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OverflowBlock

inline val OverflowBlock.Companion.none: OverflowBlock
    get() = unsafeCast("none")

inline val OverflowBlock.Companion.scroll: OverflowBlock
    get() = unsafeCast("scroll")

inline val OverflowBlock.Companion.optionalPaged: OverflowBlock
    get() = unsafeCast("optional-paged")

inline val OverflowBlock.Companion.paged: OverflowBlock
    get() = unsafeCast("paged")
