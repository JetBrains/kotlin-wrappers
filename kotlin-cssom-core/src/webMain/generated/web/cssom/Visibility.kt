// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Visibility

inline val Visibility.Companion.collapse: Visibility
    get() = unsafeCast("collapse")

inline val Visibility.Companion.hidden: Visibility
    get() = unsafeCast("hidden")

inline val Visibility.Companion.visible: Visibility
    get() = unsafeCast("visible")
