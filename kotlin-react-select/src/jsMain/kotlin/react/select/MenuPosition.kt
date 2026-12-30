package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MenuPosition

inline val MenuPosition.Companion.absolute: MenuPosition
    get() = unsafeCast("absolute")

inline val MenuPosition.Companion.fixed: MenuPosition
    get() = unsafeCast("fixed")
