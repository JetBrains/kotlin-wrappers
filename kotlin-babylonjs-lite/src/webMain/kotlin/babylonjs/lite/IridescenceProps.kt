// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Iridescence thin-film properties. Maps to BJS PBRMaterial.iridescence and KHR_materials_iridescence. */

@JsPlainObject
external interface IridescenceProps {
    /** Whether iridescence is active. Default false. */

    var isEnabled: Boolean?

    /** Iridescence blend intensity (0=off, 1=full). Default 1.0 for native PBR; glTF default is supplied by the loader. */

    var intensity: Double?

    /** Thin-film index of refraction. Default 1.3. */

    var indexOfRefraction: Double?

    /** Minimum film thickness in nanometres. Default 100. */

    var minimumThickness: Double?

    /** Maximum film thickness in nanometres. Default 400. */

    var maximumThickness: Double?

    /** Optional intensity texture; R channel multiplies intensity. */

    var texture: Texture2D?

    /** Optional thickness texture; G channel lerps minimum→maximum thickness. */

    var thicknessTexture: Texture2D?
}
