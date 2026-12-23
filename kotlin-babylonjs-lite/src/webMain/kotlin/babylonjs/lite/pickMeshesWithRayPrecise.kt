// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Triangle-precise synchronous ray pick over an explicit mesh collection.
 *
 * This opt-in path uses retained CPU geometry. Actively skinned, morphed, or
 * vertex-animated meshes are skipped because their rendered positions are not
 * synchronously available; use GPU picking for those meshes.
 */

external fun pickMeshesWithRayPrecise(
    meshes: js.iterable.JsIterable<Mesh>,
    ray: Ray,
    options: PreciseRayPickOptions? = definedExternally,
): PickingInfo
