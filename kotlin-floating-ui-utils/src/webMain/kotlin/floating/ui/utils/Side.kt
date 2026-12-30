package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Side

inline val Side.Companion.top: Side
    get() = unsafeCast("top")

inline val Side.Companion.right: Side
    get() = unsafeCast("right")

inline val Side.Companion.bottom: Side
    get() = unsafeCast("bottom")

inline val Side.Companion.left: Side
    get() = unsafeCast("left")
