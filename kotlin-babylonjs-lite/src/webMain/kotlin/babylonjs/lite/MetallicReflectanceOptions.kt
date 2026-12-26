// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link setPbrMetallicReflectance}. Mirrors the dielectric-reflectance
 *  fields of `PbrMaterialProps` (BJS metallicReflectance* / KHR_materials_specular). */

@JsPlainObject
external interface MetallicReflectanceOptions {
    /** Linear-RGB tint for dielectric reflectance (BJS metallicReflectanceColor). */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** RGB tints reflectance, A scales F0 (BJS metallicReflectanceTexture). */

    var texture: Texture2D?

    /** RGB tints reflectance only (BJS reflectanceTexture). */

    var reflectanceTexture: Texture2D?

    /** Scales dielectric F0 (BJS metallicF0Factor). */

    var f0Factor: Double?

    /** Grazing specular/F90 weight. */

    var specularWeight: Double?

    /** When true + both reflectance textures set, texture only contributes A (F0 scalar). */

    var useOnlyMetallicFromTexture: Boolean?
}
