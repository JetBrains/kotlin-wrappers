package tanstack.router.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SSROption

inline val SSROption.Companion.`false`: SSROption
    get() = unsafeCast(false)

inline val SSROption.Companion.`true`: SSROption
    get() = unsafeCast(true)

inline val SSROption.Companion.dataOnly: SSROption
    get() = unsafeCast("data-only")
