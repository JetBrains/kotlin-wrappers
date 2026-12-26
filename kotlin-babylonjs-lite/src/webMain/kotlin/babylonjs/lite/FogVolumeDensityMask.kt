// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A Lite 3D texture whose red channel multiplies the volume's density (HDRP's density mask). */

@JsPlainObject
external interface FogVolumeDensityMask {
    /** From `createFogVolumeDensityTexture` or `createTexture3DFromPixels`; sampled trilinearly with repeat addressing
     *  (its own sampler is ignored). Fixed at selection. */

    val texture: Texture3D

    /** Mask repetitions across a bounded volume, or per local unit for a global volume. Default [1, 1, 1]. */

    var tiling: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Offset in mask repetitions; animate it to scroll the mask. Default [0, 0, 0]. */

    var offset: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
}
