// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BorderCollapse

inline val BorderCollapse.Companion.collapse: BorderCollapse
    get() = unsafeCast("collapse")

inline val BorderCollapse.Companion.separate: BorderCollapse
    get() = unsafeCast("separate")
