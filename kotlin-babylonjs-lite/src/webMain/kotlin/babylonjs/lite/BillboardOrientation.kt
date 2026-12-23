// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** How a billboard orients itself: `facing` always faces the camera, `axis-locked` rotates only around a fixed axis. */

@JsUnion
sealed /* union */
external interface BillboardOrientation

inline val BillboardOrientation.Companion.facing: BillboardOrientation
    get() = unsafeCast("facing")

inline val BillboardOrientation.Companion.axisLocked: BillboardOrientation
    get() = unsafeCast("axis-locked")

