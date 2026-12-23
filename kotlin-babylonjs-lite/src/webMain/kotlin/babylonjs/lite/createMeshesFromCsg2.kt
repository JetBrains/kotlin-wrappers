// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Triangulates a {@link Csg2Solid} into one mesh per material slot.
 * @param materials - Materials indexed by the material slots assigned during construction.
 * @param name - Base name; each sub-mesh is suffixed with its slot index.
 * @returns One mesh per distinct material slot, each assigned its corresponding material.
 */

external fun createMeshesFromCsg2(
    engine: EngineContext,
    solid: Csg2Solid,
    materials: js.array.ReadonlyArray<Material>,
    name: String? = definedExternally,
): js.array.ReadonlyArray<Mesh>
