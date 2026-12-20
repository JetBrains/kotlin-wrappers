package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface QueryType

inline val QueryType.Companion.infinite: QueryType
    get() = unsafeCast("infinite")
