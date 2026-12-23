// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a Gaussian Splatting mesh with `splatCount` placeholder splats and attaches
 * it to the scene's render pipeline. Useful for procedurally filling splat data later.
 * @param scene - Scene that owns and renders the mesh.
 * @param name - Mesh name.
 * @param splatCount - Number of splats to allocate.
 * @param fragments - Optional custom shader fragments for the splat material.
 * @returns The created, scene-attached Gaussian Splatting mesh.
 */

external fun createProceduralGaussianSplattingMesh(
    scene: SceneContext,
    name: String,
    splatCount: Double,
    fragments: (js.array.ReadonlyArray<GsShaderFragment>)? = definedExternally,
): GaussianSplattingMesh
