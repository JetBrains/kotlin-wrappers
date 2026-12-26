// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a callback invoked once per collision event after each physics step.
 *
 * The events are produced by the Havok world step, so they are drained via the post-step hook
 * ({@link onPhysicsAfterStep}). Enable events on the participating bodies first with
 * {@link setPhysicsBodyCollisionEventsEnabled}, otherwise the stream is empty.
 * @param world - The physics world to listen on.
 * @param cb - Callback invoked with each {@link PhysicsCollisionInfo} as it is read.
 */

external fun onPhysicsCollision(world: PhysicsWorld, cb: (info: PhysicsCollisionInfo) -> Unit)
