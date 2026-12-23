// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FgEventType

inline val FgEventType.Companion.Start: FgEventType
    get() = unsafeCast("start")

inline val FgEventType.Companion.Tick: FgEventType
    get() = unsafeCast("tick")

inline val FgEventType.Companion.CustomEvent: FgEventType
    get() = unsafeCast("customEvent")

inline val FgEventType.Companion.Pointer: FgEventType
    get() = unsafeCast("pointer")

inline val FgEventType.Companion.Key: FgEventType
    get() = unsafeCast("key")

