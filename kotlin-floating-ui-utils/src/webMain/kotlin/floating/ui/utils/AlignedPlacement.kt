package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AlignedPlacement

inline val AlignedPlacement.Companion.topStart: AlignedPlacement
    get() = unsafeCast("top-start")

inline val AlignedPlacement.Companion.topEnd: AlignedPlacement
    get() = unsafeCast("top-end")

inline val AlignedPlacement.Companion.rightStart: AlignedPlacement
    get() = unsafeCast("right-start")

inline val AlignedPlacement.Companion.rightEnd: AlignedPlacement
    get() = unsafeCast("right-end")

inline val AlignedPlacement.Companion.bottomStart: AlignedPlacement
    get() = unsafeCast("bottom-start")

inline val AlignedPlacement.Companion.bottomEnd: AlignedPlacement
    get() = unsafeCast("bottom-end")

inline val AlignedPlacement.Companion.leftStart: AlignedPlacement
    get() = unsafeCast("left-start")

inline val AlignedPlacement.Companion.leftEnd: AlignedPlacement
    get() = unsafeCast("left-end")
