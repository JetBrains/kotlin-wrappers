// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Computes the maximum world-space extents of the given meshes, optionally stepping through an
 * animation to capture the full swept volume (node, skeletal, and morph-target animation).
 *
 * @param meshes - The meshes to bound (e.g. from {@link getContainerMeshes}).
 * @param animationGroup - An optional animation group to sample across its duration. When omitted
 *   (or zero-length), the meshes are bounded once at their current pose.
 * @param engine - The engine context. Required when `animationGroup` drives skinned or morph-target
 *   meshes, because seeking the animation uploads the resulting pose to the GPU.
 * @param animationStep - Sampling interval in seconds while stepping the animation. Defaults to 1/6.
 * @returns One world-space extent per input mesh (parallel to `meshes`). A mesh with no geometry
 *   contributes an inverted extent (`+Inf`/`-Inf`).
 */

external fun computeMaxExtents(
    meshes: js.array.ReadonlyArray<Mesh>,
    animationGroup: AnimationGroup? = definedExternally,
    engine: EngineContext? = definedExternally,
    animationStep: Double? = definedExternally,
): js.array.ReadonlyArray<MeshExtent>
