// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface QueryTypeFilter

inline val QueryTypeFilter.Companion.all: QueryTypeFilter
    get() = unsafeCast("all")

inline val QueryTypeFilter.Companion.active: QueryTypeFilter
    get() = unsafeCast("active")

inline val QueryTypeFilter.Companion.inactive: QueryTypeFilter
    get() = unsafeCast("inactive")
