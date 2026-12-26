// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface Texture2DPick_9Partial {
    /** Per-texture UV transform fields. All optional; defaults make identity.
     *  Match BJS Texture.uScale/vScale/uOffset/vOffset/uAng semantics. These
     *  fields are **build-time**: they are sampled when a material pipeline
     *  is first compiled. Mutating them after the pipeline is built requires
     *  a material rebuild (flag-based rebuild path). If a cached texture
     *  wrapper needs a different transform than another use site, create a
     *  fresh wrapper via `cloneTexture2D()`. */

    val uScale: Double?
    val vScale: Double?
    val uOffset: Double?
    val vOffset: Double?

    /** Rotation in radians around the (0,0) UV corner. */

    val uAng: Double?
}
