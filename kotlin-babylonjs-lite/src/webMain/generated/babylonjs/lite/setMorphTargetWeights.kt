// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Update morph target weights on CPU and GPU.
 *  @param engine - Engine context that owns the morph target GPU buffer.
 *  @param morphTargets - Morph target data returned by `createMorphTargets()`.
 *  @param weights - New morph weights; missing slots are reset to 0.
 */

external fun setMorphTargetWeights(
    engine: EngineContext,
    morphTargets: MorphTargetData,
    weights: js.array.ArrayLike<JsNumber>,
)
