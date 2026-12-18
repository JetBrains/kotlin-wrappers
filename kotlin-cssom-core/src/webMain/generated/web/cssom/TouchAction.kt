// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TouchAction

inline val TouchAction.Companion.manipulation: TouchAction
    get() = unsafeCast("manipulation")

inline val TouchAction.Companion.panDown: TouchAction
    get() = unsafeCast("pan-down")

inline val TouchAction.Companion.panLeft: TouchAction
    get() = unsafeCast("pan-left")

inline val TouchAction.Companion.panRight: TouchAction
    get() = unsafeCast("pan-right")

inline val TouchAction.Companion.panUp: TouchAction
    get() = unsafeCast("pan-up")

inline val TouchAction.Companion.panX: TouchAction
    get() = unsafeCast("pan-x")

inline val TouchAction.Companion.panY: TouchAction
    get() = unsafeCast("pan-y")

inline val TouchAction.Companion.pinchZoom: TouchAction
    get() = unsafeCast("pinch-zoom")
