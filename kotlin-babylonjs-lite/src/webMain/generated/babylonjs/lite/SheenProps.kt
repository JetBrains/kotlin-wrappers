// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sheen layer properties. Maps to BJS PBRMaterial.sheen sub-object. */

@JsPlainObject
external interface SheenProps {
    /** Whether sheen is active. Default false. */

    var isEnabled: Boolean

    /** Sheen color (linear RGB). Default [1, 1, 1]. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Sheen roughness. Default 0.0. */

    var roughness: Double?

    /** Sheen intensity (0=off, 1=full). Default 1.0. */

    var intensity: Double?

    /** Optional sheen tint texture (modulates sheen color). Loaded via loadTexture2D(). */

    var texture: Texture2D?

    /** Optional separate sheen roughness texture (KHR_materials_sheen sheenRoughnessTexture).
     *  When present, sheen roughness is read from this texture's A channel at its own UV
     *  (with its own KHR_texture_transform, animatable) instead of the color texture's A. */

    var roughnessTexture: Texture2D?

    /** When true (recommended for glTF), applies proper sheen albedo scaling
     *  on the base layer and treats the sheen texture as already-linear (no pow).
     *  When false (default, legacy), applies pow(rgb, 2.2) to the sheen texture
     *  and uses a (1-F0) attenuation on the sheen lobe without base-layer scaling. */

    var albedoScaling: Boolean?
}
