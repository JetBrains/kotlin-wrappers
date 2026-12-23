// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Camera gesture assigned to an arc-rotate pointer button. */

@JsUnion
sealed /* union */
external interface ArcRotatePointerAction

inline val ArcRotatePointerAction.Companion.rotate: ArcRotatePointerAction
    get() = unsafeCast("rotate")

inline val ArcRotatePointerAction.Companion.pan: ArcRotatePointerAction
    get() = unsafeCast("pan")

