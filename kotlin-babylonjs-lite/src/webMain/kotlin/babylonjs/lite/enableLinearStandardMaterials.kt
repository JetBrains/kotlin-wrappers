// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Let opaque and alpha-tested Standard materials render into linear scene color (volumetric fog, scene transmission).
 * Call before enabling those features and before registration. In a linear task, Standard output is converted to the
 * linear radiance that the final present maps back to the same display colour, so Standard meshes look unchanged
 * while fog and transmission operate on linear light. Alpha-blended Standard materials remain unsupported there.
 */

external fun enableLinearStandardMaterials(scene: SceneContext)
