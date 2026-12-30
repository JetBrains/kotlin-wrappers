package tanstack.router.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TrailingSlash

inline val TrailingSlash.Companion.always: TrailingSlash
    get() = unsafeCast("always")

inline val TrailingSlash.Companion.never: TrailingSlash
    get() = unsafeCast("never")

inline val TrailingSlash.Companion.preserve: TrailingSlash
    get() = unsafeCast("preserve")
