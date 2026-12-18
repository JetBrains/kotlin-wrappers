// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface BackfaceVisibility

inline val BackfaceVisibility.Companion.hidden: BackfaceVisibility
    get() = unsafeCast("hidden")

inline val BackfaceVisibility.Companion.visible: BackfaceVisibility
    get() = unsafeCast("visible")
