// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** How a volume combines with the volumes before it, in selection order. */

@JsUnion
sealed /* union */
external interface FogVolumeBlendMode

inline val FogVolumeBlendMode.Companion.additive: FogVolumeBlendMode
    get() = unsafeCast("additive")

inline val FogVolumeBlendMode.Companion.multiply: FogVolumeBlendMode
    get() = unsafeCast("multiply")

inline val FogVolumeBlendMode.Companion.overwrite: FogVolumeBlendMode
    get() = unsafeCast("overwrite")

inline val FogVolumeBlendMode.Companion.min: FogVolumeBlendMode
    get() = unsafeCast("min")

inline val FogVolumeBlendMode.Companion.max: FogVolumeBlendMode
    get() = unsafeCast("max")

