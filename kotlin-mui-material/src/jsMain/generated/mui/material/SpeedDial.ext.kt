// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface CloseReason

inline val CloseReason.Companion.toggle: CloseReason
    get() = unsafeCast("toggle")

inline val CloseReason.Companion.blur: CloseReason
    get() = unsafeCast("blur")

inline val CloseReason.Companion.mouseLeave: CloseReason
    get() = unsafeCast("mouseLeave")

inline val CloseReason.Companion.escapeKeyDown: CloseReason
    get() = unsafeCast("escapeKeyDown")

@JsUnion
sealed /* union */
external interface OpenReason

inline val OpenReason.Companion.toggle: OpenReason
    get() = unsafeCast("toggle")

inline val OpenReason.Companion.focus: OpenReason
    get() = unsafeCast("focus")

inline val OpenReason.Companion.mouseEnter: OpenReason
    get() = unsafeCast("mouseEnter")

@JsUnion
sealed /* union */
external interface SpeedDialDirection

inline val SpeedDialDirection.Companion.up: SpeedDialDirection
    get() = unsafeCast("up")

inline val SpeedDialDirection.Companion.down: SpeedDialDirection
    get() = unsafeCast("down")

inline val SpeedDialDirection.Companion.left: SpeedDialDirection
    get() = unsafeCast("left")

inline val SpeedDialDirection.Companion.right: SpeedDialDirection
    get() = unsafeCast("right")
