// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sets the fixed simulation timestep used by each world step, in **seconds**.
 *
 * Pass `0` to make the world step at the real per-frame delta instead of a fixed step.
 * See {@link setPhysicsTimestepMs} for the millisecond-based equivalent.
 * @param world - The physics world.
 * @param dt - Fixed step in seconds (e.g. `1 / 60`), or `0` to use the frame delta.
 */

external fun setPhysicsTimestep(world: PhysicsWorld, dt: Double)
