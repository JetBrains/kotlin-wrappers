package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MenuPlacement

inline val MenuPlacement.Companion.auto: MenuPlacement
    get() = unsafeCast("auto")

inline val MenuPlacement.Companion.bottom: MenuPlacement
    get() = unsafeCast("bottom")

inline val MenuPlacement.Companion.top: MenuPlacement
    get() = unsafeCast("top")
