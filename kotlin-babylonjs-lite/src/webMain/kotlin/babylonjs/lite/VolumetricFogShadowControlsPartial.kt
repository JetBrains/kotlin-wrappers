// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface VolumetricFogShadowControlsPartial {
    /** Ambient shadowing strength in [0, 1]. Default 0 leaves ambient unshadowed. */

    val shadowDarkening: Double?

    /** Partial-visibility sharpening in [0, 1]. Default 0 preserves map filtering. */

    val shadowHardness: Double?

    /** Intensity of shadowed view rays in [0, 1]. Default 1 leaves accumulated radiance unchanged. */

    val shadowedRayIntensity: Double?
}
