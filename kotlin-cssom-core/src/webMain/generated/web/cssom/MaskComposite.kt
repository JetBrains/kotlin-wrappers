// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MaskComposite

inline val MaskComposite.Companion.add: MaskComposite
    get() = unsafeCast("add")

inline val MaskComposite.Companion.exclude: MaskComposite
    get() = unsafeCast("exclude")

inline val MaskComposite.Companion.intersect: MaskComposite
    get() = unsafeCast("intersect")

inline val MaskComposite.Companion.subtract: MaskComposite
    get() = unsafeCast("subtract")
