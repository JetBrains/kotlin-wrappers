// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Anisotropy layer properties. Maps to BJS PBRMaterial.anisotropy sub-object.
 *  Stretches specular reflections along the tangent direction. */

@JsPlainObject
external interface AnisotropyProps {
    /** Whether anisotropy is active. Default false. */

    var isEnabled: Boolean

    /** Anisotropy strength (0=isotropic, 1=fully anisotropic). Default 1.0. */

    var intensity: Double?

    /** Anisotropy direction in tangent space (u, v). Default [1, 0]. */

    var direction: (js.array.Tuple2<JsNumber, JsNumber>)?

    /** KHR_materials_anisotropy anisotropyTexture (linear). RG = per-texel direction
     *  (×2-1, rotated by `direction`), B = per-texel strength (multiplies `intensity`).
     *  May carry a KHR_texture_transform that an animation pointer can drive. */

    var texture: Texture2D?
}
