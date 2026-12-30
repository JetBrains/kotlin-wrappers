package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Placement

inline val Placement.Companion.top: Placement
    get() = unsafeCast("top")

inline val Placement.Companion.topStart: Placement
    get() = unsafeCast("top-start")

inline val Placement.Companion.topEnd: Placement
    get() = unsafeCast("top-end")

inline val Placement.Companion.right: Placement
    get() = unsafeCast("right")

inline val Placement.Companion.rightStart: Placement
    get() = unsafeCast("right-start")

inline val Placement.Companion.rightEnd: Placement
    get() = unsafeCast("right-end")

inline val Placement.Companion.bottom: Placement
    get() = unsafeCast("bottom")

inline val Placement.Companion.bottomStart: Placement
    get() = unsafeCast("bottom-start")

inline val Placement.Companion.bottomEnd: Placement
    get() = unsafeCast("bottom-end")

inline val Placement.Companion.left: Placement
    get() = unsafeCast("left")

inline val Placement.Companion.leftStart: Placement
    get() = unsafeCast("left-start")

inline val Placement.Companion.leftEnd: Placement
    get() = unsafeCast("left-end")
