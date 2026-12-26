// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Cast a ray through the scene and return the nearest picked mesh (CPU, synchronous).
 *
 * @param scene   - The scene whose meshes to test.
 * @param ray     - World-space ray (origin, unit direction, length).
 * @param options - Optional predicate to restrict pickable meshes.
 * @returns A {@link PickingInfo}; `hit` is `false` when nothing is intersected.
 */

external fun pickWithRay(scene: SceneContext, ray: Ray, options: RayPickOptions? = definedExternally): PickingInfo
