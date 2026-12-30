package tanstack.router.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Cause

inline val Cause.Companion.preload: Cause
    get() = unsafeCast("preload")

inline val Cause.Companion.enter: Cause
    get() = unsafeCast("enter")

inline val Cause.Companion.stay: Cause
    get() = unsafeCast("stay")
