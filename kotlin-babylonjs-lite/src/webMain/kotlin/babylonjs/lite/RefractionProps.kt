// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Refraction sub-feature (KHR_materials_transmission + _volume + _ior).
 *  Presence enables frame-graph scene-texture transmission. */

@JsPlainObject
external interface RefractionProps {
    /** Transmission factor (0=off, 1=fully transmissive). Default 0.
     *  Maps to KHR_materials_transmission.transmissionFactor. */

    var intensity: Double?

    /** Optional transmission texture (R channel). Multiplies `intensity`. */

    var texture: Texture2D?

    /** Index of refraction (KHR_materials_ior.ior). Default 1.5 (glass). */

    var indexOfRefraction: Double?

    /** When true, the thickness value is also used as the refracted
     *  sample offset depth (KHR_materials_volume — matches BJS
     *  `useThicknessAsDepth`). Default true when volume is present. */

    var useThicknessAsDepth: Boolean?

    /** Chromatic dispersion strength (KHR_materials_dispersion.dispersion).
     *  Splits the refracted ray into per-RGB index-of-refraction offsets,
     *  producing chromatic aberration. Requires volume. Default 0 (off). */

    var dispersion: Double?
}
