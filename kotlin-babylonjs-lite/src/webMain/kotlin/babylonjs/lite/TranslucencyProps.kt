// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Translucency sub-feature. Presence enables translucency (no isEnabled boolean). */

@JsPlainObject
external interface TranslucencyProps {
    /** Translucency intensity (0=off, 1=full). Default 1.0. */

    var intensity: Double?

    /** Translucency color (linear RGB). Tints the transmitted light. Default [1,1,1]. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Translucency color texture (sampled sRGB). RGB multiplies `color`.
     *  KHR_materials_diffuse_transmission.diffuseTransmissionColorTexture. */

    var colorTexture: Texture2D?

    /** Translucency intensity texture. Alpha channel multiplies `intensity`.
     *  KHR_materials_diffuse_transmission.diffuseTransmissionTexture. */

    var intensityTexture: Texture2D?

    /** Diffusion distance for the Burley transmittance BRDF. Controls how far
     *  light travels through the material per RGB channel. Default [1,1,1]. */

    var diffusionDistance: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
}
