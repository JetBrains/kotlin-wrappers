// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Mutable, nonphysical controls affecting only the fog's directional shadows. */

@JsPlainObject
external interface VolumetricFogShadowControls {
    /** Ambient shadowing strength in [0, 1]. Default 0 leaves ambient unshadowed. */

    var shadowDarkening: Double

    /** Partial-visibility sharpening in [0, 1]. Default 0 preserves map filtering. */

    var shadowHardness: Double

    /** Intensity of shadowed view rays in [0, 1]. Default 1 leaves accumulated radiance unchanged. */

    var shadowedRayIntensity: Double
}
