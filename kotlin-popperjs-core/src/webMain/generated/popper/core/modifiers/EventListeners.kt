// Automatically generated - do not modify!

package popper.core.modifiers

import js.reflect.unsafeCast
import kotlinx.js.JsPlainObject

@JsPlainObject
external interface EventListenersOptions {
    val scroll: Boolean
    val resize: Boolean
}

inline val EventListeners: popper.core.ModifierName<EventListenersOptions>
    get() = unsafeCast("eventListeners")
