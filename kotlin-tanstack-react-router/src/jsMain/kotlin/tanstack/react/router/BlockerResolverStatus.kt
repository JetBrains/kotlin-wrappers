package tanstack.react.router

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BlockerResolverStatus

inline val BlockerResolverStatus.Companion.blocked: BlockerResolverStatus
    get() = unsafeCast("blocked")

inline val BlockerResolverStatus.Companion.idle: BlockerResolverStatus
    get() = unsafeCast("idle")
