// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Depth/blend pipeline path used by a billboard system: alpha-blended `transparent` or alpha-tested `cutout`. */

@JsUnion
sealed /* union */
external interface BillboardDepthMode

inline val BillboardDepthMode.Companion.transparent: BillboardDepthMode
    get() = unsafeCast("transparent")

inline val BillboardDepthMode.Companion.cutout: BillboardDepthMode
    get() = unsafeCast("cutout")

