// Automatically generated - do not modify!

package web.pointer

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PointerEvent/pointerType#value)
 */
@JsUnion
sealed /* union */
external interface PointerType

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PointerEvent/pointerType#mouse)
 */
inline val PointerType.Companion.mouse: PointerType
    get() = unsafeCast("mouse")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PointerEvent/pointerType#pen)
 */
inline val PointerType.Companion.pen: PointerType
    get() = unsafeCast("pen")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PointerEvent/pointerType#touch)
 */
inline val PointerType.Companion.touch: PointerType
    get() = unsafeCast("touch")
