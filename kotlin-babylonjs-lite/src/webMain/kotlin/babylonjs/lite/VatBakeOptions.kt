// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Optional extras to capture while baking (nothing is captured unless requested). */

@JsPlainObject
external interface VatBakeOptions {
    /** Bone indices whose posed ORIGIN should be sampled per baked frame (e.g. a hand joint for a held
     *  item, a muzzle, an FX socket). Bone index = position in the skeleton's joint list = the bone's row
     *  block in the baked texture. See {@link VatBakeResult.boneOrigins}. */

    val captureBoneOrigins: (js.array.ReadonlyArray<JsNumber>)?

    /** Bone indices whose complete posed SKINNING MATRIX should be captured per baked frame — the rigid
     *  attachment case, where the attached geometry must inherit the bone's rotation and scale, not only its
     *  origin (a saddle, a socketed mesh, a plate rigidly weighted to one joint). Bone index = position in
     *  the skeleton's joint list = the bone's row block in the baked texture. Captured during the same
     *  CPU-only evaluation that fills the texture, so no clip has to be re-seeked afterwards. See
     *  {@link VatBakeResult.boneMatrices}. */

    val captureBoneMatrices: (js.array.ReadonlyArray<JsNumber>)?
}
