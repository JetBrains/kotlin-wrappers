// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface StaleTime

inline val StaleTime.Companion.static: StaleTime
    get() = unsafeCast("static")

inline fun StaleTime(
    value: JsDuration,
): StaleTime =
    unsafeCast(value)
