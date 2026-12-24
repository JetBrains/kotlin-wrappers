// Automatically generated - do not modify!

package tanstack.table.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SortDirection

inline val SortDirection.Companion.asc: SortDirection
    get() = unsafeCast("asc")

inline val SortDirection.Companion.desc: SortDirection
    get() = unsafeCast("desc")
