// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MutationStatus

inline val MutationStatus.Companion.idle: MutationStatus
    get() = unsafeCast("idle")

inline val MutationStatus.Companion.pending: MutationStatus
    get() = unsafeCast("pending")

inline val MutationStatus.Companion.success: MutationStatus
    get() = unsafeCast("success")

inline val MutationStatus.Companion.error: MutationStatus
    get() = unsafeCast("error")
