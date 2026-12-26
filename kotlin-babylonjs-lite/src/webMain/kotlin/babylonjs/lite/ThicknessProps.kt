// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Thickness sub-feature. Controls how thick the material is at each point. */

@JsPlainObject
external interface ThicknessProps {
    /** Thickness map texture. R channel is sampled by default (matches
     *  existing BJS non-glTF path). Set `useGlTFChannel=true` for G-channel
     *  sampling as specified by KHR_materials_volume. */

    var texture: Texture2D?

    /** When true, sample the thickness texture's G channel (KHR_materials_volume).
     *  Default false — samples R channel (BJS default). Set by the glTF loader. */

    var useGlTFChannel: Boolean?

    /** Minimum thickness. Default 0. */

    var min: Double?

    /** Maximum thickness. Default 1.0. */

    var max: Double?
}
