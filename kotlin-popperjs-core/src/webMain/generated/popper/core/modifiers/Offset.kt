// Automatically generated - do not modify!

package popper.core.modifiers

import js.reflect.unsafeCast
import kotlinx.js.JsPlainObject

sealed external interface OffsetType

@JsPlainObject
external interface OffsetOptions {
    val offset: OffsetType
}

inline val Offset: popper.core.ModifierName<OffsetOptions>
    get() = unsafeCast("offset")
