// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link setPbrLightmap}. */

@JsPlainObject
external interface PbrLightmapOptions {
    /** Intensity multiplier applied to the sample (BJS `Texture.level`). Defaults to 1. */

    var level: Double?

    /** UV set to sample: 0 = TEXCOORD_0, 1 = TEXCOORD_1. Defaults to 1 (BJS convention). */

    var coordIndex: (Double /* 0 | 1 */)?

    /** Multiply the shaded colour instead of adding to it (BJS `useLightmapAsShadowmap`). */

    var useAsShadowmap: Boolean?

    /** Decode the sample from sRGB to linear (BJS `GAMMALIGHTMAP`, i.e. `Texture.gammaSpace`). */

    var gamma: Boolean?
}
