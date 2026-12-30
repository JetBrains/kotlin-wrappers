// Automatically generated - do not modify!

package react

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ViewTransitionName

inline val ViewTransitionName.Companion.auto: ViewTransitionName
    get() = unsafeCast("auto")

inline fun ViewTransitionName(
    value: String,
): ViewTransitionName =
    unsafeCast(value)
