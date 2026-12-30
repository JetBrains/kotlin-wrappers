package tanstack.router.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface NotFoundMode

inline val NotFoundMode.Companion.root: NotFoundMode
    get() = unsafeCast("root")

inline val NotFoundMode.Companion.fuzzy: NotFoundMode
    get() = unsafeCast("fuzzy")
