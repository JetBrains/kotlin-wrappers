// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a trigger callback that also resolves both participating Havok bodies.
 *
 * A body is `null` when the native event references a body that has already been removed from
 * the world's tracked body list.
 * @param world - The physics world to listen on.
 * @param cb - Callback invoked with each body-aware trigger event.
 * @returns A disposer that removes the callback.
 */

external fun onPhysicsTriggerBodies(world: PhysicsWorld, cb: (info: PhysicsTriggerBodyInfo) -> Unit): () -> Unit
