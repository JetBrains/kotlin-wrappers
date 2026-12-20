// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface QueryStatus

inline val QueryStatus.Companion.pending: QueryStatus
    get() = unsafeCast("pending")

inline val QueryStatus.Companion.error: QueryStatus
    get() = unsafeCast("error")

inline val QueryStatus.Companion.success: QueryStatus
    get() = unsafeCast("success")
