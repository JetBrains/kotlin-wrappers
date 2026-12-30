package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface CoercedMenuPlacement

inline val CoercedMenuPlacement.Companion.bottom: CoercedMenuPlacement
    get() = unsafeCast("bottom")

inline val CoercedMenuPlacement.Companion.top: CoercedMenuPlacement
    get() = unsafeCast("top")
