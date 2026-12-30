package floating.ui.utils

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Alignment

inline val Alignment.Companion.start: Alignment
    get() = unsafeCast("start")

inline val Alignment.Companion.end: Alignment
    get() = unsafeCast("end")
