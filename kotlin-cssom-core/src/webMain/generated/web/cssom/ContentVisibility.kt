// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ContentVisibility

inline val ContentVisibility.Companion.hidden: ContentVisibility
    get() = unsafeCast("hidden")

inline val ContentVisibility.Companion.visible: ContentVisibility
    get() = unsafeCast("visible")
