package react

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ActivityMode

inline val ActivityMode.Companion.hidden: ActivityMode
    get() = unsafeCast("hidden")

inline val ActivityMode.Companion.visible: ActivityMode
    get() = unsafeCast("visible")
