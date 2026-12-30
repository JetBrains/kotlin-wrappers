package tanstack.router.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface LoaderStaleReloadMode

inline val LoaderStaleReloadMode.Companion.background: LoaderStaleReloadMode
    get() = unsafeCast("background")

inline val LoaderStaleReloadMode.Companion.blocking: LoaderStaleReloadMode
    get() = unsafeCast("blocking")
