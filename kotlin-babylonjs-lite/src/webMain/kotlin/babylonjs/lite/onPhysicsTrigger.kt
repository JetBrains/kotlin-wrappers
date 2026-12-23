// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a callback invoked once per trigger event after each physics step.
 *
 * The events are produced by the Havok world step, so they are drained via the post-step
 * hook ({@link onPhysicsAfterStep}). Flag the participating shape with
 * {@link setPhysicsShapeIsTrigger} first, otherwise the stream is empty.
 * @param world - The physics world to listen on.
 * @param cb - Callback invoked with each {@link PhysicsTriggerInfo} as it is read.
 * @returns A disposer that removes the callback.
 */

external fun onPhysicsTrigger(world: PhysicsWorld, cb: (info: PhysicsTriggerInfo) -> Unit): () -> Unit
