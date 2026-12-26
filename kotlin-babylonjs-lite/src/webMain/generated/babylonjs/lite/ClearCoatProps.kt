// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Clearcoat layer properties. Maps to BJS PBRMaterial.clearCoat sub-object. */

@JsPlainObject
external interface ClearCoatProps {
    /** Whether clearcoat is active. Default false. */

    var isEnabled: Boolean?

    /** Clearcoat layer intensity (0=off, 1=full). Default 1.0. */

    var intensity: Double?

    /** Clearcoat layer roughness. Default 0.0 (perfectly smooth). */

    var roughness: Double?

    /** Index of refraction of the clearcoat layer. Default 1.5. */

    var indexOfRefraction: Double?

    /** Optional clearcoat intensity texture (R channel). Multiplies `intensity`. */

    var texture: Texture2D?

    /** Optional clearcoat roughness texture (G channel). Multiplies `roughness`. */

    var roughnessTexture: Texture2D?

    /** Optional clearcoat normal map (tangent-space). Used to perturb the coat
     *  layer normal independently of the base layer. */

    var bumpTexture: Texture2D?

    /** Clearcoat normal texture scale (glTF normalTexture.scale). Default 1.0. */

    var bumpTextureScale: Double?

    /** Whether to remap base F0 across the clearcoat interface (CLEARCOAT_REMAP_F0).
     *  Matches BJS PBRClearCoatConfiguration.remapF0OnInterfaceChange.
     *  Default true. glTF loader sets this to false per KHR_materials_clearcoat. */

    var useF0Remap: Boolean?
}
