// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create morph target GPU data from parsed glTF targets.
 *  @param engine       - Engine context (provides GPU device)
 *  @param targets      - Array of `{positions, normals}` deltas per target
 *  @param vertexCount  - Number of vertices in the base mesh
 *  @param morphWeights - Initial morph weights (one per target, may be null)
 *  @param names        - Optional index-aligned diagnostic names; count need not match targets
 */

external fun createMorphTargets(
    engine: EngineContext,
    targets: js.array.ReadonlyArray<CreateMorphTargets>,
    vertexCount: Double,
    morphWeights: (js.array.ReadonlyArray<JsNumber>)?,
    names: (js.array.ReadonlyArray<JsString>)? = definedExternally,
): MorphTargetData
