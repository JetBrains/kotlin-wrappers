// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface NetworkMode

inline val NetworkMode.Companion.online: NetworkMode
    get() = unsafeCast("online")

inline val NetworkMode.Companion.always: NetworkMode
    get() = unsafeCast("always")

inline val NetworkMode.Companion.offlineFirst: NetworkMode
    get() = unsafeCast("offlineFirst")
