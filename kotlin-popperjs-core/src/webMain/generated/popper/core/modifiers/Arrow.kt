// Automatically generated - do not modify!

package popper.core.modifiers

import js.reflect.unsafeCast
import kotlinx.js.JsPlainObject

external interface PaddingType

@JsPlainObject
external interface ArrowOptions {
    val element: web.html.HTMLElement?
    val padding: PaddingType
}

inline val Arrow: popper.core.ModifierName<ArrowOptions>
    get() = unsafeCast("arrow")
