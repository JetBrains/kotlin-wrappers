package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface CreateOptionPosition

inline val CreateOptionPosition.Companion.first: CreateOptionPosition
    get() = unsafeCast("first")

inline val CreateOptionPosition.Companion.last: CreateOptionPosition
    get() = unsafeCast("last")
